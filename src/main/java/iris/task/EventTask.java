package iris.task;

import java.time.LocalDateTime;

import iris.StringFormatter;

/**
 * A task that starts at a specific date/time and ends at a specific date/time.
 */
public class EventTask extends Task {
    private LocalDateTime from;
    private LocalDateTime to;

    /**
     * Initialises an event task.
     *
     * @param description Description of this task.
     * @param isDone Completion status of this task.
     * @param from Start time of this task.
     * @param to End time of this task.
     */
    public EventTask(String description, boolean isDone, LocalDateTime from, LocalDateTime to) {
        super(description, isDone);
        this.from = from;
        this.to = to;
    }

    public EventTask(String description, LocalDateTime from, LocalDateTime to) {
        this(description, false, from, to);
    }

    @Override
    public boolean isWithinTimeRange(LocalDateTime start, LocalDateTime end) {
        return from.isAfter(start) && from.isBefore(end);
    }

    @Override
    public TaskType getTaskType() {
        return TaskType.EVENT;
    }

    @Override
    public String toSaveDataFormat() {
        String status = super.isDone() ? "1" : "0";
        return "E | " + status + " | " + super.getDescription() + " | "
                + StringFormatter.toInputDateTimeFormat(from) + " | " + StringFormatter.toInputDateTimeFormat(to);
    }

    @Override
    public String toString() {
        return "[E]" + super.toString()
                + " (from: " + StringFormatter.toOutputDateTimeFormat(from)
                + " to: " + StringFormatter.toOutputDateTimeFormat(to) + ")";
    }
}
