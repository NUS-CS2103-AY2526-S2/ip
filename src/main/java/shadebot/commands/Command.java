package shadebot.commands;

import shadebot.tasks.Task;
import shadebot.tasks.TaskList;
import shadebot.tasks.TodoTask;

import java.util.ArrayList;

/**
 * Represents an abstract command that can be executed by ShadeBot.
 * <p>
 * Each concrete command parses user-provided arguments and performs
 * an operation on a {@link TaskList}, returning a user-facing response.
 */
public abstract class Command {
    /** Raw arguments supplied to the command. */
    private final String args;

    /**
     * Constructs a command with the given argument string.
     *
     * @param args the arguments associated with this command
     */
    public Command(String args) {
        this.args = args;
    }

    /**
     * Returns the raw argument string for this command.
     *
     * @return the command arguments
     */
    protected String getArgs() {
        return this.args;
    }

    /**
     * Adds a task to the provided task list and returns a formatted
     * confirmation message for the user.
     *
     * @param tasks the task list to add the task to
     * @param t     the task to be added
     * @return a user-friendly confirmation message
     */
    protected String add(TaskList tasks, Task t) {
        return("Got it. I've added this task:\n" +
                "  " + tasks.add(t) + "\n" +
                "Now you have " + tasks.size() + " tasks in the list.");
    }

    /**
     * Executes the command on the given task list.
     *
     * @param tasks the task list this command operates on
     * @return a user-facing message describing the result of execution
     */
    public abstract String execute(TaskList tasks);
}
