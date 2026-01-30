package shadebot.commands;

import shadebot.tasks.Task;
import shadebot.tasks.TaskList;
import shadebot.tasks.TodoTask;

import java.util.ArrayList;

/**
 * Represents a command that adds a todo task to the task list.
 */
public class TodoCommand extends Command{
    /**
     * Constructs a {@code TodoCommand} with the given task description.
     *
     * @param args the description of the todo task
     */
    public TodoCommand(String args) {
        super(args);
    }

    /**
     * Executes the command by creating a {@link TodoTask} and adding it
     * to the provided task list.
     *
     * @param tasks the task list to add the todo task to
     * @return a user-facing confirmation message
     */
    @Override
    public String execute(TaskList tasks) {
        Task t = new TodoTask(this.getArgs());
        return("Got it. I've added this task:\n" +
                "  " + tasks.add(t) + "\n" +
                "Now you have " + tasks.size() + " tasks in the list.");
    }
}
