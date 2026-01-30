package shadebot.exceptions;

/**
 * Thrown to indicate that an unrecognized or unsupported command was encountered.
 */
public class UnknownCommandException extends RuntimeException {
    /**
     * Constructs an {@code UnknownCommandException} with the specified detail message.
     *
     * @param message the detail message explaining the unknown command
     */
    public UnknownCommandException(String message) {
        super(message);
    }
}
