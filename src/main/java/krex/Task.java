package krex;

/**
 * Abstract base class for all task types in Krex.
 * A Task has a description, a completion status, and an optional place.
 * Subclasses include {@link Todo}, {@link Deadline}, and {@link Event}.
 */
public abstract class Task {
    protected String description;
    protected boolean isDone;
    protected String place;

    /**
     * Constructs a new incomplete Task with the given description.
     *
     * @param description Description of the task.
     */
    public Task(String description) {
        assert description != null : "description must not be null";
        this.description = description;
        this.isDone = false;
        this.place = null;
    }

    /**
     * Returns the description of this task.
     *
     * @return The task description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns whether this task has been marked as done.
     *
     * @return {@code true} if the task is done; {@code false} otherwise.
     */
    public boolean isDone() {
        return isDone;
    }

    /**
     * Returns the optional place associated with this task.
     *
     * @return The place string, or {@code null} if none is set.
     */
    public String getPlace() {
        return place;
    }

    /**
     * Sets the place associated with this task.
     *
     * @param place The place to associate with this task.
     */
    public void setPlace(String place) {
        this.place = place;
    }

    // ===== Marking =====

    /**
     * Marks this task as done.
     */
    public void markDone() {
        isDone = true;
    }

    /**
     * Marks this task as not done.
     */
    public void markUndone() {
        isDone = false;
    }

    /**
     * Marks this task as not done.
     * Alias for {@link #markUndone()}.
     */
    public void unmarkDone() {
        markUndone();
    }

    // ===== Display Helpers =====

    /**
     * Returns the status icon: "X" if done, a space otherwise.
     *
     * @return The single-character status icon.
     */
    public String getStatusIcon() {
        return (isDone ? "X" : " ");
    }

    protected String formatPlace() {
        return place == null ? "" : " (at: " + place + ")";
    }

    @Override
    public String toString() {
        return "[" + getStatusIcon() + "] " + description + formatPlace();
    }
}