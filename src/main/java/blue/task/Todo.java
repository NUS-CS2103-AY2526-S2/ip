package blue.task;

/**
 * Represents a simple todo task without any date or time constraints.
 * A todo task only has a description.
 */
public class Todo extends Task {
    /**
     * Creates a new Todo task with the specified description.
     *
     * @param desc The description of the todo task.
     */
    public Todo(String desc) {
        super(desc);
    }

    @Override
    public String toString() {
        return "[T]" + status() + desc;
    }
}
