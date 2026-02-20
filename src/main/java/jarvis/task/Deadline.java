package jarvis.task;

public class Deadline extends Task {
    private final TaskDateTime by;

    /**
     * Constructs a Deadline task with a description and deadline.
     *
     * @param description The description of the task.
     * @param by The deadline for the task.
     */
    public Deadline(String description, String by) {
        super(description);
        this.by = TaskDateTime.parse(by);
    }

    public String getBy() {
        return by.toStorageString();
    }

    public String getByDisplay() {
        return by.toDisplayString();
    }

    /**
     * Constructs a Deadline task with a description, deadline, and completion status.
     *
     * @param description The description of the task.
     * @param by The deadline for the task.
     * @param isDone The completion status of the task.
     */
    public Deadline(String description, String by, boolean isDone) {
        super(description, isDone);
        this.by = TaskDateTime.parse(by);
    }

    @Override
    public String toString() {
        return "[D]" + super.toString() + " (by: " + by.toDisplayString() + ")";
    }

    @Override
    public String toDataString() {
        return "D | " + (isDone() ? DONE_FLAG : NOT_DONE_FLAG)
                + " | " + getDescription() + " | " + by.toStorageString();
    }
}
