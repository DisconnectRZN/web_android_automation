package invitro.ru.automation.core.config;

import java.util.HashMap;
import java.util.List;

public class NodeConfig {

    List<HashMap<String, Object>> capabilities;

    HashMap<String, Object> configuration;

    public List<HashMap<String, Object>> getCapabilities() {
        return capabilities;
    }

    public void setCapabilities(List<HashMap<String, Object>> capabilities) {
        this.capabilities = capabilities;
    }

    public HashMap<String, Object> getConfiguration() {
        return configuration;
    }

    public void setConfiguration(HashMap<String, Object> configuration) {
        this.configuration = configuration;
    }

    public List<HashMap<String, Object>> getDeviceCapabilities() {

        return capabilities;
    }

    public Object getValueOf(String key) {
        return configuration.get(key);
    }

    @Override
    public String toString() {
        return "NodeConfig{" +
            "capabilities=" + capabilities +
            ", configuration=" + configuration +
            '}';
    }
}
