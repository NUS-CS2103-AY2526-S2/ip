package jarvis.storage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import jarvis.task.Deadline;
import jarvis.task.Event;
import jarvis.task.Task;
import jarvis.task.ToDo;

public class TaskStorage {
    public static final String FILE_PATH = "data/tasks.txt";
    private final String filePath;

    public TaskStorage(String filePath) {
        this.filePath = filePath;
    }

    public List<Task> loadTasks() {
        return loadTasksFromFile(filePath);
    }

    public void saveTasks(List<Task> tasks) throws IOException {
        writeTasksToFile(filePath, tasks);
    }
    
    /**
     * Loads tasks from the specified file.
     * If the file does not exist, it creates a new file and returns an empty task list.
     *
     * @param filePath The path to the file from which to load tasks.
     * @return A list of Task objects loaded from the file.
     */
    public static List<Task> loadTasksFromFile(String filePath) {
        Path path = Paths.get(filePath);
        try {
            Path parentDir = path.getParent();
            if (parentDir != null) {
                Files.createDirectories(parentDir);
            }
            if (!Files.exists(path)) {
                Files.createFile(path);
            }
        } catch (IOException e) {
            System.err.println("Error creating task file: " + e.getMessage());
            return new ArrayList<>();
        }

        try (Stream<String> lines = Files.lines(path)) {
            return lines
                    .filter(line -> !line.trim().isEmpty())
                    .map(TaskStorage::parseTaskFromLine)
                    .flatMap(Optional::stream)
                    .collect(Collectors.toCollection(ArrayList::new));
        } catch (IOException e) {
            System.err.println("Error reading task file: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    private static Optional<Task> parseTaskFromLine(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 3) {
            return Optional.empty();
        }

        String taskType = parts[0].trim();
        String isDoneToken = parts[1].trim();
        String taskDescription = parts[2].trim();
        boolean isDone = Task.DONE_FLAG.equals(isDoneToken);

        return switch (taskType) {
            case "T" -> Optional.of(new ToDo(taskDescription, isDone));
            case "D" -> parts.length >= 4
                    ? Optional.of(new Deadline(taskDescription, parts[3].trim(), isDone))
                    : Optional.empty();
            case "E" -> parts.length >= 5
                    ? Optional.of(new Event(taskDescription, parts[3].trim(), parts[4].trim(), isDone))
                    : Optional.empty();
            default -> Optional.empty();
        };
    }
    
    /**
     * Writes the given list of tasks to the specified file.
     *
     * @param filePath The path to the file where tasks should be written.
     * @param tasks The list of Task objects to write to the file.
     * @throws IOException If an I/O error occurs.
     */
    public static void writeTasksToFile(String filePath, List<Task> tasks) throws IOException {
        Path path = Paths.get(filePath);
        Path parentDir = path.getParent();
        if (parentDir != null) {
            Files.createDirectories(parentDir);
        }
        if (!Files.exists(path)) {
            Files.createFile(path);
        }
        String content = tasks.stream()
                .map(Task::toDataString)
                .collect(Collectors.joining(System.lineSeparator()));
        Files.write(path, content.getBytes(StandardCharsets.UTF_8),
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }
}

