package invitro.ru.automation.core;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import invitro.ru.automation.core.config.Device;
import invitro.ru.automation.core.config.NodeConfig;
import invitro.ru.automation.core.driver.GridAppiumDriver;
import org.assertj.core.api.Assertions;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.RandomAccessFile;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

public class DevicePool {

    static ConcurrentLinkedQueue<String> requestQueue = new ConcurrentLinkedQueue<>();

    static HashSet<String> emulatorForUse = new HashSet<>();

    static boolean poolIsReady = false;

    static String queueFile = "./target/queue";

    static String queueLockFile = "./target/queuelock";

    static String poolFile = "./target/pool";

    static String lockFile = "./target/lock";

    static String nodesConfigPathAndroid = "./src/test/java/invitro/ru/automation/grid/node_config/android";

    static String nodesConfigPathIOS = "./src/test/java/invitro/ru/automation/grid/node_config/ios";

    public static boolean isAndroid = false;

    public static boolean isIos = false;

    public static void preparingDevicesPool() {
        if (poolIsReady) {
            return;
        }
        getUsedEmulatorsList();
        String filePath = getNodeFilesPath();
        File[] nodeConfigFiles = (new File(filePath)).listFiles((dir, name) -> name.toLowerCase().endsWith(".json"));
        for (File nodeConfigFile : nodeConfigFiles) {
            if (nodeConfigFile == null) {
                System.out.println("Обрабатываю файл node-config:\n" + filePath + nodeConfigFile.getAbsolutePath());
            }
            try (Reader nodeConfigFileReader = new FileReader(nodeConfigFile)) {
                NodeConfig nodeConfig = new Gson().fromJson(nodeConfigFileReader, NodeConfig.class);
                System.out.println("Конфигурация node:\n" + nodeConfig);
                String hub = nodeConfig.getValueOf("hubProtocol")
                    + "://"
                    + nodeConfig.getValueOf("hubHost")
                    + ":"
                    + nodeConfig.getValueOf("hubPort").toString().replace(".0", "")
                    + "/wd/hub";
                System.out.println("Selenium grid hub:\n" + hub);
                for (HashMap<String, Object> deviceCapabilities : nodeConfig.getDeviceCapabilities()) {
                    Device device = new Device();
                    device.setCapabilities(deviceCapabilities);
                    device.setDeviceName(deviceCapabilities.get("deviceName").toString());
                    device.setHub(hub);
                    if (emulatorForUse.size() == 0 || emulatorForUse.contains(device.getDeviceName())) {
                        System.out.println("В конфигурации найдено устройство:\n" + device);
                        addDevice(device);
                    }
                }
            } catch (IOException | JsonSyntaxException | JsonIOException e) {
                System.out.println("Ошибка чтения конфигурации node-config " + nodeConfigFile.getName() + "\n" + e.getMessage());
                e.printStackTrace();
            }
        }
        if (getDevicePoolFromFile().size() == 0) {
            throw new IllegalStateException("Пул доступных устройств пуст");
        }
        poolIsReady = true;
    }

    public static Device getDevice() {
        Device readyDevice = null;
        try (FileChannel fileChannel = new RandomAccessFile(new File(lockFile), "rw").getChannel()) {
            int count = 0;
            while (count < 3000) {
                System.out.println("Получаю устройство из пула " + count+ " " + GridAppiumDriver.scenario.getName());
                FileLock fileLock = null;
                try {
                    fileLock = fileChannel.tryLock();
                } catch (OverlappingFileLockException ignore) {
                }
                if (fileLock == null) {
                    count++;
                    waitFor(100);
                    continue;
                }
                HashSet<Device> pool = getDevicePoolFromFile();
                System.out.println("Загружен пул: " + pool);
                for (Device device : pool) {
                    System.out.println("Поиск свободного устройства");
                    if (device.isNotUsed()) {
                        System.out.println("Свободное устройство найдено " + device);
                        device.setNotUsed(false);
                        System.out.println("Отмечаю что устройство занято " + device);
                        readyDevice = device;
                        break;
                    }
                }
                if (readyDevice == null) {
                    System.out.println("Нет свободных устройств");
                }
                System.out.println("Сохраняю пул " + pool);
                writeDevicePoolToFile(pool);
                System.out.println("Освобождаю замок");
                fileLock.release();
                fileChannel.close();
                System.out.println("Замок освобожден");
                break;
            }
            if (count == 3000) {
                throw new IllegalStateException("Не удалось прочитать данные из файла " + poolFile);
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Файл " + lockFile + " не доступен");
        }
        System.out.println("Return device " + readyDevice);
        return readyDevice;
    }

    public static void freeDevice(Device usedDevice) {
        try (FileChannel fileChannel = new RandomAccessFile(new File(lockFile), "rw").getChannel()) {
            int count = 0;
            while (count < 3000) {
                System.out.println("Освобождаю устройство " + usedDevice + " " + count + " " + GridAppiumDriver.scenario.getName());
                FileLock fileLock = null;
                try {
                    fileLock = fileChannel.tryLock();
                } catch (OverlappingFileLockException ignore) {
                }
                if (fileLock == null) {
                    count++;
                    waitFor(100);
                    continue;
                }
                HashSet<Device> pool = getDevicePoolFromFile();
                System.out.println("Загружен пул: " + pool);
                if (deviceInPoolIsUsed(pool, usedDevice)) {
                    pool.remove(usedDevice);
                    usedDevice.setNotUsed(true);
                    pool.add(usedDevice);
                    System.out.println("Сохраняю пул " + pool);
                    writeDevicePoolToFile(pool);
                } else {
                    System.out.println("Устройство не занято " + usedDevice.getDeviceName());
                }
                System.out.println("Освобождаю замок");
                fileLock.release();
                fileChannel.close();
                System.out.println("Замок освобожден");
                break;
            }
            if (count == 3000) {
                throw new IllegalStateException("Не удалось прочитать данные из файла " + poolFile);
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Файл " + lockFile + " не доступен");
        }
    }

    private static HashSet<Device> getDevicePoolFromFile() {
        HashSet<Device> deviceList = null;
        try (Reader poolFileReader = new FileReader(poolFile)) {
            Type setType = new TypeToken<HashSet<Device>>() {
            }.getType();
            int count = 0;
            while (count < 3000) {
                try {
                    deviceList = new Gson().fromJson(poolFileReader, setType);
                    break;
                } catch (JsonSyntaxException j) {
                    count++;
                    waitFor(100);
                }
            }
            if (deviceList == null) {
                return new HashSet<>();
            }
        } catch (IOException | NullPointerException e) {
            System.out.println("Отсутсвует файл пула устройств" + poolFile + ". Создаю новый пул.");
            return new HashSet<>();
        }
        return deviceList;
    }

    public static void addDevice(Device device) {
        try (FileChannel fileChannel = new RandomAccessFile(new File(lockFile), "rw").getChannel()) {
            int count = 0;
            while (count < 3000) {
                System.out.println("Добавляю устройство в пул " + device + " " + count);
                FileLock fileLock = null;
                try {
                    fileLock = fileChannel.tryLock();
                } catch (OverlappingFileLockException ignore) {
                }
                if (fileLock == null) {
                    count++;
                    waitFor(100);
                    continue;
                }
                HashSet<Device> pool = getDevicePoolFromFile();
                System.out.println("Загружен пул: " + pool);
                if (!pool.contains(device)) {
                    device.setNotUsed(true);
                    pool.add(device);
                    System.out.println("Сохраняю пул " + pool);
                    writeDevicePoolToFile(pool);
                } else {
                    System.out.println("Устройство уже в пуле " + device.getDeviceName());
                }
                System.out.println("Освобождаю замок");
                fileLock.release();
                fileChannel.close();
                System.out.println("Замок освобожден");
                break;
            }
            if (count == 3000) {
                throw new IllegalStateException("Не удалось прочитать данные из файла " + poolFile);
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Файл " + lockFile + " не доступен");
        }
    }

    private static void writeDevicePoolToFile(HashSet<Device> pool) {
        try (Writer writer = Files.newBufferedWriter(Paths.get(poolFile))) {
            Gson gson = new Gson();
            gson.toJson(pool, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static String getNodeFilesPath() {
        if (isAndroid)
            return nodesConfigPathAndroid;
        if (isIos)
            return nodesConfigPathIOS;
        Assertions.fail("Не верный тип мобильной системы");
        return null;
    }

    public static void getMobileSystemType() {
        String customProperty;
        try {
            customProperty = System.getProperty("mobilesystem").toLowerCase();
            switch (customProperty) {
                case "android":
                    isAndroid = true;
                    break;
                case "ios":
                    isIos = true;
                    break;
                default:
                    throw new IllegalArgumentException("Мобильная платформа не поддерживается " + customProperty);
            }
        } catch (NullPointerException e) {
            throw new IllegalArgumentException("Не указан тип мобильной платформы");
        }
    }

    public static void getUsedEmulatorsList() {
        String emulatorsProperty;
        try {
            emulatorsProperty = System.getProperty("emulators");
            List<String> emulators = Arrays.asList(emulatorsProperty.split(","));
            emulators.forEach(s -> s = s.trim());
            emulatorForUse = new HashSet<>(emulators);
            System.out.println("Эмуляторы разрешенные для использования " + emulatorForUse);
        } catch (NullPointerException e) {
            System.out.println("Используются все доступные эмулаторы");
        }
    }

    public static Device deviceRequest(String requestId) {
        System.out.println("Отправляю запрос на получение устройства id:" + requestId);
        Device device = null;
        try (FileChannel fileChannel = new RandomAccessFile(new File(queueLockFile), "rw").getChannel()) {
            int count = 0;
            while (count < 3000) {
                FileLock fileLock = null;
                try {
                    fileLock = fileChannel.tryLock();
                } catch (OverlappingFileLockException ignore) {
                }
                if (fileLock == null) {
                    count++;
                    waitFor(100);
                    continue;
                }
                try {
                    FileInputStream fis = new FileInputStream(queueFile);
                    ObjectInputStream ois = new ObjectInputStream(fis);
                    requestQueue = (ConcurrentLinkedQueue<String>) ois.readObject();
                    ois.close();
                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                } catch (IOException ignore) {
                }
                System.out.println("Очередь запросов " + requestQueue);
                String queueHead = requestQueue.peek();
                System.out.println("Первый запрос в очереди " + queueHead);
                if (requestQueue.isEmpty() || queueHead.equals(requestId)) {
                    System.out.println("Получаю устройство");
                    device = getDevice();
                    System.out.println("Получил устройство " + device);
                }
                if (device != null) {
                    System.out.println("Удаляю первый запрос из очереди");
                    requestQueue.poll();
                    System.out.println("Очередь запросов после удаления " + requestQueue);
                } else {
                    if (!requestQueue.contains(requestId)) {
                        System.out.println("Добавляю запрос в очередь " + requestId);
                        requestQueue.add(requestId);
                        System.out.println("Очередь запросов после добавления " + requestQueue);
                    }
                }
                try {
                    System.out.println("Сохраняю очередь в файл");
                    FileOutputStream fos = new FileOutputStream(queueFile);
                    ObjectOutputStream oos = new ObjectOutputStream(fos);
                    oos.writeObject(requestQueue);
                    oos.close();
                    System.out.println("Очередь сохранена");
                } catch (IOException e) {
                    e.printStackTrace();
                }
                fileLock.release();
                fileChannel.close();
                break;
            }
            if (count == 3000) {
                throw new IllegalStateException("Не удалось прочитать данные из файла " + queueFile);
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Файл " + queueLockFile + " не доступен");
        }
        return device;
    }

    public static Device removeRequest(String requestId) {
        System.out.println("Отправляю запрос на получение устройства id:" + requestId);
        Device device = null;
        try (FileChannel fileChannel = new RandomAccessFile(new File(queueLockFile), "rw").getChannel()) {
            int count = 0;
            while (count < 3000) {
                FileLock fileLock = null;
                try {
                    fileLock = fileChannel.tryLock();
                } catch (OverlappingFileLockException ignore) {
                }
                if (fileLock == null) {
                    count++;
                    waitFor(100);
                    continue;
                }
                try {
                    FileInputStream fis = new FileInputStream(queueFile);
                    ObjectInputStream ois = new ObjectInputStream(fis);
                    requestQueue = (ConcurrentLinkedQueue<String>) ois.readObject();
                    ois.close();
                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                } catch (IOException ignore) {
                }
                System.out.println("Очередь запросов " + requestQueue);
                System.out.println("Удаляю запрос " + requestId);
                System.out.println("Очередь запросов после удаления" + requestQueue);
                try {
                    System.out.println("Сохраняю очередь в файл");
                    FileOutputStream fos = new FileOutputStream(queueFile);
                    ObjectOutputStream oos = new ObjectOutputStream(fos);
                    oos.writeObject(requestQueue);
                    oos.close();
                    System.out.println("Очередь сохранена");
                } catch (IOException e) {
                    e.printStackTrace();
                }
                fileLock.release();
                fileChannel.close();
                break;
            }
            if (count == 3000) {
                throw new IllegalStateException("Не удалось прочитать данные из файла " + queueFile);
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Файл " + queueLockFile + " не доступен");
        }
        return device;
    }

    private static void waitFor(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private static boolean deviceInPoolIsUsed(HashSet<Device> pool, Device device) {
        for (Device poolDevice : pool) {
            if (poolDevice.equals(device))
                return !poolDevice.isNotUsed();
        }
        return true;
    }
}
