package luna;

import java.time.LocalDate;
import java.util.ArrayList;

import luna.exception.LunaException;
import luna.parser.Parser;
import luna.storage.Storage;
import luna.task.Deadline;
import luna.task.Event;
import luna.task.Task;
import luna.task.TaskList;
import luna.task.Todo;
import luna.ui.Ui;

/**
 * Runs the Luna task manager.
 * Reads commands from standard input and prints responses to standard output.
 */
public class Luna {
    private final TaskList tasks;
    private final Storage storage = new Storage();
    private final Ui ui = new Ui();
    private boolean shouldExit;

    /**
     * Creates a Luna instance and loads saved tasks from storage.
     */
    public Luna() {
        TaskList loadedTasks;
        try {
            loadedTasks = new TaskList(storage.load());
        } catch (LunaException e) {
            ui.showError("Warning: could not load saved tasks.");
            loadedTasks = new TaskList();
        }
        tasks = loadedTasks;
        shouldExit = false;
    }

    /**
     * Returns Luna's welcome message for the GUI.
     *
     * @return welcome message text
     */
    public String getWelcomeMessage() {
        return "Hello! I'm Luna\nWhat can I do for you?\n";
    }

    /**
     * Generates a response for the user's input for MainWindow.java
     *
     * @param input user input
     * @return Luna's response as a String
     */
    public String getResponse(String input) {
        try {
            return executeInput(input);
        } catch (LunaException e) {
            return e.getMessage();
        }
    }

    /**
     * Returns whether the app should exit for MainWindow.java
     *
     * @return true if Luna should terminate, false otherwise
     */
    public boolean isExit() {
        return shouldExit;
    }

    /**
     * Starts the application.
     *
     * @param args command-line arguments (unused).
     */
    public static void main(String[] args) {
        new Luna().run();
    }

    /**
     * Runs the main program loop: reads commands and executes them until "bye".
     */
    private void run() {
        while (true) {
            String input = ui.readCommand();

            try {
                String response = executeInput(input);
                System.out.println(response);
            } catch (LunaException e) {
                ui.showError(e.getMessage());
            }

            ui.showLine();

            if (shouldExit) {
                ui.close();
                break;
            }
        }
    }

    /**
     * Parses and executes one full user input line, returning the response text.
     *
     * @param input raw user input
     * @return response text
     * @throws LunaException if input is invalid or command fails
     */
    private String executeInput(String input) throws LunaException {
        String[] parts = Parser.parse(input);

        assert parts != null : "Parser.parse should never return null";
        assert parts.length == 2 : "Parser.parse should return [command, rest]";

        String command = parts[0];
        String rest = parts[1];

        assert command != null && !command.isBlank() : "command should not be null";
        assert rest != null : "rest should not be null";

        if (command.equals("bye")) {
            shouldExit = true;
            return "Bye. Hope to see you again soon!";
        }

        return handleCommand(command, rest);
    }

    /**
     * Executes a single user command.
     *
     * @param command command word from user input (e.g. {@code todo})
     * @param rest rest of user input after command word
     * @return response string
     * @throws LunaException if command is invalid or cannot be executed
     */
    private String handleCommand(String command, String rest) throws LunaException {
        switch (command) {
        case "list":
            return formatTaskList(tasks);
        case "find":
            return findTasks(rest);
        case "mark":
            return markTask(rest);
        case "unmark":
            return unmarkTask(rest);
        case "delete":
            return deleteTask(rest);
        case "todo":
            return addTodo(rest);
        case "deadline":
            return addDeadline(rest);
        case "event":
            return addEvent(rest);
        default:
            throw new LunaException("I'm sorry, I don't know what that means.");
        }
    }

    /**
     * Formats the given task list into a numbered multi-line string for display.
     *
     * @param tasks the task list to format
     * @return a string containing all tasks in the list, or a message if the list is empty
     */
    private String formatTaskList(TaskList tasks) {
        if (tasks.size() == 0) {
            return "(No tasks yet.)";
        }

        StringBuilder sb = new StringBuilder(); // more efficient than String for long text
        sb.append("Here are the tasks in your list:");

        for (int i = 0; i < tasks.size(); i++) {
            sb.append("\n").append(i + 1).append(". ").append(tasks.get(i));
        }
        return sb.toString();
    }

    /**
     * Finds tasks whose descriptions contain the given keyword (case-insensitive).
     *
     * @param rest rest of user input after command word {@code find}
     * @return response string
     * @throws LunaException if the keyword is missing
     */
    private String findTasks(String rest) throws LunaException {
        String keyword = Parser.parseKeyword(rest).toLowerCase();
        assert keyword != null : "Parser.parseKeyword should not return null";

        ArrayList<Task> matchingTasks = new ArrayList<>();
        for (int i = 0; i < tasks.size(); i++) {
            Task task = tasks.get(i);
            String desc = task.getDescription().toLowerCase();
            if (desc.contains(keyword)) {
                matchingTasks.add(task);
            }
        }

        if (matchingTasks.isEmpty()) {
            return "(No matching tasks found.)";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Here are the matching tasks in your list:");
        for (int i = 0; i < matchingTasks.size(); i++) {
            sb.append("\n").append(i + 1).append(". ").append(matchingTasks.get(i));
        }
        return sb.toString();
    }

    /**
     * Marks the task at the given task number as done.
     *
     * @param rest rest of user input after command word {@code mark}
     * @return response string
     * @throws LunaException if task number is invalid or task is already marked as done
     */
    private String markTask(String rest) throws LunaException {
        int index = Parser.parseIndex(rest, "mark", tasks.size());
        assert index >= 0 && index < tasks.size() : "parseIndex returned out-of-range index";

        Task task = tasks.get(index);
        assert task != null : "TaskList.get should not return null";

        if (task.isDone()) {
            throw new LunaException("This task is already marked as done.");
        }

        task.markDone();
        storage.save(tasks.getUnmodifiableList());
        return "Nice! I've marked this task as done:\n" + task;
    }

    /**
     * Unmarks the task at the given task number (marks it as not done).
     *
     * @param rest rest of user input after command word {@code unmark}
     * @return response string
     * @throws LunaException if the task number is invalid or the task is not yet marked as done
     */
    private String unmarkTask(String rest) throws LunaException {
        int index = Parser.parseIndex(rest, "unmark", tasks.size());
        assert index >= 0 && index < tasks.size() : "parseIndex returned out-of-range index";

        Task task = tasks.get(index);
        assert task != null : "TaskList.get should not return null";

        if (!task.isDone()) {
            throw new LunaException("This task is not yet marked as done.");
        }

        task.markUndone();
        storage.save(tasks.getUnmodifiableList());
        return "OK, I've marked this task as not done yet:\n" + task;
    }

    /**
     * Deletes the task at the given task number.
     *
     * @param rest rest of user input after command word {@code delete}
     * @return response string
     * @throws LunaException if the task number is invalid
     */
    private String deleteTask(String rest) throws LunaException {
        int index = Parser.parseIndex(rest, "delete", tasks.size());
        assert index >= 0 && index < tasks.size() : "parseIndex returned out-of-range index";

        Task deletedTask = tasks.remove(index);
        assert deletedTask != null : "TaskList.remove should not return null";

        storage.save(tasks.getUnmodifiableList());
        return "Noted. I've removed this task:\n" + deletedTask
                + "\nNow you have " + tasks.size() + " tasks in the list.";
    }

    /**
     * Adds a task to the task list and prints a confirmation message.
     *
     * @param task task to add.
     * @return response string
     * @throws LunaException if the task cannot be added.
     */
    private String addTask(Task task) throws LunaException {
        tasks.add(task);
        storage.save(tasks.getUnmodifiableList());
        return "Got it. I've added this task:\n" + task
                + "\nNow you have " + tasks.size() + " tasks in the list.";
    }

    /**
     * Adds a {@code Todo} task using the given user input.
     *
     * @param rest rest of user input after command word {@code todo}
     * @return response string
     * @throws LunaException if the description is missing
     */
    private String addTodo(String rest) throws LunaException {
        String desc = Parser.parseTodo(rest);
        assert desc != null && !desc.isBlank() : "Parser.parseTodo should not return null";
        return addTask(new Todo(desc));
    }

    /**
     * Adds a {@code Deadline} task using the given user input.
     *
     * @param rest rest of user input after command word {@code deadline}
     * @return response string
     * @throws LunaException if the input format is invalid
     */
    private String addDeadline(String rest) throws LunaException {
        String[] parts = Parser.parseDeadline(rest); // [desc, by]
        String desc = parts[0];
        String by = parts[1];

        LocalDate byDate = Deadline.parseDate(by);
        assert byDate != null : "Deadline.parseDate should not return null";

        return addTask(new Deadline(desc, byDate));
    }

    /**
     * Adds an {@code Event} task using the given user input.
     *
     * @param rest rest of user input after command word {@code event}
     * @return response string
     * @throws LunaException if the input format is invalid
     */
    private String addEvent(String rest) throws LunaException {
        String[] parts = Parser.parseEvent(rest); // [desc, from, to]
        String desc = parts[0];
        String from = parts[1];
        String to = parts[2];

        LocalDate startDate = Event.parseDate(from);
        LocalDate endDate = Event.parseDate(to);
        if (startDate.isAfter(endDate)) {
            throw new LunaException("The start date must be before the end date");
        }

        return addTask(new Event(desc, startDate, endDate));
    }
}
