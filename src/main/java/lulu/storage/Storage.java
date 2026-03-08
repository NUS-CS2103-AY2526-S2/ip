package lulu.storage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.List;

import lulu.LuluException;
import lulu.task.Deadline;
import lulu.task.Event;
import lulu.task.Task;
import lulu.task.Todo;

/**
 * Handles loading tasks from disk and saving tasks to disk.
 * Tasks are stored as lines of text in a simple pipe-delimited format.
 */
public class Storage {
    private static final DateTimeFormatter DATE_TIME_FMT =
            DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm")
                    .withResolverStyle(ResolverStyle.STRICT);

    private final Path filePath;

    /**
     * Handles loading tasks from disk and saving tasks to disk.
     * Tasks are stored as lines of text in a simple pipe-delimited format.
     */
    public Storage(String relativePath) {
        assert relativePath != null : "Storage path must not be null";
        assert !relativePath.trim().isEmpty() : "Storage path must not be blank";
        this.filePath = Paths.get(relativePath);
    }

    /**
     * Loads tasks from the save file.
     * If the file does not exist, returns an empty list.
     *
     * @return An {@link ArrayList} of tasks loaded from disk.
     * @throws LuluException If the file exists but cannot be read or contains invalid data.
     */
    public ArrayList<Task> load() throws LuluException {
        ArrayList<Task> tasks = new ArrayList<>();

        if (Files.notExists(filePath)) {
            return tasks;
        }

        try {
            List<String> lines = Files.readAllLines(filePath);
            for (String line : lines) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                tasks.add(parseLine(line));
            }
            return tasks;
        } catch (IOException e) {
            throw new LuluException("I couldn't read the save file: " + filePath);
        }
    }

    /**
     * Saves the given list of tasks to the save file.
     * Creates parent directories if necessary.
     *
     * @param tasks The task list to be saved.
     * @throws LuluException If the file cannot be written.
     */
    public void save(ArrayList<Task> tasks) throws LuluException {
        assert tasks != null : "Tasks list to save must not be null";
        for (Task t : tasks) {
            assert t != null : "Task list must not contain null tasks";
        }
        try {
            Path parent = filePath.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }

            ArrayList<String> lines = new ArrayList<>();
            for (Task t : tasks) {
                lines.add(toLine(t));
            }
            Files.write(filePath, lines);
        } catch (IOException e) {
            throw new LuluException("I couldn't save to file: " + filePath);
        }
    }

    private Task parseLine(String line) throws LuluException {
        assert line != null : "Line should not be null";
        String[] parts = line.split("\\s*\\|\\s*");

        if (parts.length < 3) {
            throw new LuluException("Save file is corrupted: " + line);
        }

        String type = parts[0];
        boolean isDone = parts[1].equals("1");

        Task task;
        switch (type) {
        case "T":
            task = new Todo(parts[2]);
            break;

        case "D":
            if (parts.length < 4) {
                throw new LuluException("Bad deadline line: " + line);
            }
            try {
                LocalDateTime by = parseDateTime(parts[3]);
                task = new Deadline(parts[2], by);
            } catch (DateTimeParseException e) {
                throw new LuluException("Bad date in save file: " + parts[3]);
            }
            break;

        case "E":
            if (parts.length < 5) {
                throw new LuluException("Bad event line: " + line);
            }
            LocalDateTime from = parseDateTime(parts[3]);
            LocalDateTime to = parseDateTime(parts[4]);
            task = new Event(parts[2], from, to);

            break;

        default:
            throw new LuluException("Unknown task type in file: " + type);
        }

        if (isDone) {
            task.markAsDone();
        }
        return task;
    }

    private static LocalDateTime parseDateTime(String text) throws LuluException {
        try {
            return LocalDateTime.parse(text, DATE_TIME_FMT);
        } catch (DateTimeParseException e) {
            throw new LuluException("Bad date/time in save file: " + text);
        }
    }

    private String toLine(Task t) throws LuluException {
        assert t != null : "Task to serialize must not be null";
        assert t.getDescription() != null : "Task description must not be null when saving";

        String done = t.isDone() ? "1" : "0";

        if (t instanceof Todo) {
            return "T | " + done + " | " + t.getDescription();
        } else if (t instanceof Deadline d) {
            return "D | " + done + " | " + d.getDescription()
                    + " | " + d.getBy().format(DATE_TIME_FMT);
        } else if (t instanceof Event e) {
            return "E | " + done + " | " + e.getDescription()
                    + " | " + e.getFrom().format(DATE_TIME_FMT)
                    + " | " + e.getTo().format(DATE_TIME_FMT);

        } else {
            throw new LuluException("Unknown task class: " + t.getClass());
        }
    }
}
