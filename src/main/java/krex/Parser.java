package krex;

/**
 * Parses user input strings into executable Command objects.
 */

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Parser {

    /**
     * Parses the user input and returns the corresponding Command.
     *
     * @param input Raw user input entered by the user.
     * @return A Command representing the user's instruction.
     * @throws KrexException If the input command is invalid.
     */
    public static Command parse(String input) throws KrexException {
        assert input != null : "input must not be null";
        String trimmed = input.trim();

        if (trimmed.equals("bye")) {
            return Command.bye();
        }
        if (trimmed.equals("list")) {
            return Command.list();
        }

        if (trimmed.startsWith("mark ")) {
            int idx = parseIndex(trimmed);
            return Command.index(CommandType.MARK, idx);
        }

        if (trimmed.startsWith("unmark ")) {
            int idx = parseIndex(trimmed);
            return Command.index(CommandType.UNMARK, idx);
        }

        if (trimmed.startsWith("delete ")) {
            int idx = parseIndex(trimmed);
            return Command.index(CommandType.DELETE, idx);
        }

        if (trimmed.startsWith("todo")) {
            String desc = parseTodoDesc(trimmed);
            return Command.add(CommandType.TODO, new Todo(desc));
        }

        if (trimmed.startsWith("deadline")) {
            String[] parts = parseDeadline(trimmed); // [desc, byStr, placeOrNull]
            LocalDate by = parseDate(parts[1]);
            Deadline d = new Deadline(parts[0], by);
            if (parts[2] != null) {
                d.setPlace(parts[2]);
            }
            return Command.add(CommandType.DEADLINE, d);
        }

        if (trimmed.startsWith("event")) {
            String[] parts = parseEvent(trimmed); // [desc, from, to, placeOrNull]
            Event e = new Event(parts[0], parts[1], parts[2]);
            if (parts[3] != null) {
                e.setPlace(parts[3]);
            }
            return Command.add(CommandType.EVENT, e);
        }

        if (trimmed.startsWith("find ")) {
            String keyword = trimmed.substring(5).trim();
            if (keyword.isEmpty()) {
                throw new KrexException("OOPS!!! Please provide a keyword to find.");
            }
            return Command.find(keyword);
        }

        throw new KrexException("OOPS!!! I'm sorry, but I don't know what that means :-(");
    }

    private static int parseIndex(String input) throws KrexException {
        String[] parts = input.trim().split("\\s+");
        if (parts.length < 2) {
            throw new KrexException("OOPS!!! Please provide an index.");
        }
        try {
            return Integer.parseInt(parts[1]);
        } catch (NumberFormatException e) {
            throw new KrexException("OOPS!!! Index must be a number.");
        }
    }

    private static String parseTodoDesc(String input) throws KrexException {
        String desc = input.substring("todo".length()).trim();
        if (desc.isEmpty()) {
            throw new KrexException("OOPS!!! The description of a todo cannot be empty.");
        }
        return desc;
    }

    // Returns [desc, byStr, placeOrNull]
    private static String[] parseDeadline(String input) throws KrexException {
        String body = input.substring("deadline".length()).trim();
        String[] split = body.split(" /by ", 2);
        if (split.length < 2 || split[0].trim().isEmpty() || split[1].trim().isEmpty()) {
            throw new KrexException("OOPS!!! Usage: deadline <desc> /by <yyyy-mm-dd> [/at <place>]");
        }

        String desc = split[0].trim();
        String byAndMaybePlace = split[1].trim();

        String byStr = byAndMaybePlace;
        String place = null;

        if (byAndMaybePlace.contains(" /at ")) {
            String[] parts = byAndMaybePlace.split(" /at ", 2);
            byStr = parts[0].trim();
            place = parts[1].trim();
            if (place.isEmpty()) {
                throw new KrexException("OOPS!!! Place after /at cannot be empty.");
            }
        }

        if (byStr.isEmpty()) {
            throw new KrexException("OOPS!!! Usage: deadline <desc> /by <yyyy-mm-dd> [/at <place>]");
        }

        return new String[] { desc, byStr, place };
    }

    // Returns [desc, from, to, placeOrNull]
    private static String[] parseEvent(String input) throws KrexException {
        String body = input.substring("event".length()).trim();
        String[] first = body.split(" /from ", 2);
        if (first.length < 2 || first[0].trim().isEmpty()) {
            throw new KrexException("OOPS!!! Usage: event <desc> /from <start> /to <end> [/at <place>]");
        }

        String desc = first[0].trim();

        String[] second = first[1].split(" /to ", 2);
        if (second.length < 2 || second[0].trim().isEmpty() || second[1].trim().isEmpty()) {
            throw new KrexException("OOPS!!! Usage: event <desc> /from <start> /to <end> [/at <place>]");
        }

        String from = second[0].trim();
        String toAndMaybePlace = second[1].trim();

        String to = toAndMaybePlace;
        String place = null;

        if (toAndMaybePlace.contains(" /at ")) {
            String[] parts = toAndMaybePlace.split(" /at ", 2);
            to = parts[0].trim();
            place = parts[1].trim();
            if (place.isEmpty()) {
                throw new KrexException("OOPS!!! Place after /at cannot be empty.");
            }
        }

        if (to.isEmpty()) {
            throw new KrexException("OOPS!!! Usage: event <desc> /from <start> /to <end> [/at <place>]");
        }

        return new String[] { desc, from, to, place };
    }

    /**
     * Parses a date string in ISO-8601 format (yyyy-MM-dd) into a {@link LocalDate}.
     *
     * @param s The date string to parse.
     * @return The parsed {@link LocalDate}.
     * @throws KrexException If the string is not a valid date in yyyy-MM-dd format.
     */
    public static LocalDate parseDate(String s) throws KrexException {
        try {
            return LocalDate.parse(s.trim()); // expects yyyy-mm-dd
        } catch (DateTimeParseException e) {
            throw new KrexException("OOPS!!! Date must be yyyy-mm-dd (e.g., 2026-01-27).");
        }
    }
}