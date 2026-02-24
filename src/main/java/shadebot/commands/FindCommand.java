package shadebot.commands;

import java.util.concurrent.atomic.AtomicInteger;

import shadebot.tasks.Task;
import shadebot.tasks.TaskList;

/**
 * Represents a command that searches for tasks in a task list
 * matching a given keyword or query string.
 * <p>
 * The {@code FindCommand} filters tasks based on the provided arguments
 * and returns a formatted list of matching tasks.
 */
public class FindCommand extends Command {
    /**
     * Constructs a {@code FindCommand} with the specified search arguments.
     *
     * @param args the keyword or query string used to find matching tasks
     */
    public FindCommand(String args) {
        super(args);
    }

    /**
     * Executes the find command on the given task list.
     * <p>
     * Matching tasks are numbered starting from 1 and returned as a
     * formatted string.
     *
     * @param tasks the task list to search within
     * @return a formatted string containing all matching tasks
     */
    @Override
    public String execute(TaskList tasks) {
        AtomicInteger i = new AtomicInteger(1);
        return "Here are the matching tasks in your list:"
                + tasks.find(this.getArgs()).stream().map(Task::toString)
                        .reduce("", (x, y) -> x + "\n" + i.getAndIncrement() + ". " + y);
    }
}
