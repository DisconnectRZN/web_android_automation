package invitro.ru.automation.core.driver;

import invitro.ru.automation.core.DevicePool;
import invitro.ru.automation.core.config.Device;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.Capabilities;

import java.net.URL;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

public class CustomIOSDriver extends IOSDriver implements QuitCheckable {

    AtomicBoolean hasQuit = new AtomicBoolean(false);

    private Device device;

    public CustomIOSDriver(URL remoteAddress, Capabilities capabilities) {
        super(remoteAddress, capabilities);
    }

    @Override
    public void quit() {
        if (!hasQuit.get() && Objects.nonNull(device)) {
            DevicePool.freeDevice(device);
            hasQuit.set(true);
        }
        super.quit();
    }

    @Override
    public boolean hasQuit() {
        return hasQuit.get();
    }

    public void setDevice(Device device) {
        this.device = new Device();
        this.device.setDeviceName(device.getDeviceName());
        this.device.setHub(device.getHub());
        this.device.setCapabilities(device.getCapabilities());
    }
}
