package server;

import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Singular;

import java.util.*;
import java.util.stream.Collectors;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AppiumServerArgs {

    @Singular
    @JsonSetter(nulls = Nulls.DEFAULT)
    private List<String> serverArgs = new ArrayList<>();

    @Singular
    @JsonSetter(nulls = Nulls.DEFAULT)
    private Map<String, String> serverKeyMap = new HashMap<>();

    @Singular
    @JsonSetter(nulls = Nulls.DEFAULT)
    private List<String> androidPlugins = new ArrayList<>();

    @Singular
    @JsonSetter(nulls = Nulls.DEFAULT)
    private List<String> iosPlugins = new ArrayList<>();

    @Singular
    @JsonSetter(nulls = Nulls.DEFAULT)
    private Map<String, String> androidPluginsArguments = new HashMap<>();

    @Singular
    @JsonSetter(nulls = Nulls.DEFAULT)
    private Map<String, String> iosPluginsArguments = new HashMap<>();


    public String getAndroidPluginsAsText() {
        return getPluginsAsString(androidPlugins);
    }

    public String getIosPluginsAsText() {
        return getPluginsAsString(iosPlugins);
    }

    public String getPluginsAsString(List<String> plugins) {
        return plugins.stream()
                .filter(s -> s != null && !s.isBlank())
                .map(String::trim)
                .collect(Collectors.joining(","));
    }

    public List<RuntimeServerArgument> getServerArgs() {
        List<RuntimeServerArgument> args = new ArrayList<>();

        serverArgs.stream()
                .filter(f -> f != null && !f.isBlank())
                .map(String::trim)
                .map(RuntimeServerArgument::new)
                .forEach(args::add);

        return args;
    }

    public Map<RuntimeServerArgument, String> getServerKeyMap() {
        return toRuntimeArgumentMap(serverKeyMap);
    }

    public Map<RuntimeServerArgument, String> getAndroidPluginsArguments() {
        return toRuntimeArgumentMap(androidPluginsArguments);
    }

    public Map<RuntimeServerArgument, String> getIosPluginsArguments() {
        return toRuntimeArgumentMap(iosPluginsArguments);
    }

    private static Map<RuntimeServerArgument, String> toRuntimeArgumentMap(Map<String, String> source) {
        Map<RuntimeServerArgument, String> result = new LinkedHashMap<>();

        source.forEach((key, value) -> {
            if (key != null && !key.isBlank()) {
                result.put(new RuntimeServerArgument(key.trim()), value != null ? value.trim() : "");
            }
        });

        return result;
    }
}