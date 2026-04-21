package config;

import caps.PlatformCapabilities;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
public final class SessionConfig {

    @JsonProperty("android")
    private PlatformCapabilities android;

    @JsonProperty("ios")
    private PlatformCapabilities ios;
}
