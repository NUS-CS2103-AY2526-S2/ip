package blue.task;

/**
 * Represents a task in the Blue application.
 * This is an abstract class that serves as the base for all task types.
 */
public abstract class Task {
    protected String desc;
    private boolean isDone;

    /**
     * Creates a new Task with the specified description.
     * The task is initially marked as not done.
     *
     * @param desc The description of the task.
     */
    public Task(String desc) {
        assert desc != null && !desc.isEmpty() : "description should not be null or empty";
        this.desc = desc;
        this.isDone = false;
    }

    /**
     * Returns the status icon of the task.
     *
     * @return "[X] " if task is done, "[ ] " otherwise.
     */
    protected String status() {
        return isDone ? "[X] " : "[ ] ";
    }

    /**
     * Marks the task as done.
     */
    public void mark() {
        this.isDone = true;
    }

    /**
     * Marks the task as not done.
     */
    public void unmark() {
        this.isDone = false;
    }

    public String getDescription() {
        return desc;
    }

    public boolean isDone() {
        return isDone;
    }

    public void setDone(boolean isDone) {
        this.isDone = isDone;
    }

    @Override
    public abstract String toString();
}
