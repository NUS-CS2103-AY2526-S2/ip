package blue.command;

import blue.Storage;
import blue.TaskList;
import blue.task.Task;

/**
 * Represents a command to list all tasks in the task list.
 */
public class ListCommand extends Command {
    @Override
    public String execute(TaskList tasks, Storage storage) {
        if (tasks.size() == 0) {
            return "Your task list is empty. Add some tasks to get started!";
        }
        StringBuilder sb = new StringBuilder("Here are the tasks in your list:");
        int count = 1;
        for (Task task : tasks.getTasks()) {
            sb.append("\n  ").append(count++).append(". ").append(task.toString());
        }
        return sb.toString();
    }
}
