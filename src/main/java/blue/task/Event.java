package blue.task;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents an event task with a start and end time.
 * An event task has a description, a start date/time, and an end date/time.
 */
public class Event extends Task {
    protected LocalDateTime from;
    protected LocalDateTime to;

    /**
     * Creates a new Event task with the specified description, start time, and end time.
     *
     * @param desc The description of the event.
     * @param from The start date and time in yyyy-MM-dd HHmm format.
     * @param to The end date and time in yyyy-MM-dd HHmm format.
     */
    public Event(String desc, String from, String to) {
        super(desc);
        assert from != null && !from.isEmpty() : "from should not be null or empty";
        assert to != null && !to.isEmpty() : "to should not be null or empty";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HHmm");
        this.from = LocalDateTime.parse(from, formatter);
        this.to = LocalDateTime.parse(to, formatter);
    }

    /**
     * Creates a new Event task with the specified description, start time, and end time.
     *
     * @param desc The description of the event.
     * @param from The start date and time as a LocalDateTime object.
     * @param to The end date and time as a LocalDateTime object.
     */
    public Event(String desc, LocalDateTime from, LocalDateTime to) {
        super(desc);
        assert from != null : "from should not be null";
        assert to != null : "to should not be null";
        this.from = from;
        this.to = to;
    }

    public LocalDateTime getFrom() {
        return from;
    }

    public LocalDateTime getTo() {
        return to;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, h:mma");
        return "[E]" + status() + desc + " (from: " + from.format(formatter)
                + " to: " + to.format(formatter) + ")";
    }
}
