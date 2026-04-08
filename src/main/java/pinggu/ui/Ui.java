package pinggu.ui;

import pinggu.task.Task;
import pinggu.task.TaskList;

/**
 * Handles user interactions.
 * Reads input and prints messages to console.
 */
public class Ui {

    private String format(String... lines) {
        StringBuilder sb = new StringBuilder();
        for (String line : lines) {
            sb.append(line).append("\n");
        }
        return sb.toString();
    }

    private String formatTaskList(TaskList tasks) {
        assert tasks != null : "TaskList to print cannot be null";
        StringBuilder sb = new StringBuilder("Here are the tasks in your list:\n");
        int counter = 1;
        for (Task task : tasks.getTasks()) {
            sb.append(counter).append(".").append(task.toString()).append("\n");
            counter++;
        }
        return sb.toString();
    }

    /**
     * Displays welcome message when program is run.
     */
    public String showWelcomeMessage() {
        return "Hello! I'm Pinggu.\nWhat can I do for you?";

    }

    /**
     * Displays exit message when user quits the program.
     */
    public String showExitMessage() {
        return format("Bye! Pinggu hopes to see you again soon!", "Exiting in 3 seconds.");
    }

    /**
     * Displays list of all tasks currently in TaskList with their indexing and description.
     *
     * @param tasks The TaskList object holding tasks to display.
     * @return Message showing all tasks in task list.
     */
    public String printTaskList(TaskList tasks) {
        return formatTaskList(tasks);
    }

    /**
     * Displays message to show Task is deleted and remaining tasks in TaskList.
     *
     * @param task The task object to be deleted.
     * @param size The number of remaining Tasks in TaskList.
     * @return Message showing that task is deleted.
     */
    public String showDeleteMessage(Task task, int size) {
        assert task != null : "Task to show in delete message cannot be null";
        return format("Noted. Pinggu has removed this task:",
                " " + task.toString(),
                "Now you have " + size + " tasks in the list.");
    }

    /**
     * Displays message to show Task is added and new number of tasks in TaskList.
     *
     * @param task The Task object to be added.
     * @param size The new number of tasks in TaskList.
     * @return Message showing that task is added and size of task list.
     */
    public String showAddMessage(Task task, int size) {
        assert task != null : "Task to show in add message cannot be null";
        return format("Got it. Pinggu has added this task:",
                " " + task.toString(),
                "Now you have " + size + " tasks in the list."
        );
    }

    /**
     * Displays message to show that Task is marked as done.
     *
     * @param task The task to be marked as done.
     * @return Message showing that task is marked.
     */
    public String showMarkTaskMessage(Task task) {
        assert task != null : "Task to show in mark message cannot be null";
        return format("Nice! I've marked this task as done:", task.toString());
    }

    /**
     * Displays message to show that Task is not done.
     *
     * @param task The task to be marked as not done.
     * @return Message that task is unmarked.
     */
    public String showUnmarkTaskMessage(Task task) {
        assert task != null : "Task to show in unmark message cannot be null";
        return format("OK, I've marked this task as not done yet:", task.toString());
    }

    /**
     * Displays list of tasks with the keyword.
     *
     * @param tasks TaskList containing our filtered tasks with the keyword.
     * @return Message showing tasks with the keyword.
     */
    public String showFindMessage(TaskList tasks) {
        if (tasks.getSize() == 0) {
            return format("Pinggu has no tasks to show you.");
        }
        return formatTaskList(tasks);
    }

    /**
     * Shows the error message.
     *
     * @param message Error message to be shown.
     * @return Error message.
     */
    public String showErrorMessage(String message) {
        assert message != null : "Error message to show cannot be null";
        return "Noot noot! " + message;
    }

    /**
     * Displays message when user tries to add duplicate task.
     *
     * @param task The duplicate task to be added.
     * @return Message that tasks already exists in TaskList.
     */
    public String showDuplicateTaskMessage(Task task) {
        return format("Noot noot! This task already exists in your list:",
                " " + task.toString(),
                "Pinggu will not add this task.");
    }
}
