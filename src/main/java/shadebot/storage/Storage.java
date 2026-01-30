package shadebot.storage;

import shadebot.tasks.Task;
import shadebot.tasks.TaskList;

import java.io.IOException;
import java.util.ArrayList;

/**
 * Represents a storage mechanism for persisting and retrieving tasks.
 */
public interface Storage {
    /**
     * Saves the given list of tasks to persistent storage.
     *
     * @param tasks the list of tasks to save
     * @throws RuntimeException if an error occurs during saving
     */
    public void save(ArrayList<Task> tasks);

    /**
     * Loads the list of tasks from persistent storage.
     *
     * @return an {@link ArrayList} of {@link Task} objects
     * @throws RuntimeException if an error occurs during loading
     */
    public ArrayList<Task> load();
}
