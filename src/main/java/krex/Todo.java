package krex;

/**
 * Represents a simple todo task without any date or time attached.
 */

public class Todo extends Task {

    /**
     * Constructs a new Todo with the given description.
     *
     * @param description Description of the todo task.
     */
    public Todo(String description) {
        super(description);
    }

    /**
     * Returns the description of this todo.
     *
     * @return The todo description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * {@inheritDoc}
     * Includes the task type indicator [T].
     */
    @Override
    public String toString() {
        return "[T]" + super.toString();
    }
}