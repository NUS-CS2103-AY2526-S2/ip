package blue.command;

import blue.BlueException;
import blue.Storage;
import blue.TaskList;
import blue.Ui;
import blue.task.Todo;

/**
 * Represents a command to add a todo task to the task list.
 */
public class TodoCommand extends Command {
    private String description;

    /**
     * Creates a new TodoCommand with the specified description.
     *
     * @param description The description of the todo task.
     */
    public TodoCommand(String description) {
        this.description = description;
    }

    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) throws BlueException {
        Todo todo = new Todo(description);
        tasks.add(todo);
        ui.showTaskAdded(todo, tasks.size());
        storage.save(tasks.getTasks());
    }
}
