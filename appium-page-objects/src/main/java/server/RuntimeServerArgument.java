package server;

import io.appium.java_client.service.local.flags.ServerArgument;

public class RuntimeServerArgument implements ServerArgument {
    String argument;

    public RuntimeServerArgument(String argument) {
        this.argument = argument;
    }

    @Override
    public String getArgument() {
        return argument;
    }
}
