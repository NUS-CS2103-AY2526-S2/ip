package shadebot.parsers;

import shadebot.commands.Command;
import shadebot.exceptions.UnknownCommandException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public interface Parser {
    public Command parse(String inp);

    DateTimeFormatter[] DATETIME_FORMAT = new DateTimeFormatter[] {
            DateTimeFormatter.ofPattern("d-M-uuuu HHmm"),
            DateTimeFormatter.ofPattern("yyyy-MM-dd HHmm"),
            DateTimeFormatter.ofPattern("d/M/uuuu HHmm")
    };

    DateTimeFormatter[] DATE_ONLY_FORMAT = new DateTimeFormatter[] {
            DateTimeFormatter.ofPattern("d-M-uuuu"),
            DateTimeFormatter.ofPattern("yyyy-MM-dd"),
            DateTimeFormatter.ofPattern("d/M/uuuu")
    };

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
