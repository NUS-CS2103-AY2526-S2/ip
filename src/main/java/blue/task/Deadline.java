package blue.task;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents a task with a deadline.
 * A deadline task has a description and a specific date and time by which it must be completed.
 */
public class Deadline extends Task {
    protected LocalDateTime by;

    /**
     * Creates a new Deadline task with the specified description and deadline.
     *
     * @param desc The description of the deadline task.
     * @param by The deadline date and time in yyyy-MM-dd HHmm format.
     */
    public Deadline(String desc, String by) {
        super(desc);
        assert by != null && !by.isEmpty() : "by should not be null or empty";
        this.by = LocalDateTime.parse(by, DateTimeFormatter.ofPattern("yyyy-MM-dd HHmm"));
    }

    /**
     * Creates a new Deadline task with the specified description and deadline.
     *
     * @param desc The description of the deadline task.
     * @param by The deadline date and time as a LocalDateTime object.
     */
    public Deadline(String desc, LocalDateTime by) {
        super(desc);
        assert by != null : "by should not be null";
        this.by = by;
    }

    public LocalDateTime getBy() {
        return by;
    }

    @Override
    public String toString() {
        return "[D]" + status() + desc + " (by: " + by.format(DateTimeFormatter.ofPattern("dd MMM yyyy, h:mma")) + ")";
    }
}
