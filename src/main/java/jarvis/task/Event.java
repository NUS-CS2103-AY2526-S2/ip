package jarvis.task;

public class Event extends Task {
    private final TaskDateTime from;
    private final TaskDateTime to;

    /**
     * Constructs an Event task with a description, start time, and end time.
     *
     * @param description The description of the event.
     * @param from The start time of the event.
     * @param to The end time of the event.
     */
    public Event(String description, String from, String to) {
        super(description);
        this.from = TaskDateTime.parse(from);
        this.to = TaskDateTime.parse(to);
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
        this.from = TaskDateTime.parse(from);
        this.to = TaskDateTime.parse(to);
    }

    public String getFrom() {
        return from.toStorageString();
    }

    public String getTo() {
        return to.toStorageString();
    }

    public String getFromDisplay() {
        return from.toDisplayString();
    }

    public String getToDisplay() {
        return to.toDisplayString();
    }

    @Override 
    public String toString() {
        return "[E]" + super.toString() + " (from: " + from.toDisplayString()
                + " to " + to.toDisplayString() + ")";
    }

    @Override
    public String toDataString() {
        return "E | " + (isDone() ? DONE_FLAG : NOT_DONE_FLAG)
                + " | " + getDescription() + " | " + from.toStorageString()
                + " | " + to.toStorageString();
    }
}
