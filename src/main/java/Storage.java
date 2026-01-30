import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Storage {
    private final Path filePath;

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
                Task task = parseCsvToTask(line);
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
                String csvLine = parseTaskToCsv(task);
                writer.write(csvLine + System.lineSeparator());
            }
        } catch (IOException e) {
            throw new BlueException("[ERROR] Could not save data file.");
        }
    }

    private String parseTaskToCsv(Task task) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HHmm");
        StringBuilder sb = new StringBuilder();
        if (task instanceof Todo) {
            sb.append("T,");
        } else if (task instanceof Deadline) {
            sb.append("D,");
        } else if (task instanceof Event) {
            sb.append("E,");
        } else {
            sb.append("?,");
        }
        sb.append(task.isDone ? "1" : "0").append(",").append(task.getDescription());
        if (task instanceof Deadline deadline) {
            String by = deadline.getBy().format(formatter);
            sb.append(",").append(by);
        } else if (task instanceof Event event) {
            String from = event.getFrom().format(formatter);
            String to = event.getTo().format(formatter);
            sb.append(",").append(from).append(",").append(to);
        }
        return sb.toString();
    }

    private Task parseCsvToTask(String line) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HHmm");
        String[] parts = line.split(",", -1);
        if (parts.length < 3) {
            return null;
        }

        String type = parts[0];
        boolean isDone = parts[1].equals("1");
        String description = parts[2];

        Task task = null;
        switch (type) {
        case "T":
            task = new Todo(description);
            break;
        case "D":
            if (parts.length >= 4) {
                LocalDateTime by = LocalDateTime.parse(parts[3], formatter);
                task = new Deadline(description, by);
            }
            break;
        case "E":
            if (parts.length >= 5) {
                LocalDateTime from = LocalDateTime.parse(parts[3], formatter);
                LocalDateTime to = LocalDateTime.parse(parts[4], formatter);
                task = new Event(description, from, to);
            }
            break;
        default:
            return null;
        }

        if (task != null && isDone) {
            task.mark();
        }

        return task;
    }
}
