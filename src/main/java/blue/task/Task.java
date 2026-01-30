package blue.task;

/**
 * Task
 */
public abstract class Task {
    protected String desc;
    private boolean isDone;

    /**
     * Task constructor
     */
    public Task(String desc) {
        this.desc = desc;
        this.isDone = false;
    }

    protected String status() {
        return isDone ? "[X] " : "[ ] ";
    }

    public void mark() {
        this.isDone = true;
    }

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
