package krex;

/**
 * Represents a todo task without any date or time attached.
 */

public class Todo extends Task {
    public Todo(String description) {
        super(description);
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "[T]" + super.toString();
    }
}
