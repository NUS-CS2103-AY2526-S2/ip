package iris.command;

import java.time.Duration;

import iris.Storage;
import iris.TaskList;
import iris.exception.InvalidCommandException;

/**
 * Represents a command to list the tasks due within the next week.
 */
public class RemindCommand extends Command {
    public static final Duration ONE_WEEK = Duration.ofDays(7);

    @Override
    public String execute(TaskList taskList, Storage storage) throws InvalidCommandException {
        if (taskList.getNumTasks() == 0) {
            throw new InvalidCommandException("There are no tasks right now.");
        }

        TaskList tasksDue = taskList.getTasksDue(ONE_WEEK);

        return "Here are the tasks for this week:\n" + tasksDue;
    }
}
