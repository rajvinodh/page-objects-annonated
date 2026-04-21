package pageobjects.context;

public final class ScreenContext {

    private static final ThreadLocal<Runnable> INVALIDATION = new ThreadLocal<>();

    private ScreenContext() {}

    public static void register(Runnable onInvalidate) {
        INVALIDATION.set(onInvalidate);
    }

    public static void invalidateCurrent() {
        Runnable r = INVALIDATION.get();
        if (r != null) r.run();
    }

    public static void clear() {
        INVALIDATION.remove();
    }
}
