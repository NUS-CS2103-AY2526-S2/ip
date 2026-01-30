package shadebot.commands;

import shadebot.tasks.Task;
import shadebot.tasks.TaskList;

import java.util.ArrayList;

/**
 * Represents a command that lists all tasks in the task list.
 */
public class ListCommand extends Command {
    /**
     * Constructs a {@code ListCommand} with no arguments.
     */
    public ListCommand() {
        super("");
    }

    /**
     * Executes the command by returning a formatted list of all tasks.
     *
     * @param tasks the task list to be listed
     * @return a user-facing string containing all tasks
     */
    @Override
    public String execute(TaskList tasks) {
        return tasks.list();
    }
}
