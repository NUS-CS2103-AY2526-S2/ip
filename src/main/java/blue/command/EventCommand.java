package blue.command;

import blue.BlueException;
import blue.Storage;
import blue.TaskList;
import blue.task.Event;

/**
 * Represents a command to add an event task to the task list.
 */
public class EventCommand extends Command {
    private final String description;
    private final String from;
    private final String to;

    /**
     * Creates a new EventCommand with the specified description, start time, and end time.
     *
     * @param description The description of the event.
     * @param from The start date and time in yyyy-MM-dd HHmm format.
     * @param to The end date and time in yyyy-MM-dd HHmm format.
     */
    public EventCommand(String description, String from, String to) {
        assert description != null && !description.isEmpty() : "description should not be null or empty";
        assert from != null && !from.isEmpty() : "from should not be null or empty";
        assert to != null && !to.isEmpty() : "to should not be null or empty";
        this.description = description;
        this.from = from;
        this.to = to;
    }

    @Override
    public String execute(TaskList tasks, Storage storage) throws BlueException {
        Event event = new Event(description, from, to);
        if (tasks.hasDuplicate(event)) {
            return "Already on the board:\n  " + event;
        }
        tasks.add(event);
        storage.save(tasks.getTasks());
        return "Saved it.\n  " + event
                + "\n" + tasks.size() + " tasks on the board.";
    }
}
