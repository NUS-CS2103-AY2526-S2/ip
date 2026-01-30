package shadebot.parsers;

import shadebot.commands.Command;
import shadebot.exceptions.UnknownCommandException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents a parser that converts user input strings into {@link Command} objects.
 */
public interface Parser {
    /**
     * Parses the given input string and returns the corresponding command.
     *
     * @param inp the user input string
     * @return a {@link Command} object representing the user's command
     */
    public Command parse(String inp);

    /** Array of date-time formatters that include both date and time. */
    DateTimeFormatter[] DATETIME_FORMAT = new DateTimeFormatter[] {
            DateTimeFormatter.ofPattern("d-M-uuuu HHmm"),
            DateTimeFormatter.ofPattern("yyyy-MM-dd HHmm"),
            DateTimeFormatter.ofPattern("d/M/uuuu HHmm")
    };

    /** Array of date-only formatters (time defaults to 00:00). */
    DateTimeFormatter[] DATE_ONLY_FORMAT = new DateTimeFormatter[] {
            DateTimeFormatter.ofPattern("d-M-uuuu"),
            DateTimeFormatter.ofPattern("yyyy-MM-dd"),
            DateTimeFormatter.ofPattern("d/M/uuuu")
    };

    /**
     * Parses a string into a {@link LocalDateTime} using predefined date or date-time formats.
     * <p>
     * Attempts formats in {@link #DATETIME_FORMAT} first, then {@link #DATE_ONLY_FORMAT}.
     *
     * @param inp the input string representing a date or date-time
     * @return the corresponding {@link LocalDateTime} object
     * @throws UnknownCommandException if the input cannot be parsed with any known format
     */
    public static LocalDateTime parseDateTime(String inp) {
        inp = inp.strip();

        for (DateTimeFormatter fmt : DATETIME_FORMAT) {
            try {
                return LocalDateTime.parse(inp, fmt);
            } catch (Exception ignored) {}
        }


        for (DateTimeFormatter fmt : DATE_ONLY_FORMAT) {
            try {
                return LocalDateTime.parse(inp, fmt);
            } catch (Exception ignored) {}
        }
        throw new UnknownCommandException("Invalid datetime format. Try 31-01-2026 1400 or 31-01-2026");
    }
}
