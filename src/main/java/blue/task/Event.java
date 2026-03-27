package blue.task;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents an event task with a start and end time.
 * An event task has a description, a start date/time, and an end date/time.
 */
public class Event extends Task {
    private static final DateTimeFormatter INPUT_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HHmm");
    private static final DateTimeFormatter OUTPUT_FORMATTER = DateTimeFormatter.ofPattern("dd MMM yyyy, h:mma");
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
        this.from = LocalDateTime.parse(from, INPUT_FORMATTER);
        this.to = LocalDateTime.parse(to, INPUT_FORMATTER);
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
        return "[E]" + status() + desc + " (from: " + from.format(OUTPUT_FORMATTER)
                + " to: " + to.format(OUTPUT_FORMATTER) + ")";
    }
}
