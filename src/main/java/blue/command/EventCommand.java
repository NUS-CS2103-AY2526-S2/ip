package blue.command;

import blue.BlueException;
import blue.Storage;
import blue.TaskList;
import blue.Ui;
import blue.task.Event;

/**
 * Represents a command to add an event task to the task list.
 */
public class EventCommand extends Command {
    private String description;
    private String from;
    private String to;

    /**
     * Creates a new EventCommand with the specified description, start time, and end time.
     *
     * @param description The description of the event.
     * @param from The start date and time in yyyy-MM-dd HHmm format.
     * @param to The end date and time in yyyy-MM-dd HHmm format.
     */
    public EventCommand(String description, String from, String to) {
        this.description = description;
        this.from = from;
        this.to = to;
    }

    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) throws BlueException {
        Event event = new Event(description, from, to);
        tasks.add(event);
        ui.showTaskAdded(event, tasks.size());
        storage.save(tasks.getTasks());
    }
}
