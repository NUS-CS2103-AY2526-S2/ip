/**
 * Task
 */
public abstract class Task {
    protected String desc;
    protected boolean isDone;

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

    @Override
    public abstract String toString();
}
