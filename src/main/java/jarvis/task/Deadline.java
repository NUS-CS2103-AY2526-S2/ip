package jarvis.task;

import java.time.LocalDateTime;

public class Deadline extends Task {
    private final String by;
    private final LocalDateTime byDateTime;

    /**
     * Constructs a Deadline task with a description and deadline.
     *
     * @param description The description of the task.
     * @param by The deadline for the task.
     */
    public Deadline(String description, String by) {
        super(description);
        this.by = by;
        this.byDateTime = null;
    }

    public String getBy() {
        return by;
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
        this.by = by;
        this.byDateTime = LocalDateTime.parse(by);
    }

    @Override
    public String toString() {
        return "[D]" + super.toString() + " (by: " + by + ")";
    }

    @Override
    public String toDataString() {
        return "D | " + (isDone() ? DONE_FLAG : NOT_DONE_FLAG) + " | " + getDescription() + " | " + by;
    }
}
