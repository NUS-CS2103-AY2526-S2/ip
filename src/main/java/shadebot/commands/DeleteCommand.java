package shadebot.commands;

import shadebot.tasks.Task;
import shadebot.tasks.TaskList;

import java.util.ArrayList;

/**
 * Represents a command that deletes a task from the task list.
 * <p>
 * The task to be deleted is specified by its one-based index as provided
 * in the command arguments.
 */
public class DeleteCommand extends Command {
    /**
     * Constructs a {@code DeleteCommand} with the given argument string.
     *
     * @param args the one-based index of the task to delete
     */
    public DeleteCommand(String args) {
        super(args);
    }

    /**
     * Executes the command by removing the specified task from the task list.
     *
     * @param tasks the task list to remove the task from
     * @return a user-facing confirmation message
     */
    @Override
    public String execute(TaskList tasks) {
        int idx = Integer.parseInt(this.getArgs()) - 1;
        return "Noted. I've removed this task:\n" +
                "  " + tasks.remove(idx) + "\n" +
                "Now you have " + tasks.size() + " tasks in the list.";
    }
}