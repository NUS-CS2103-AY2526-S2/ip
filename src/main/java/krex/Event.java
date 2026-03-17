package krex;

/**
 * Represents an event task that spans a specific time period.
 * An Event stores the start time ({@code from}) and end time ({@code to})
 * as raw strings, allowing flexible user input formats.
 */

public class Event extends Task {
    private final String from;
    private final String to;

    /**
     * Constructs a new Event task with the given description, start time, and end time.
     *
     * @param description Description of the event.
     * @param from        Start time or date of the event.
     * @param to          End time or date of the event.
     */
    public Event(String description, String from, String to) {
        super(description);
        this.from = from;
        this.to = to;
    }

    /**
     * Returns the description of this event.
     *
     * @return The event description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns the raw start time string as entered by the user.
     *
     * @return The start time string.
     */
    public String getFromRaw() {
        return from;
    }

    /**
     * Returns the raw end time string as entered by the user.
     *
     * @return The end time string.
     */
    public String getToRaw() {
        return to;
    }

    /**
     * {@inheritDoc}
     * Includes the task type indicator [E], the start time, and the end time.
     */
    @Override
    public String toString() {
        return "[E]" + super.toString() + " (from: " + from + " to: " + to + ")";
    }

}