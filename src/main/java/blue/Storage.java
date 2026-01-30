package blue;

import blue.task.Task;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class Storage {
    private Path filePath;

    public Storage(String filePath) {
        this.filePath = Paths.get(filePath);
    }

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

    public void save(ArrayList<Task> tasks) throws BlueException {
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
