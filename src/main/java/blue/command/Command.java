package blue.command;

import blue.BlueException;
import blue.Storage;
import blue.TaskList;

/**
 * Represents an executable command in the Blue application.
 * All specific command types extend this abstract class.
 */
public abstract class Command {
    /**
     * Executes the command with the given task list and storage.
     *
     * @param tasks The task list to operate on.
     * @param storage The storage to save tasks.
     * @return The response message string.
     * @throws BlueException If an error occurs during command execution.
     */
    public abstract String execute(TaskList tasks, Storage storage) throws BlueException;
    
    /**
     * Returns whether this command causes the application to exit.
     *
     * @return True if this is an exit command, false otherwise.
     */
    public boolean isExit() {
        return false;
    }
}
