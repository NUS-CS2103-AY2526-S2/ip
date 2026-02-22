package blue.command;

import blue.Storage;
import blue.TaskList;
import blue.task.Task;

/**
 * Find command
 */
public class FindCommand extends Command {
    private final String keyword;

    /**
     * Creates a new FindCommand with the specified keyword.
     *
     * @param keyword The keyword to search for in task descriptions.
     */
    public FindCommand(String keyword) {
        assert keyword != null && !keyword.isEmpty() : "keyword should not be null or empty";
        this.keyword = keyword;
    }

    @Override
    public String execute(TaskList tasks, Storage storage) {
        TaskList matchingTasks = tasks.find(keyword);
        if (matchingTasks.size() == 0) {
            return "Nothing matched. Try a different keyword.";
        }
        StringBuilder sb = new StringBuilder("Found these:");
        int count = 1;
        for (Task task : matchingTasks.getTasks()) {
            sb.append("\n  ").append(count++).append(". ").append(task.toString());
        }
        return sb.toString();
    }
}
