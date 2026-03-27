package blue;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.stream.Collectors;

import blue.task.Task;

/**
 * Handles loading and saving of tasks to and from a file.
 * This class manages persistent storage of tasks in CSV format.
 */
public class Storage {
    private Path filePath;

    /**
     * Creates a new Storage object with the specified file path.
     *
     * @param filePath The path to the file where tasks will be stored.
     */
    public Storage(String filePath) {
        assert filePath != null && !filePath.isEmpty() : "filePath should not be null or empty";
        this.filePath = Paths.get(filePath);
    }

    /**
     * Loads tasks from the storage file.
     *
     * @return An ArrayList of tasks loaded from the file.
     * @throws BlueException If an error occurs while reading the file.
     */
    public ArrayList<Task> load() throws BlueException {
        if (!Files.exists(filePath)) {
            return new ArrayList<>();
        }

        try {
            return Files.lines(filePath)
                    .map(Parser::csvToTask)
                    .filter(task -> task != null)
                    .collect(Collectors.toCollection(ArrayList::new));
        } catch (IOException e) {
            throw new BlueException("Couldn't load your saves. Starting fresh.");
        }
    }

    /**
     * Saves the given tasks to the storage file.
     *
     * @param tasks The ArrayList of tasks to save.
     * @throws BlueException If an error occurs while writing to the file.
     */
    public void save(ArrayList<Task> tasks) throws BlueException {
        assert tasks != null : "tasks should not be null";
        try {
            Files.createDirectories(filePath.getParent());
            String content = tasks.stream()
                    .map(Parser::taskToCsv)
                    .map(line -> line + System.lineSeparator())
                    .collect(Collectors.joining());
            try (FileWriter writer = new FileWriter(filePath.toFile())) {
                writer.write(content);
            }
        } catch (IOException e) {
            throw new BlueException("Couldn't save your tasks. Check your storage.");
        }
    }


}
