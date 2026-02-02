package shadebot.storage;

import shadebot.tasks.Task;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputFilter;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class DefaultStorage implements Storage {
    private static DefaultStorage storage = null;
    private static final String DEFAULT_FILENAME = "shade.dat";

    private final String filename;


    private DefaultStorage(String filename) {
        this.filename = filename;
    }

    public void save(ArrayList<Task> tasks) {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(this.filename));
            oos.writeObject(tasks);
        } catch (IOException e) {
            System.err.println("Error saving file to " + this.filename);
        }
    }

    public ArrayList<Task> load() {

        if (!this.isFileExists()) {
            File file = new File(this.filename);

            File parent = file.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }

            try {
                file.createNewFile();
            } catch (IOException e) {
                System.err.println("Failed to create data file");
            }
            return new ArrayList<>();
        }

        ObjectInputStream ois = null;
        try {
            ois = new ObjectInputStream(new FileInputStream(this.filename));
        } catch (IOException e) {
            System.err.println("Failed to open data file");
            return new ArrayList<>();
        }
        ObjectInputFilter filter = ObjectInputFilter.Config.createFilter(
                "java.base/*;java.util.ArrayList;shadebot.tasks.*;!*"
        );
        ois.setObjectInputFilter(filter);

        Object obj = null;
        try {
            obj = ois.readObject();
        } catch (IOException e) {
            System.err.println("Failed to read from data file: " + e.getMessage());
            return new ArrayList<>();
        } catch (ClassNotFoundException e) {
            System.err.println("Corrupted data in data file");
            return new ArrayList<>();
        }

        if (!(obj instanceof ArrayList<?> list)) {
            System.err.println("Corrupted data in data file");
            return new ArrayList<>();
        }

        ArrayList<Task> tasks = new ArrayList<>();
        int i = 0;
        for (Object o : list) {
            if (!(o instanceof Task task)) {
                i++;
                continue;
            }
            tasks.add(task);
        }
        if (i > 0) {
            System.err.println("Skipped " + i + " tasks due to data corruption");
        }
        return tasks;
    }

    private boolean isFileExists() {
        return new File(this.filename).exists();
    }

    public static DefaultStorage getInstance() {
        return DefaultStorage.getInstance(DefaultStorage.DEFAULT_FILENAME);
    }


    public static DefaultStorage getInstance(String filename) {
        if (DefaultStorage.storage == null) {
            DefaultStorage.storage = new DefaultStorage(filename);
        }
        return DefaultStorage.storage;
    }

}
