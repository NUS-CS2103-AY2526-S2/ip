package shadebot.commands;

import shadebot.tasks.Task;
import shadebot.tasks.TaskList;

import java.util.ArrayList;

/**
 * Represents a command that marks or unmarks a task in the task list.
 */
public class MarkCommand extends Command {
    /** Whether the task should be marked as done or not done. */
    private final boolean isMark;

    /**
     * Constructs a {@code MarkCommand} with the given task index and action.
     *
     * @param args   one-based index of the task to mark or unmark
     * @param isMark {@code true} to mark as done, {@code false} to mark as not done
     */
    public MarkCommand(String args, boolean isMark) {
        super(args);
        this.isMark = isMark;
    }

    /**
     * Executes the command by marking or unmarking the specified task.
     *
     * @param tasks the task list containing the task
     * @return a user-facing confirmation message
     */
    @Override
    public String execute(TaskList tasks) {
        int idx = Integer.parseInt(this.getArgs());
        return (this.isMark
                ? "Nice! I've marked this task as done:"
                : "OK, I've marked this task as not done yet:")
                + "\n  " + tasks.mark(idx - 1, this.isMark);
    }
}
