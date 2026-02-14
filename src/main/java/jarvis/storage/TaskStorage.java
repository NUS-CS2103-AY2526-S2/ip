package jarvis.storage;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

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
        ArrayList<Task> loadedTasks = new ArrayList<>();
        File dataDir = new File("data");
        dataDir.mkdirs();
        File file = new File(filePath);
        if (!file.exists()) {
            // Create the file if it does not exist
            try {
                file.createNewFile();
            } catch (IOException e) {
                System.out.println("Error creating new file: " + e.getMessage());
            }
        }
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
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
                }
                loadedTasks.add(task);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found.");
        }
        
        return loadedTasks;
    }
    
    /**
     * Writes the given list of tasks to the specified file.
     *
     * @param filePath The path to the file where tasks should be written.
     * @param tasks The list of Task objects to write to the file.
     * @throws IOException If an I/O error occurs.
     */
    public static void writeTasksToFile(String filePath, ArrayList<Task> tasks) throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            file.createNewFile();
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Task task : tasks) {
                String dataString = task.toDataString();
                writer.write(dataString);
                writer.newLine();
            }
        }
        assert new File(filePath).exists() : "File should exist after writing tasks.";
    }
}

