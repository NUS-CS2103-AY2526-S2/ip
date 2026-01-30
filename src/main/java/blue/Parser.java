package blue;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import blue.command.ByeCommand;
import blue.command.Command;
import blue.command.DeadlineCommand;
import blue.command.DeleteCommand;
import blue.command.EventCommand;
import blue.command.FindCommand;
import blue.command.ListCommand;
import blue.command.MarkCommand;
import blue.command.TodoCommand;
import blue.command.UnmarkCommand;
import blue.task.Deadline;
import blue.task.Event;
import blue.task.Task;
import blue.task.Todo;

/**
 * Parser class
 */
public class Parser {
    private static final DateTimeFormatter CSV_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HHmm");

    public static Command parse(String input) throws BlueException {
        String[] cmdb = parseCommand(input);
        String action = cmdb[0];
        String rest = cmdb.length > 1 ? cmdb[1] : "";

        switch (action) {
        case "bye":
            return new ByeCommand();
        case "list":
            return new ListCommand();
        case "mark":
            if (rest.isEmpty()) {
                throw new BlueException("[INVALID] Task number cannot be empty.");
            }
            return new MarkCommand(Integer.parseInt(rest) - 1);
        case "unmark":
            if (rest.isEmpty()) {
                throw new BlueException("[INVALID] Task number cannot be empty.");
            }
            return new UnmarkCommand(Integer.parseInt(rest) - 1);
        case "delete":
            if (rest.isEmpty()) {
                throw new BlueException("[INVALID] Task number cannot be empty.");
            }
            return new DeleteCommand(Integer.parseInt(rest) - 1);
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
            throw new BlueException("[INVALID] Invalid command.");
        }
    }

    public static String[] parseCommand(String input) {
        return input.split(" ", 2);
    }

    public static String[] parseDeadline(String args) throws BlueException {
        String[] descBy = args.split(" /by ", 2);
        if (descBy.length < 2 || descBy[0].isEmpty()) {
            throw new BlueException("[INVALID] The description of a deadline cannot be empty.");
        }
        if (descBy[1].isEmpty()) {
            throw new BlueException("[INVALID] The deadline time cannot be empty.");
        }
        return descBy;
    }

    public static String[] parseEvent(String args) throws BlueException {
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
        return descFromTo;
    }

    public static String taskToCsv(Task task) {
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

    public static Task csvToTask(String line) {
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
