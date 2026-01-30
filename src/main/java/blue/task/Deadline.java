package blue.task;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Deadline task
 */
public class Deadline extends Task {
    protected LocalDateTime by;

    public Deadline(String desc, String by) {
        super(desc);
        this.by = LocalDateTime.parse(by, DateTimeFormatter.ofPattern("yyyy-MM-dd HHmm"));
    }

    public Deadline(String desc, LocalDateTime by) {
        super(desc);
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
    