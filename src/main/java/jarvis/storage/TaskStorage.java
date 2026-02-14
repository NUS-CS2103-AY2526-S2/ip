package jarvis.storage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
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

    public ArrayList<Task> loadTasks() {
        return loadTasksFromFile(filePath);
    }

    public void saveTasks(ArrayList<Task> tasks) throws IOException {
        writeTasksToFile(filePath, tasks);
    }
    
    /**
     * Loads tasks from the specified file.
     * If the file does not exist, it creates a new file and returns an empty task list.
     *
     * @param filePath The path to the file from which to load tasks.
     * @return An ArrayList of Task objects loaded from the file.
     */
    public static ArrayList<Task> loadTasksFromFile(String filePath) {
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
            System.out.println("Error creating new file: " + e.getMessage());
        }

        try (Stream<String> lines = Files.lines(path)) {
            return lines
                    .filter(line -> !line.trim().isEmpty())
                    .map(TaskStorage::parseTaskFromLine)
                    .collect(Collectors.toCollection(ArrayList::new));
        } catch (IOException e) {
            System.out.println("Error: File not found.");
            return new ArrayList<>();
        }
    }

    private static Task parseTaskFromLine(String line) {
        String[] parts = line.split("\\|");
        String taskType = parts[0].trim();
        String isDone = parts[1].trim();
        String taskDescription = parts[2].trim();
        Task task = new ToDo(taskDescription, false);
        switch (taskType) {
            case "T":
                task = new ToDo(taskDescription, isDone.equals("1"));
                break;
            case "D":
                String by = parts[3].trim();
                task = new Deadline(taskDescription, by, isDone.equals("1"));
                break;
            case "E":
                String from = parts[3].trim();
                String to = parts[4].trim();
                task = new Event(taskDescription, from, to, isDone.equals("1"));
                break;
            default:
                break;
        }
        return task;
    }
    
    /**
     * Writes the given list of tasks to the specified file.
     *
     * @param filePath The path to the file where tasks should be written.
     * @param tasks The list of Task objects to write to the file.
     * @throws IOException If an I/O error occurs.
     */
    public static void writeTasksToFile(String filePath, ArrayList<Task> tasks) throws IOException {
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
        assert Files.exists(path) : "File should exist after writing tasks.";
    }
}

