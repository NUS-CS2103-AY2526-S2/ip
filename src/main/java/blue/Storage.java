package blue;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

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
        ArrayList<Task> tasks = new ArrayList<>();

        if (!Files.exists(filePath)) {
            return tasks;
        }

        try (Scanner scanner = new Scanner(filePath.toFile())) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                Task task = Parser.csvToTask(line);
                if (task != null) {
                    tasks.add(task);
                }
            }
        } catch (IOException e) {
            throw new BlueException("[ERROR] Could not read data file.");
        }

        return tasks;
    }

    /**
     * Saves the given tasks to the storage file.
     *
     * @param tasks The ArrayList of tasks to save.
     * @throws BlueException If an error occurs while writing to the file.
     */
    public void save(ArrayList<Task> tasks) throws BlueException {
        assert tasks != null : "tasks should not be null";
        try (FileWriter writer = new FileWriter(filePath.toFile())) {
            for (Task task : tasks) {
                String csvLine = Parser.taskToCsv(task);
                writer.write(csvLine + System.lineSeparator());
            }
        } catch (IOException e) {
            throw new BlueException("[ERROR] Could not save data file.");
        }
    }


}
