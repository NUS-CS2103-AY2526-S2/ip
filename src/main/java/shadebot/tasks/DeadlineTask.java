package shadebot.tasks;

import java.time.LocalDateTime;

/**
 * Represents a task with a deadline.
 * <p>
 * Extends {@link Task} and includes a specific due date and time.
 */
public class DeadlineTask extends Task {
    /** Task type identifier for deadlines. */
    private static final char TYPE = 'D';

    /** The deadline date and time for this task. */
    private final LocalDateTime by;

    /**
     * Constructs a {@code DeadlineTask} with the given description and deadline.
     *
     * @param task the task description
     * @param by   the deadline date and time
     */
    public DeadlineTask(String task, LocalDateTime by) {
        super(task);
        this.by = by;
    }

    /**
     * Returns a string representation of the deadline task, including type,
     * completion status, description, and formatted deadline.
     *
     * @return formatted string representing the deadline task
     */
    @Override
    public String toString() {
        return String.format("[%s]%s (by: %s)", TYPE, super.toString(), this.by.format(Task.DATE_TIME_FORMATTER));
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o) && o instanceof DeadlineTask;
    }
}
