package blue.command;

import blue.BlueException;
import blue.Storage;
import blue.TaskList;
import blue.task.Deadline;

/**
 * Represents a command to add a deadline task to the task list.
 */
public class DeadlineCommand extends Command {
    private final String description;
    private final String by;

    /**
     * Creates a new DeadlineCommand with the specified description and deadline.
     *
     * @param description The description of the deadline task.
     * @param by The deadline date and time in yyyy-MM-dd HHmm format.
     */
    public DeadlineCommand(String description, String by) {
        assert description != null && !description.isEmpty() : "description should not be null or empty";
        assert by != null && !by.isEmpty() : "by should not be null or empty";
        this.description = description;
        this.by = by;
    }

    @Override
    public String execute(TaskList tasks, Storage storage) throws BlueException {
        Deadline deadline = new Deadline(description, by);
        if (tasks.hasDuplicate(deadline)) {
            return "Already on the board:\n  " + deadline;
        }
        tasks.add(deadline);
        storage.save(tasks.getTasks());
        return "On the clock.\n  " + deadline
                + "\n" + tasks.size() + " tasks on the board.";
    }
}
