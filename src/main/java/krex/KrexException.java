package krex;

/**
 * Represents a user-facing error in Krex (e.g., invalid commands or bad inputs).
 */
public class KrexException extends Exception {

    /**
     * Creates a new {@code KrexException} with the given message.
     *
     * @param message Error message to be shown to the user.
     */
    public KrexException(String message) {
        super(message);
    }
}
