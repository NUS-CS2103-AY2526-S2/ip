package blue;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import blue.command.ByeCommand;
import blue.command.Command;
import blue.command.DeadlineCommand;
import blue.command.DeleteCommand;
import blue.command.EventCommand;
import blue.command.FindCommand;
import blue.command.HelpCommand;
import blue.command.ListCommand;
import blue.command.MarkCommand;
import blue.command.TodoCommand;
import blue.command.UnmarkCommand;
import blue.task.Deadline;
import blue.task.Event;
import blue.task.Task;
import blue.task.Todo;

/**
 * Handles parsing of user input and conversion between task objects and CSV format.
 * This class provides methods to parse commands, task arguments, and convert tasks to/from CSV.
 */
public class Parser {
    private static final DateTimeFormatter CSV_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HHmm");

    /**
     * Parses user input and returns the corresponding Command object.
     *
     * @param input The full user input string.
     * @return The Command object corresponding to the user input.
     * @throws BlueException If the input is invalid or cannot be parsed.
     */
    public static Command parse(String input) throws BlueException {
        assert input != null : "input should not be null";
        String[] cmdb = parseCommand(input);
        String action = cmdb[0];
        String rest = cmdb.length > 1 ? cmdb[1] : "";

        switch (action) {
        case "bye":
            return new ByeCommand();
        case "help":
            return new HelpCommand();
        case "list":
            return new ListCommand();
        case "mark":
            if (rest.isEmpty()) {
                throw new BlueException("[INVALID] Task number cannot be empty.");
            }
            return new MarkCommand(parseIndices(rest));
        case "unmark":
            if (rest.isEmpty()) {
                throw new BlueException("[INVALID] Task number cannot be empty.");
            }
            return new UnmarkCommand(parseIndices(rest));
        case "delete":
            if (rest.isEmpty()) {
                throw new BlueException("[INVALID] Task number cannot be empty.");
            }
            return new DeleteCommand(parseIndices(rest));
        case "todo":
            if (rest.isEmpty()) {
                throw new BlueException("[INVALID] The description of a todo cannot be empty.");
            }
            return new TodoCommand(rest);
        case "deadline":
            String[] descBy = parseDeadline(rest);
            return new DeadlineCommand(descBy[0], descBy[1]);
        case "event":
            String[] descFromTo = parseEvent(rest);
            return new EventCommand(descFromTo[0], descFromTo[1], descFromTo[2]);
        case "find":
            if (rest.isEmpty()) {
                throw new BlueException("[INVALID] The search keyword cannot be empty.");
            }
            return new FindCommand(rest);
        default:
            throw new BlueException("huh? that's not a command I know.");
        }
    }

    /**
     * Splits the input string into command and arguments.
     *
     * @param input The full user input string.
     * @return An array containing the command word and remaining arguments.
     */
    public static String[] parseCommand(String input) {
        return input.split(" ", 2);
    }

    /**
     * Parses indexes from a space-separated string of numbers.
     *
     * @param indexes The space-separated indexes string (1-based).
     * @return An array of 0-based indexes.
     * @throws BlueException If any index is not a valid number.
     */
    public static int[] parseIndices(String indexes) throws BlueException {
        assert indexes != null && !indexes.isEmpty() : "indexes should not be null or empty";
        String[] parts = indexes.trim().split("\\s+");
        int[] result = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            try {
                result[i] = Integer.parseInt(parts[i]) - 1;
            } catch (NumberFormatException e) {
                throw new BlueException("[INVALID] '" + parts[i] + "' is not a valid task number.");
            }
        }
        return result;
    }

    /**
     * Parses the arguments for a deadline command.
     *
     * @param args The arguments string containing description and deadline.
     * @return An array containing the description and deadline string.
     * @throws BlueException If the arguments are invalid or missing required parts.
     */
    public static String[] parseDeadline(String args) throws BlueException {
        assert args != null : "args should not be null";
        String[] descBy = args.split(" /by ", 2);
        if (descBy.length < 2 || descBy[0].isEmpty()) {
            throw new BlueException("[INVALID] The description of a deadline cannot be empty.");
        }
        if (descBy[1].isEmpty()) {
            throw new BlueException("[INVALID] The deadline time cannot be empty.");
        }
        assert descBy.length == 2 : "parseDeadline should return array of length 2";
        return descBy;
    }

    /**
     * Parses the arguments for an event command.
     *
     * @param args The arguments string containing description, start time, and end time.
     * @return An array containing the description, start time, and end time.
     * @throws BlueException If the arguments are invalid or missing required parts.
     */
    public static String[] parseEvent(String args) throws BlueException {
        assert args != null : "args should not be null";
        String[] descFromTo = args.split(" /from | /to ", 3);
        if (descFromTo.length < 3 || descFromTo[0].isEmpty()) {
            throw new BlueException("[INVALID] The description of an event cannot be empty.");
        }
        if (descFromTo[1].isEmpty()) {
            throw new BlueException("[INVALID] The event start time cannot be empty.");
        }
        if (descFromTo[2].isEmpty()) {
            throw new BlueException("[INVALID] The event end time cannot be empty.");
        }
        assert descFromTo.length == 3 : "parseEvent should return array of length 3";
        return descFromTo;
    }

    /**
     * Converts a Task object to CSV format for file storage.
     *
     * @param task The task to convert.
     * @return A CSV string representation of the task.
     */
    public static String taskToCsv(Task task) {
        assert task != null : "task should not be null";
        StringBuilder sb = new StringBuilder();
        if (task instanceof Todo) {
            sb.append("T,");
        } else if (task instanceof Deadline) {
            sb.append("D,");
        } else if (task instanceof Event) {
            sb.append("E,");
        } else {
            sb.append("?,");
        }
        sb.append(task.isDone() ? "1" : "0").append(",").append(task.getDescription());
        if (task instanceof Deadline deadline) {
            String by = deadline.getBy().format(CSV_FORMATTER);
            sb.append(",").append(by);
        } else if (task instanceof Event event) {
            String from = event.getFrom().format(CSV_FORMATTER);
            String to = event.getTo().format(CSV_FORMATTER);
            sb.append(",").append(from).append(",").append(to);
        }
        return sb.toString();
    }

    /**
     * Converts a CSV string to a Task object.
     *
     * @param line The CSV string to parse.
     * @return The Task object created from the CSV string, or null if parsing fails.
     */
    public static Task csvToTask(String line) {
        assert line != null : "line should not be null";
        String[] parts = line.split(",", -1);
        if (parts.length < 3) {
            return null;
        }

        String type = parts[0];
        boolean isDone = parts[1].equals("1");
        String description = parts[2];

        Task task = null;
        switch (type) {
        case "T":
            task = new Todo(description);
            break;
        case "D":
            if (parts.length >= 4) {
                LocalDateTime by = LocalDateTime.parse(parts[3], CSV_FORMATTER);
                task = new Deadline(description, by);
            }
            break;
        case "E":
            if (parts.length >= 5) {
                LocalDateTime from = LocalDateTime.parse(parts[3], CSV_FORMATTER);
                LocalDateTime to = LocalDateTime.parse(parts[4], CSV_FORMATTER);
                task = new Event(description, from, to);
            }
            break;
        default:
            return null;
        }

        if (task != null && isDone) {
            task.mark();
        }

        return task;
    }
}
