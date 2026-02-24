package shadebot.storage;

import java.util.ArrayList;

import shadebot.tasks.Task;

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
