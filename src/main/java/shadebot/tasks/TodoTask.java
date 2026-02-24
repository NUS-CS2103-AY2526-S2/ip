package shadebot.tasks;

/**
 * Represents a simple to-do task without a specific date or time.
 * <p>
 * Extends {@link Task} and is identified by type 'T'.
 */
public class TodoTask extends Task {
    /** Task type identifier for to-do tasks. */
    private static final char TYPE = 'T';

    /**
     * Constructs a {@code TodoTask} with the given description.
     * The task is initially not done.
     *
     * @param task the task description
     */
    public TodoTask(String task) {
        this(task, false);
    }

    /**
     * Constructs a {@code TodoTask} with the given description and completion status.
     *
     * @param task   the task description
     * @param isDone {@code true} if the task is already completed, {@code false} otherwise
     */
    public TodoTask(String task, boolean isDone) {
        super(task, isDone);
    }

    /**
     * Returns a string representation of the to-do task, including type,
     * completion status, and description.
     *
     * @return formatted string representing the to-do task
     */
    @Override
    public String toString() {
        return String.format("[%s]%s", TYPE, super.toString());
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o) && o instanceof TodoTask;
    }
}
