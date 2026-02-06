package blue.command;

import blue.Storage;
import blue.TaskList;

/**
 * Represents a command to exit the application.
 */
public class ByeCommand extends Command {
    @Override
    public String execute(TaskList tasks, Storage storage) {
        return "Bye. Hope to see u again soon!";
    }

    @Override
    public boolean isExit() {
        return true;
    }
}
