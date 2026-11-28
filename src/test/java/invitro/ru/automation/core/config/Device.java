package invitro.ru.automation.core.config;

import com.google.common.collect.ImmutableMap;
import invitro.ru.automation.core.DevicePool;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Device {

    String deviceName;

    String hub;

    Boolean notUsed = true;

    Map<String, Object> capabilities;

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Device device = (Device) o;
        return deviceName.equals(device.deviceName) &&
            hub.equals(device.hub);
    }

    @Override
    public int hashCode() {
        return Objects.hash(deviceName + hub);
    }

    @Override
    public String toString() {
        return "Device{" +
            "deviceName='" + deviceName + '\'' +
            ", hub='" + hub + '\'' +
            ", notUsed='" + notUsed + '\'' +
            '}';
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getHub() {
        return hub;
    }

    public void setHub(String hub) {
        this.hub = hub;
    }

    public DesiredCapabilities getDesiredCapabilities() {
        List<String> ignoreCaps = new ArrayList<>();
        ignoreCaps.add("maxInstances");
        ignoreCaps.add("rotatable");
        ignoreCaps.add("session-override");
        ignoreCaps.add("wdaLocalPort");
        ignoreCaps.add("simulatorStartupTimeout");
        DesiredCapabilities cap = new DesiredCapabilities();
        for (String capName : capabilities.keySet()) {
            if (ignoreCaps.contains(capName)) {
                continue;
            }
            if (capabilities.get(capName) instanceof Double) {
                cap.setCapability(capName, (((Double) capabilities.get(capName)).intValue()));
            } else {
                cap.setCapability(capName, capabilities.get(capName));
            }
        }
        if (DevicePool.isIos){
            cap.setCapability("appium:safariInitialUrl", System.getProperty("webdriver.base.url"));
        }
//        cap.setCapability("appium:chromeOptions", ImmutableMap.of("w3c", false));
        return cap;
    }

    public Map<String, Object> getCapabilities() {
        return capabilities;
    }

    public void setCapabilities(Map<String, Object> capabilities) {
        this.capabilities = capabilities;
    }

    public Boolean isNotUsed() {
        return notUsed;
    }

    public void setNotUsed(Boolean notUsed) {
        this.notUsed = notUsed;
    }
}
