package shadebot.exceptions;

/**
 * Thrown to indicate that a command was invoked with insufficient arguments.
 */
public class InsufficientArgumentException extends RuntimeException {
    /**
     * Constructs an {@code InsufficientArgumentException} with the specified detail message.
     *
     * @param message the detail message explaining the missing or insufficient arguments
     */
    public InsufficientArgumentException(String message) {
        super(message);
    }
}
