package blue;

/**
 * Represents exceptions specific to the Blue application.
 * This exception is thrown when errors occur during task management operations.
 */
public class BlueException extends Exception {
    /**
     * Creates a new BlueException with the specified error message.
     *
     * @param message The error message describing the exception.
     */
    public BlueException(String message) {
        super(message);
    }
}
