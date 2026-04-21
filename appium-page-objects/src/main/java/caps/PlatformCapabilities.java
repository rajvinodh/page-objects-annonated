package caps;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = false)
public final class PlatformCapabilities {

    private final Map<String, Object> caps = new HashMap<>();
    private boolean sealed = false;

    @JsonAnySetter
    public void set(String key, Object value) {
        if (sealed) {
            throw new IllegalStateException("caps.PlatformCapabilities has been sealed and cannot be modified.");
        }
        caps.put(key, value);
    }

    public Map<String, Object> asMap() {
        return Collections.unmodifiableMap(caps);
    }

    public boolean has(String key) {
        return caps.containsKey(key);
    }

    public Object get(String key) {
        return caps.get(key);
    }

    void mergeFrom(PlatformCapabilities other) {
        if (sealed) {
            throw new IllegalStateException("Cannot merge into a sealed caps.PlatformCapabilities.");
        }
        if (other != null) {
            caps.putAll(other.caps);
        }
    }

    void seal() {
        this.sealed = true;
    }

    @Override
    public String toString() {
        return caps.toString();
    }
}
