package blue.command;

import blue.BlueException;
import blue.Storage;
import blue.TaskList;
import blue.task.Todo;

/**
 * Represents a command to add a todo task to the task list.
 */
public class TodoCommand extends Command {
    private final String description;

    /**
     * Creates a new TodoCommand with the specified description.
     *
     * @param description The description of the todo task.
     */
    public TodoCommand(String description) {
        assert description != null && !description.isEmpty() : "description should not be null or empty";
        this.description = description;
    }

    @Override
    public String execute(TaskList tasks, Storage storage) throws BlueException {
        Todo todo = new Todo(description);
        if (tasks.hasDuplicate(todo)) {
            return "Already on the board:\n  " + todo;
        }
        tasks.add(todo);
        storage.save(tasks.getTasks());
        return "Locked in.\n  " + todo
                + "\n" + tasks.size() + " tasks on the board.";
    }
}
