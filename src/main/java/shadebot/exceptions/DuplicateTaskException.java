package shadebot.exceptions;

/**
 * Thrown to indicate that a task is already present in list.
 */
public class DuplicateTaskException extends RuntimeException {
    /**
     * Constructs an {@code DuplicateTaskException} with the specified detail message.
     *
     * @param message the detail message explaining the duplicated task
     */
    public DuplicateTaskException(String message) {
        super(message);
    }
}
