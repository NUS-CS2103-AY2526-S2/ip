package blue.command;

import blue.Storage;
import blue.TaskList;

/**
 * Represents a command to display help information about available commands.
 */
public class HelpCommand extends Command {
    @Override
    public String execute(TaskList tasks, Storage storage) {
        return "Available commands:\n"
                + "  - help                           : Show this help message\n"
                + "  - list                           : List all tasks\n"
                + "  - todo <description>             : Add a todo task\n"
                + "  - deadline <desc> /by <date>     : Add a deadline task\n"
                + "  - event <desc> /from <date> /to <date> : Add an event task\n"
                + "  - mark <task numbers>            : Mark tasks as done (e.g., mark 1 2 3)\n"
                + "  - unmark <task numbers>          : Mark tasks as not done (e.g., unmark 1 2)\n"
                + "  - delete <task numbers>          : Delete tasks (e.g., delete 1 3 5)\n"
                + "  - find <keyword>                 : Find tasks containing keyword\n"
                + "  - bye                            : Exit the application\n\n"
                + "Date format: yyyy-MM-dd HHmm (e.g., 2026-12-31 2359)";
    }
}
