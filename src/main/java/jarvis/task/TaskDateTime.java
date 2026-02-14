package jarvis.task;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

final class TaskDateTime {
    private static final DateTimeFormatter DISPLAY_DATE =
            DateTimeFormatter.ofPattern("MMM d uuuu", Locale.ENGLISH);
    private static final DateTimeFormatter DISPLAY_DATE_TIME =
            DateTimeFormatter.ofPattern("MMM d uuuu, h:mm a", Locale.ENGLISH);
    private static final DateTimeFormatter STORAGE_DATE = DateTimeFormatter.ISO_LOCAL_DATE;
    private static final DateTimeFormatter STORAGE_DATE_TIME = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    private static final List<DateTimeFormatter> DATE_TIME_FORMATTERS = buildDateTimeFormatters();
    private static final List<DateTimeFormatter> DATE_FORMATTERS = buildDateFormatters();

    private final String raw;
    private final LocalDateTime dateTime;
    private final boolean hasTime;
    private final boolean parsed;

    private TaskDateTime(String raw, LocalDateTime dateTime, boolean hasTime, boolean parsed) {
        this.raw = raw;
        this.dateTime = dateTime;
        this.hasTime = hasTime;
        this.parsed = parsed;
    }

    static TaskDateTime parse(String input) {
        String trimmed = input == null ? "" : input.trim();
        if (trimmed.isEmpty()) {
            return new TaskDateTime("", null, false, false);
        }

        for (DateTimeFormatter formatter : DATE_TIME_FORMATTERS) {
            try {
                LocalDateTime parsedDateTime = LocalDateTime.parse(trimmed, formatter);
                return new TaskDateTime(trimmed, parsedDateTime, true, true);
            } catch (DateTimeParseException ignored) {
                // Try the next formatter.
            }
        }

        for (DateTimeFormatter formatter : DATE_FORMATTERS) {
            try {
                LocalDate parsedDate = LocalDate.parse(trimmed, formatter);
                return new TaskDateTime(trimmed, parsedDate.atStartOfDay(), false, true);
            } catch (DateTimeParseException ignored) {
                // Try the next formatter.
            }
        }

        return new TaskDateTime(trimmed, null, false, false);
    }

    String toDisplayString() {
        if (!parsed || dateTime == null) {
            return raw;
        }
        if (hasTime) {
            return dateTime.format(DISPLAY_DATE_TIME);
        }
        return dateTime.toLocalDate().format(DISPLAY_DATE);
    }

    String toStorageString() {
        if (!parsed || dateTime == null) {
            return raw;
        }
        if (hasTime) {
            return dateTime.format(STORAGE_DATE_TIME);
        }
        return dateTime.toLocalDate().format(STORAGE_DATE);
    }

    private static List<DateTimeFormatter> buildDateTimeFormatters() {
        List<DateTimeFormatter> formatters = new ArrayList<>();
        formatters.add(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        formatters.add(createFormatter("uuuu-MM-dd HH:mm"));
        formatters.add(createFormatter("uuuu-MM-dd H:mm"));
        formatters.add(createFormatter("uuuu-MM-dd HHmm"));

        String[] datePatterns = {
            "d/M/uuuu",
            "d-M-uuuu",
            "d MMM uuuu",
            "MMM d uuuu"
        };
        String[] timePatterns = {
            "H:mm",
            "HH:mm",
            "HHmm",
            "h:mma",
            "h a",
            "ha"
        };

        for (String datePattern : datePatterns) {
            for (String timePattern : timePatterns) {
                formatters.add(createFormatter(datePattern + " " + timePattern));
            }
        }

        return formatters;
    }

    private static List<DateTimeFormatter> buildDateFormatters() {
        List<DateTimeFormatter> formatters = new ArrayList<>();
        formatters.add(DateTimeFormatter.ISO_LOCAL_DATE);
        formatters.add(createFormatter("d/M/uuuu"));
        formatters.add(createFormatter("d-M-uuuu"));
        formatters.add(createFormatter("d MMM uuuu"));
        formatters.add(createFormatter("MMM d uuuu"));
        return formatters;
    }

    private static DateTimeFormatter createFormatter(String pattern) {
        return new DateTimeFormatterBuilder()
                .parseCaseInsensitive()
                .appendPattern(pattern)
                .toFormatter(Locale.ENGLISH);
    }
}
