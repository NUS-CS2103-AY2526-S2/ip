package blue.task;

/**
 * Todo task
 */
public class Todo extends Task {
    public Todo(String desc) {
        super(desc);
    }

    @Override
    public String toString() {
        return "[T]" + status() + desc;
    }
}
