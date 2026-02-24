package shadebot.tasks;

import java.time.LocalDateTime;

/**
 * Represents a task that occurs over a specific time period.
 * <p>
 * Extends {@link Task} and includes start and end date-times.
 */
public class EventTask extends Task {
    /** Task type identifier for events. */
    private static final char TYPE = 'E';

    /** The start date and time of the event. */
    private final LocalDateTime from;

    /** The end date and time of the event. */
    private final LocalDateTime to;

    /**
     * Constructs an {@code EventTask} with the given description, start, and end times.
     *
     * @param task the task description
     * @param from the start date and time of the event
     * @param to   the end date and time of the event
     */
    public EventTask(String task, LocalDateTime from, LocalDateTime to) {
        super(task);
        this.from = from;
        this.to = to;
    }

    /**
     * Returns a string representation of the event task, including type,
     * completion status, description, and formatted start and end times.
     *
     * @return formatted string representing the event task
     */
    @Override
    public String toString() {
        return String.format("[%s]%s (from: %s to: %s)", TYPE, super.toString(),
                this.from.format(Task.DATE_TIME_FORMATTER), this.to.format(Task.DATE_TIME_FORMATTER));
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o) && o instanceof EventTask;
    }
}
