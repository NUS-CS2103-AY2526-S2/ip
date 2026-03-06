package krex;

// minor readability improvement

/**
 * Represents a parsed user command.
 * <p>
 * A command contains the command type and the relevant payload (task, index, keyword)
 * depending on the type.
 */
public class Command {
    public final CommandType type;
    public final Task task;        // for add commands
    public final int index;        // for mark/unmark/delete (1-based)
    public final String keyword;   // for find

    private Command(CommandType type, Task task, int index, String keyword) {
        this.type = type;
        this.task = task;
        this.index = index;
        this.keyword = keyword;
    }

    /** Returns a command that exits the application. */
    public static Command bye() {
        return new Command(CommandType.BYE, null, -1, null);
    }

    /** Returns a command that lists all tasks. */
    public static Command list() {
        return new Command(CommandType.LIST, null, -1, null);
    }

    /** Returns a command that adds a task of the given type. */
    public static Command add(CommandType type, Task task) {
        return new Command(type, task, -1, null);
    }

    /** Returns a command that targets a 1-based task index. */
    public static Command index(CommandType type, int index) {
        return new Command(type, null, index, null);
    }

    /** Returns a command that finds tasks matching the keyword. */
    public static Command find(String keyword) {
        return new Command(CommandType.FIND, null, -1, keyword);
    }
}
