/**
 * Task
 */
public class Task {
    protected String desc;
    protected boolean isDone;

    /**
     * Task constructor
     */
    public Task(String desc) {
        this.desc = desc;
        this.isDone = false;
    }

    public String getDesc() {
        return (isDone ? "[X] " : "[ ] ") + desc;
    }

    public void mark() {
        this.isDone = true;
    }

    public void unmark() {
        this.isDone = false;
    }
}
