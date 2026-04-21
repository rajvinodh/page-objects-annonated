package base;

public enum Platform {
    ANDROID,
    IOS;

    public static Platform fromString(String value) {
        if (value == null || value.isBlank()) return ANDROID;
        if (value.trim().equalsIgnoreCase("ios")) return IOS;
        else return ANDROID;
    }
}
