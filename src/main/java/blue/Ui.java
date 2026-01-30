package blue;

import java.util.Scanner;

import blue.task.Task;

/**
 * Handles all interactions with the user.
 * This class manages input reading and output display for the Blue application.
 */
public class Ui {
    private Scanner scanner;

    /**
     * Creates a new Ui object and initializes the scanner for user input.
     */
    public Ui() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Reads a command from the user.
     *
     * @return The user's input string.
     */
    public String readCommand() {
        System.out.print("[You]: ");
        return scanner.nextLine();
    }

    /**
     * Displays the welcome message to the user.
     */
    public void showWelcome() {
        showMessage("Hello! I'm Blue");
        showMessage("What can I do for u?");
    }

    /**
     * Displays the goodbye message to the user.
     */
    public void showGoodbye() {
        showMessage("Bye. Hope to see u again soon!");
    }

    /**
     * Displays a message to the user.
     *
     * @param message The message to display.
     */
    public void showMessage(String message) {
        System.out.println("[Blue]: " + message);
    }

    /**
     * Displays a message confirming that a task has been added.
     *
     * @param task The task that was added.
     * @param taskCount The total number of tasks in the list.
     */
    public void showTaskAdded(Task task, int taskCount) {
        showMessage("Got it. I've added this task:");
        System.out.println("         " + task.toString());
        System.out.println("        Now you have " + taskCount + " tasks in the list.");
    }

    /**
     * Displays a message confirming that a task has been marked as done.
     *
     * @param task The task that was marked.
     */
    public void showTaskMarked(Task task) {
        showMessage("Nice! I've marked this task as done:");
        System.out.println("         " + task);
    }

    /**
     * Displays a message confirming that a task has been marked as not done.
     *
     * @param task The task that was unmarked.
     */
    public void showTaskUnmarked(Task task) {
        showMessage("OK, I've marked this task as not done yet:");
        System.out.println("         " + task);
    }

    /**
     * Displays a message confirming that a task has been deleted.
     *
     * @param task The task that was deleted.
     * @param taskCount The total number of tasks remaining in the list.
     */
    public void showTaskDeleted(Task task, int taskCount) {
        showMessage("Noted. I've removed this task:");
        System.out.println("         " + task);
        showMessage("Now you have " + taskCount + " tasks in the list.");
    }

    /**
     * Displays all tasks in the task list.
     *
     * @param tasks The TaskList containing all tasks to display.
     */
    public void showTaskList(TaskList tasks) {
        showMessage("Here are the tasks in your list:");
        int count = 1;
        for (Task task : tasks.getTasks()) {
            System.out.println("          " + count++ + "." + task.toString());
        }
    }

    /**
     * Displays all matching tasks from a search.
     *
     * @param matchingTasks The TaskList containing matching tasks.
     */
    public void showMatchingTasks(TaskList matchingTasks) {
        showMessage("Here are the matching tasks:");
        int count = 1;
        for (Task task : matchingTasks.getTasks()) {
            System.out.println("          " + count++ + "." + task.toString());
        }
    }

    /**
     * Closes the scanner and releases resources.
     */
    public void close() {
        scanner.close();
    }
}
