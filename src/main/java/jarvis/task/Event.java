package jarvis.task;

import java.time.LocalDateTime;

public class Event extends Task {
    private final String from;
    private final String to;
    private final LocalDateTime fromDateTime;
    private final LocalDateTime toDateTime;

    /**
     * Constructs an Event task with a description, start time, and end time.
     *
     * @param description The description of the event.
     * @param from The start time of the event.
     * @param to The end time of the event.
     */
    public Event(String description, String from, String to) {
        super(description);
        this.from = from;
        this.to = to;
        this.fromDateTime = LocalDateTime.parse(from);
        this.toDateTime = LocalDateTime.parse(to);
    }

    /**
     * Constructs an Event task with a description, start time, end time, and completion status.
     *
     * @param description The description of the event.
     * @param from The start time of the event.
     * @param to The end time of the event.
     * @param isDone The completion status of the event.
     */
    public Event(String description, String from, String to, boolean isDone) {
        super(description, isDone);
        this.from = from;
        this.to = to;
        this.fromDateTime = LocalDateTime.parse(from);
        this.toDateTime = LocalDateTime.parse(to);
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    @Override 
    public String toString() {
        return "[E]" + super.toString() + " (from: " + from + " to " + to + ")";
    }

    @Override
    public String toDataString() {
        return "E | " + (isDone() ? DONE_FLAG : NOT_DONE_FLAG) + " | " + getDescription() + " | " + from + " | " + to;
    }
}
