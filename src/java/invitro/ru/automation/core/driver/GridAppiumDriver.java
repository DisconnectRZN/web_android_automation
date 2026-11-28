package invitro.ru.automation.core.driver;

import invitro.ru.automation.core.DevicePool;
import invitro.ru.automation.core.config.Device;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.Scenario;
import net.thucydides.core.webdriver.DriverSource;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class GridAppiumDriver implements DriverSource {

    public static Scenario scenario;

    static {
        try {
            File lock = new File("./target/lock");
            lock.createNewFile();
            new FileOutputStream(lock, false).close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        try {
            Thread.sleep(20000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private static Device device;

    @Override
    public AppiumDriver newDriver() {
        System.out.println("Start driver " + scenario.getName());
        LocalDateTime getDeviceTime = LocalDateTime.now();
        String driverRequestId = UUID.randomUUID().toString();
        device = DevicePool.deviceRequest(driverRequestId);
        int count = -1;
        while (this.device == null) {
            count++;
            if (getDeviceTime.plusMinutes(30).isBefore(LocalDateTime.now())) {
                DevicePool.removeRequest(driverRequestId);
                throw new WebDriverException("Не удалось загрузить свободное устройство в течении 30 минут");
            }
            System.out.println("Не удалось найти свободное устройство. Попытка " + count + ". Следущая попытка через 10 секунд");
            waitFor(10000);
            device = DevicePool.deviceRequest(driverRequestId);
        }
        System.out.println("Got device " + device.getDeviceName()+ " for scenario " + scenario.getName());
        System.out.println("work with " + device.getDeviceName() + " from hub " + device.getHub());
        DesiredCapabilities caps = device.getDesiredCapabilities();
        try {
            URL url = new URL(device.getHub());
            return getAppiumDriver(url, caps, device);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void freeDevice() {
        if (Objects.nonNull(device)) {
            DevicePool.freeDevice(device);
            device = null;
        }
    }

    public static void clearDevice() {
        device = null;
    }

    private static AppiumDriver getAppiumDriver(URL url, DesiredCapabilities caps, Device device) {
        System.out.println("Try driver " + device.getDeviceName()+ " for scenario " + scenario.getName());
        int count = 0;
        while (count < 5) {
            try {
                if (DevicePool.isIos) {
                    CustomIOSDriver driver = new CustomIOSDriver(url, caps);
                    driver.setDevice(device);
                    System.out.println("Got driver " + device.getDeviceName()+ " for scenario " + scenario.getName());
                    return driver;
                }
                if (DevicePool.isAndroid) {
                    CustomAndroidDriver driver = new CustomAndroidDriver(url, caps);
                    driver.setDevice(device);
                    System.out.println("Got driver " + device.getDeviceName()+ " for scenario " + scenario.getName());
                    return driver;
                }
            } catch (WebDriverException e) {
                count++;
                if (count == 5)
                    throw e;
                if (DevicePool.isIos)
                    restartIosDevice(device);
                if (DevicePool.isAndroid)
                    restartAndroidDevice(device);
            }
        }
        Assertions.fail("Не верный тип мобильной системы");
        return null;
    }

    private static void restartIosDevice(Device device) {
        String deviceId = getDeviceId(device.getDeviceName());
        System.out.println("Перезагружаю устройство " + device.getDeviceName() + " : " + deviceId);
        System.out.println("Выключаю устройство " + device.getDeviceName() + " : " + deviceId);
        shutDownIosEmulator(deviceId);
        waitFor(60000);
        System.out.println("Очищаю устройство " + device.getDeviceName() + " : " + deviceId);
        eraseIosEmulator(deviceId);
        waitFor(60000);
        System.out.println("Загружаю устройство " + device.getDeviceName() + " : " + deviceId);
        bootIosEmulator(deviceId);
        waitFor(60000);
        System.out.println("Устройство загружено " + device.getDeviceName() + " : " + deviceId);
    }

    private static void restartAndroidDevice(Device device) {
        String emulatorName = device.getCapabilities().get("udid").toString();
        String port = emulatorName.replace("emulator-", "");

        System.out.println("Перезагружаю устройство " + device.getDeviceName() + " : " + emulatorName + " : " + port);
        System.out.println("Выключаю устройство " + device.getDeviceName() + " : " + emulatorName + " : " + port);
        shutdownAndroidEmulator(emulatorName);
        waitFor(60000);
        killProcessOnPort(port);
        waitFor(30000);
        System.out.println("Загружаю устройство " + device.getDeviceName() + " : " + emulatorName + " : " + port);
        bootAndroidEmulator(device.getDeviceName(), port);
        waitFor(120000);
        System.out.println("Устройство загружено " + device.getDeviceName() + " : " + emulatorName + " : " + port);
    }

    private static String getDeviceId(String deviceName) {
        ProcessBuilder processBuilder = new ProcessBuilder();
        processBuilder.command("xcrun", "simctl", "list");
        String deviceId = "";
        try {
            Process process = processBuilder.start();
            BufferedReader reader =
                new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains(deviceName)) {
                    Pattern pattern = Pattern.compile(".*" + deviceName + " *\\(([^)]*).*");
                    Matcher matcher = pattern.matcher(line);
                    if (matcher.find()) {
                        deviceId = matcher.group(1);
                        break;
                    }
                }
            }
            int exitCode = process.waitFor();
            System.out.println("\nExited with error code : " + exitCode);
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
        if (deviceId.equals(""))
            throw new IllegalStateException("В списке эмуляторов не найде устройство с именем " + deviceId);
        System.out.println("Id эмулятора " + deviceName + " : " + deviceId);
        return deviceId;
    }

    private static void shutDownIosEmulator(String deviceId) {
        ProcessBuilder processBuilder = new ProcessBuilder();
        processBuilder.command("xcrun", "simctl", "shutdown", deviceId);
        try {
            Process process = processBuilder.start();
            BufferedReader reader =
                new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            int exitCode = process.waitFor();
            System.out.println("\nExited with error code : " + exitCode);
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    private static void eraseIosEmulator(String deviceId) {
        ProcessBuilder processBuilder = new ProcessBuilder();
        processBuilder.command("xcrun", "simctl", "erase", deviceId);
        try {
            Process process = processBuilder.start();
            BufferedReader reader =
                new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            int exitCode = process.waitFor();
            System.out.println("\nExited with error code : " + exitCode);
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    private static void bootIosEmulator(String deviceId) {
        ProcessBuilder processBuilder = new ProcessBuilder();
        processBuilder.command("xcrun", "simctl", "boot", deviceId);
        try {
            Process process = processBuilder.start();
            BufferedReader reader =
                new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            int exitCode = process.waitFor();
            System.out.println("\nExited with error code : " + exitCode);
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean takesScreenshots() {
        return true;
    }

    private static void waitFor(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private static Process sendCommand(String command) {
        Process process = null;
        try {
            process = Runtime.getRuntime().exec(command);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return process;
    }

    private static void shutdownAndroidEmulator(String emulator) {
        String shutdownCommand = "adb -s %emulator emu kill";
        sendCommand(shutdownCommand.replace("%emulator", emulator));
    }

    private static void killProcessOnPort(String port) {
        String killProcessCommand = "for /f \"tokens=5\" %%a in ('netstat -aon ^| find \":%port\" ^| find \"LISTENING\"') do taskkill /f /t /pid %%a";
        sendCommand(killProcessCommand.replace("%port", port));
    }

    private static void bootAndroidEmulator(String deviceName, String port) {
        String bootCommand = "start cmd /c %LOCALAPPDATA%\\Android\\Sdk\\emulator\\emulator -avd %name -port %port -netfast -no-audio -no-snapshot-load ^>^> %file_restart.log";
        sendCommand(bootCommand.replace("%name", deviceName).replace("%port", port).replace("%file", deviceName.toLowerCase()));
    }
}


