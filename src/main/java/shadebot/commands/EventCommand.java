package shadebot.commands;

import shadebot.parsers.Parser;
import shadebot.tasks.EventTask;
import shadebot.tasks.Task;
import shadebot.tasks.TaskList;

import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 * Represents a command that adds an event task to the task list.
 */
public class EventCommand extends Command {
    /** Start date and time of the event. */
    private final LocalDateTime from;

    /** End date and time of the event. */
    private final LocalDateTime to;

    /**
     * Constructs an {@code EventCommand} with the given description and duration.
     *
     * @param task description of the event
     * @param from start date and time
     * @param to   end date and time
     */
    public EventCommand(String task, LocalDateTime from, LocalDateTime to) {
        super(task);
        this.from = from;
        this.to = to;
    }

    /**
     * Creates an event task and adds it to the task list.
     *
     * @param tasks task list to add the event to
     * @return a confirmation message for the user
     */
    @Override
    public String execute(TaskList tasks) {
        Task t = new EventTask(this.getArgs(), this.from, this.to);
        return super.add(tasks, t);
    }
}