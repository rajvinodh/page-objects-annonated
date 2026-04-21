package caps;

public final class MissingCapabilityException extends RuntimeException {

    public MissingCapabilityException(String capabilityKey, String sourceFile) {
        super("Mandatory capability '" + capabilityKey + "' is missing. "
                + "Add it to '" + sourceFile + "' in your client project.");
    }

    public MissingCapabilityException(String message) {
        super(message);
    }

    public MissingCapabilityException(String message, Throwable e) {
        super(message, e);
    }
}
