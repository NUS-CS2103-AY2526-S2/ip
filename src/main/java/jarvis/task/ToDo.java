package jarvis.task;

public class ToDo extends Task {
    /**
     * Constructs a ToDo task with a description.
     *
     * @param task Description of the ToDo task.
     */
    public ToDo(String task) {
        super(task);
    }

    /**
     * Constructs a ToDo task with a description and completion status.
     *
     * @param task Description of the ToDo task.
     * @param isDone Completion status of the ToDo task.
     */
    public ToDo(String task, boolean isDone) {
        super(task, isDone);
    }

    @Override
    public String toString() {
        return "[T]" + super.toString();
    }

    @Override
    public String toDataString() {
        return "T | " + (isDone() ? DONE_FLAG : NOT_DONE_FLAG) + " | " + getDescription();
    }
}
