package shadebot.commands;

import shadebot.tasks.DeadlineTask;
import shadebot.tasks.Task;
import shadebot.tasks.TaskList;

import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 * Represents a command that adds a deadline task to the task list.
 * <p>
 * A deadline task consists of a description and a date/time by which
 * the task must be completed.
 */
public class DeadlineCommand extends Command {
    /** The deadline by which the task should be completed. */
    private final LocalDateTime by;

    /**
     * Constructs a {@code DeadlineCommand} with the given task description
     * and deadline.
     *
     * @param task the description of the task
     * @param by   the deadline date and time
     */
    public DeadlineCommand(String task, LocalDateTime by) {
        super(task);
        this.by = by;
    }

    /**
     * Executes the command by creating a {@link DeadlineTask} and adding it
     * to the provided task list.
     *
     * @param tasks the task list to add the deadline task to
     * @return a user-facing confirmation message
     */
    @Override
    public String execute(TaskList tasks) {
        Task t = new DeadlineTask(this.getArgs(), this.by);
        return super.add(tasks, t);
    }
}
