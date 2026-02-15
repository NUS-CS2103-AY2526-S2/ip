package huhhh.storage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

import huhhh.HuhhhException;
import huhhh.task.Deadline;
import huhhh.task.Event;
import huhhh.task.Task;
import huhhh.task.TaskList;
import huhhh.task.Todo;

/**
 * Handles loading and saving of tasks to a persistent storage file.
 */
public class Storage {
    private static final Path DEFAULT_PATH = Paths.get("data", "huhhh.txt");
    private final Path saveFile;

    public Storage() {
        this(DEFAULT_PATH);
    }

    public Storage(Path saveFile) {
        this.saveFile = saveFile;
    }

    /**
     * Reads the storage file and deserializes its contents into a list of Task objects.
     *
     * @return A list of loaded Task objects.
     * @throws HuhhhException If unable to read or parse the save file.
     */
    public List<Task> load() throws HuhhhException {
        ensureFileExists();
        List<Task> loaded = new ArrayList<>();
        try {
            for (String line : Files.readAllLines(saveFile)) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                loaded.add(parse(line));
            }
        } catch (IOException e) {
            throw new HuhhhException("Failed to read save file: " + e.getMessage());
        }
        return loaded;
    }

    /**
     * Serializes and saves the given TaskList to the storage file.
     *
     * @param tasks The TaskList to save.
     * @throws HuhhhException If unable to write to the save file.
     */
    public void save(TaskList tasks) throws HuhhhException {
        ensureFileExists();
        try {
            Files.write(saveFile, tasks.serialisedList());
        } catch (IOException e) {
            throw new HuhhhException("Failed to write save file");
        }
    }

    /**
     * Ensures the save file and its parent directories exist.
     *
     * @throws HuhhhException If the save file or directories cannot be created.
     */
    private void ensureFileExists() throws HuhhhException {
        try {
            Path parent = saveFile.getParent();
            if (parent != null && !Files.exists(parent)) {
                Files.createDirectories(parent);
            }
            if (!Files.exists(saveFile)) {
                Files.createFile(saveFile);
            }
        } catch (IOException e) {
            throw new HuhhhException("Unable to initialize save file");
        }
    }

    /**
     * Parses a single storage line into a task.
     *
     * @param line Raw storage line.
     * @return Parsed task.
     * @throws HuhhhException If the line is corrupted or invalid.
     */
    private Task parse(String line) throws HuhhhException {
        String[] parts = tokenizeAndTrim(line);
        validateMinimumParts(parts, line);

        String type = parts[0];
        boolean isDone = parseDone(parts[1], line);
        String description = parts[2];

        Task task = parseTaskByType(type, parts, line, description);
        String tagsField = extractTagsField(type, parts);
        applyTagsAndDone(task, tagsField, isDone);
        return task;
    }

    /**
     * Splits a storage line into trimmed tokens.
     *
     * @param line Raw storage line.
     * @return Array of trimmed tokens.
     */
    private String[] tokenizeAndTrim(String line) {
        String[] parts = line.split("\\|");
        for (int i = 0; i < parts.length; i++) {
            parts[i] = parts[i].trim();
            assert parts[i] != null : "Trimming a split token should never yield null";
        }
        return parts;
    }

    /**
     * Validates that a parsed storage line contains the minimum required fields.
     *
     * @param parts Tokenized storage line.
     * @param rawLine Raw storage line (for error reporting).
     * @throws HuhhhException If the storage line is missing required fields.
     */
    private void validateMinimumParts(String[] parts, String rawLine) throws HuhhhException {
        if (parts.length < 3) {
            throw new HuhhhException("Corrupted save entry: " + rawLine);
        }
    }

    /**
     * Parses a task from tokenized storage fields based on the task type.
     *
     * @param type Task type identifier.
     * @param parts Tokenized storage line.
     * @param rawLine Raw storage line (for error reporting).
     * @param desc Task description.
     * @return Parsed task.
     * @throws HuhhhException If the task type is unknown or required fields are missing.
     */
    private Task parseTaskByType(String type, String[] parts, String rawLine, String desc) throws HuhhhException {
        switch (type) {
        case "T":
            return new Todo(desc);
        case "D":
            return parseDeadline(parts, rawLine, desc);
        case "E":
            return parseEvent(parts, rawLine, desc);
        default:
            throw new HuhhhException("Unknown task type in save: " + type);
        }
    }

    /**
     * Parses a deadline task from tokenized storage fields.
     *
     * @param parts Tokenized storage line.
     * @param rawLine Raw storage line (for error reporting).
     * @param description Task description.
     * @return Parsed deadline task.
     * @throws HuhhhException If the deadline fields are missing or the date is invalid.
     */
    private Deadline parseDeadline(String[] parts, String rawLine, String description) throws HuhhhException {
        if (parts.length < 4) {
            throw new HuhhhException("Corrupted deadline entry: " + rawLine);
        }
        LocalDate dueDate;
        try {
            dueDate = LocalDate.parse(parts[3]);
        } catch (DateTimeParseException e) {
            throw new HuhhhException("Corrupted deadline date: " + rawLine);
        }
        return new Deadline(description, dueDate);
    }

    /**
     * Parses an event task from tokenized storage fields.
     *
     * @param parts Tokenized storage line.
     * @param rawLine Raw storage line (for error reporting).
     * @param description Task description.
     * @return Parsed event task.
     * @throws HuhhhException If the event fields are missing.
     */
    private Event parseEvent(String[] parts, String rawLine, String description) throws HuhhhException {
        if (parts.length < 5) {
            throw new HuhhhException("Corrupted event entry: " + rawLine);
        }
        return new Event(description, parts[3], parts[4]);
    }

    /**
     * Extracts the tags field from tokenized storage fields.
     *
     * @param type Task type identifier.
     * @param parts Tokenized storage line.
     * @return Raw tags field, or an empty string if absent.
     */
    private String extractTagsField(String type, String[] parts) {
        switch (type) {
        case "T":
            return parts.length >= 4 ? parts[3] : "";
        case "D":
            return parts.length >= 5 ? parts[4] : "";
        case "E":
            return parts.length >= 6 ? parts[5] : "";
        default:
            return "";
        }
    }

    /**
     * Applies parsed tags and completion status to the given task.
     *
     * @param task Task to update.
     * @param tagsField Raw tags field.
     * @param isDone Whether the task is marked done.
     */
    private void applyTagsAndDone(Task task, String tagsField, boolean isDone) {
        if (!tagsField.isBlank()) {
            task.loadTagsFromStorageField(tagsField);
        }
        if (isDone) {
            task.markAsDone();
        }
    }

    /**
     * Parses the completion flag from a storage line.
     *
     * @param value Raw completion flag value.
     * @param rawLine Full raw storage line (for error reporting).
     * @return True if the task is marked done.
     * @throws HuhhhException If the completion flag is not 0 or 1.
     */
    private boolean parseDone(String value, String rawLine) throws HuhhhException {
        if ("1".equals(value)) {
            return true;
        }
        if ("0".equals(value)) {
            return false;
        }
        throw new HuhhhException("Invalid completion flag in entry: " + rawLine);
    }
}
