package blue.command;

import blue.Storage;
import blue.TaskList;

/**
 * Represents a command to exit the application.
 */
public class ByeCommand extends Command {
    @Override
    public String execute(TaskList tasks, Storage storage) {
        return "Later. Don't get lost out there.";
    }

    @Override
    public boolean isExit() {
        return true;
    }
}
