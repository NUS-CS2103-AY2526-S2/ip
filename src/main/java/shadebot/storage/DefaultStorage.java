package shadebot.storage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputFilter;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

import shadebot.tasks.Task;

/**
 * Default implementation of {@link Storage} using file-based serialization.
 * <p>
 * Provides methods to save and load {@link Task} objects to a data file.
 * Uses a singleton pattern to ensure only one storage instance exists.
 */
public class DefaultStorage implements Storage {
    /** Singleton instance of {@link DefaultStorage}. */
    private static DefaultStorage storage = null;

    /** Default file name used for task storage. */
    private static final String DEFAULT_FILENAME = "shade.dat";

    /** File name used by this storage instance. */
    private final String filename;

    /**
     * Private constructor to enforce singleton pattern.
     *
     * @param filename the file name to store tasks in
     */
    private DefaultStorage(String filename) {
        assert filename != null;
        this.filename = filename;
    }

    /**
     * Saves the provided list of tasks to the storage file.
     *
     * @param tasks the list of tasks to save
     */
    public void save(ArrayList<Task> tasks) {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(this.filename));
            oos.writeObject(tasks);
        } catch (IOException e) {
            System.err.println("Error saving file to " + this.filename);
        }
    }

    /**
     * Loads tasks from the storage file.
     * <p>
     * If the file does not exist, it is created and an empty list is returned.
     * Skips corrupted tasks and prints warnings to {@code System.err}.
     *
     * @return an {@link ArrayList} of loaded {@link Task} objects
     */
    @Override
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

    /**
     * Returns the singleton instance of {@link DefaultStorage} using the default file name.
     *
     * @return the singleton {@link DefaultStorage} instance
     */
    public static DefaultStorage getInstance() {
        return DefaultStorage.getInstance(DefaultStorage.DEFAULT_FILENAME);
    }

    /**
     * Returns the singleton instance of {@link DefaultStorage} using a custom file name.
     * <p>
     * Subsequent calls will return the same instance regardless of the filename provided.
     *
     * @param filename the file name to use for storage
     * @return the singleton {@link DefaultStorage} instance
     */
    public static DefaultStorage getInstance(String filename) {
        if (DefaultStorage.storage == null) {
            DefaultStorage.storage = new DefaultStorage(filename);
        }
        return DefaultStorage.storage;
    }

}
