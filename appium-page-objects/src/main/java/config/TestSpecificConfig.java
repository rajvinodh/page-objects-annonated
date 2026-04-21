package config;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.HashMap;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public final class TestSpecificConfig {

    private final Map<String, SessionConfig> entries = new HashMap<>();

    @JsonAnySetter
    public void addEntry(String key, SessionConfig config) {
        entries.put(key, config);
    }

    public SessionConfig getEntry(String key) {
        return entries.get(key);
    }

    public boolean hasEntry(String key) {
        return entries.containsKey(key);
    }
}
