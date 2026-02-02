package shadebot.tasks;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * Abstract base class representing a task in ShadeBot.
 * <p>
 * Each task has a description and a completion status.
 * Implements {@link Serializable} for persistence.
 */
public abstract class Task implements Serializable {
    /** Serial version UID for serialization compatibility. */
    @Serial
    private static final long serialVersionUID = 1L;

    /** Standard formatter for displaying dates and times. */
    protected static final DateTimeFormatter
            DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("MMM d yyyy h:mma", Locale.ENGLISH);

    /** Description of the task. */
    private final String task;

    /** Whether the task is marked as done. */
    private boolean isDone;

    /**
     * Constructs a new {@code Task} with the given description.
     * The task is initially not done.
     *
     * @param task the task description
     */
    public Task(String task) {
        this(task, false);
    }

    /**
     * Constructs a new {@code Task} with the given description and completion status.
     *
     * @param task   the task description
     * @param isDone {@code true} if the task is already completed, {@code false} otherwise
     */
    public Task(String task, boolean isDone) {
        this.task = task;
        this.isDone = isDone;
    }

    /**
     * Marks or unmarks the task as done.
     *
     * @param isDone {@code true} to mark as done, {@code false} to mark as not done
     */
    public void mark(boolean isDone) {
        this.isDone = isDone;
    }

    /**
     * Checks whether this task contains the given keyword.
     *
     * @param keyword the keyword to search for
     * @return {@code true} if the keyword is found in this task,
     *         {@code false} otherwise
     */
    public boolean containsKeyword(String keyword) {
        return this.task.contains(keyword);
    }

    /**
     * Returns a string representation of the task, including its status.
     *
     * @return a formatted string representing the task
     */
    @Override
    public String toString() {
        return String.format("[%s] %s", this.isDone ? "X" : " ", this.task);
    }

    /**
     * Compares this task with another object for equality.
     * <p>
     * Two tasks are considered equal if their string representations are identical.
     *
     * @param o the object to compare
     * @return {@code true} if the tasks are equal, {@code false} otherwise
     */
    @Override
    public boolean equals(Object o) {
        return this.toString().equals(o.toString());
    }
}
