package blue;

import java.util.Scanner;

import blue.task.Task;

/**
 * Ui class
 */
public class Ui {
    private Scanner scanner;

    public Ui() {
        this.scanner = new Scanner(System.in);
    }

    public String readCommand() {
        System.out.print("[You]: ");
        return scanner.nextLine();
    }

    public void showWelcome() {
        showMessage("Hello! I'm Blue");
        showMessage("What can I do for u?");
    }

    public void showGoodbye() {
        showMessage("Bye. Hope to see u again soon!");
    }

    public void showMessage(String message) {
        System.out.println("[Blue]: " + message);
    }

    public void showTaskAdded(Task task, int taskCount) {
        showMessage("Got it. I've added this task:");
        System.out.println("         " + task.toString());
        System.out.println("        Now you have " + taskCount + " tasks in the list.");
    }

    public void showTaskMarked(Task task) {
        showMessage("Nice! I've marked this task as done:");
        System.out.println("         " + task);
    }

    public void showTaskUnmarked(Task task) {
        showMessage("OK, I've marked this task as not done yet:");
        System.out.println("         " + task);
    }

    public void showTaskDeleted(Task task, int taskCount) {
        showMessage("Noted. I've removed this task:");
        System.out.println("         " + task);
        showMessage("Now you have " + taskCount + " tasks in the list.");
    }

    public void showTaskList(TaskList tasks) {
        showMessage("Here are the tasks in your list:");
        int count = 1;
        for (Task task : tasks.getTasks()) {
            System.out.println("          " + count++ + "." + task.toString());
        }
    }

    public void showMatchingTasks(TaskList matchingTasks) {
        showMessage("Here are the matching tasks:");
        int count = 1;
        for (Task task : matchingTasks.getTasks()) {
            System.out.println("          " + count++ + "." + task.toString());
        }
    }

    public void close() {
        scanner.close();
    }
}
