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
            return "Board's clear. Nothing to do.";
        }
        StringBuilder sb = new StringBuilder("Here's what's on the board:");
        int count = 1;
        for (Task task : tasks.getTasks()) {
            sb.append("\n  ").append(count++).append(". ").append(task.toString());
        }
        return sb.toString();
    }
}
