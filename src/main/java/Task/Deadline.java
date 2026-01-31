package Task;

import java.time.LocalDateTime;

public class Deadline extends Task {
    /** Constructs a Deadline task with a description and deadline.
     * @param description The description of the task.
     * @param by The deadline for the task.
     */
    public Deadline(String description, String by) {
        super(description);
        this.by = by;
    }

    public String getBy() {
        return by;
    }

    /** Constructs a Deadline task with a description, deadline, and completion status.
     * @param description The description of the task.
     * @param by The deadline for the task.
     * @param isDone The completion status of the task.
     */
    public Deadline(String description, String by, boolean isDone) {
        super(description, isDone);
        this.by = by;
        byDateTime = LocalDateTime.parse(by);
    }

    public String by;
    public LocalDateTime byDateTime;

    @Override
    public String toString() {
        return "[D]" + super.toString() + " (by: " + by + ")";
    }

    @Override
    public String toDataString() {
        return "D | " + (isDone ? "1" : "0") + " | " + description + " | " + by;
    }
}
