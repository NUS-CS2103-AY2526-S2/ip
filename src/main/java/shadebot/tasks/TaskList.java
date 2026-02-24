package shadebot.tasks;

import java.util.ArrayList;
import java.util.stream.Collectors;

import shadebot.exceptions.DuplicateTaskException;
import shadebot.storage.DefaultStorage;

/**
 * Represents a collection of {@link Task} objects.
 * <p>
 * Provides methods to add, remove, mark, list, and get the size of tasks.
 * Automatically persists changes using {@link DefaultStorage}.
 */
public class TaskList {
    /** The list of tasks managed by this TaskList. */
    private final ArrayList<Task> tasks;

    /**
     * Constructs an empty {@code TaskList}.
     */
    public TaskList() {
        this(new ArrayList<Task>());
    }

    /**
     * Constructs a {@code TaskList} initialized with the given tasks.
     *
     * @param tasks the initial list of tasks
     */
    public TaskList(ArrayList<Task> tasks) {
        assert tasks != null;
        this.tasks = tasks;
    }

    /**
     * Adds a task to the list and saves the updated list.
     *
     * @param t the task to add
     * @return the added task
     */
    public Task add(Task t) {
        if (tasks.contains(t)) {
            int i = tasks.indexOf(t);
            throw new DuplicateTaskException("Duplicate task found: " + tasks.get(i).toString());
        }
        this.tasks.add(t);
        this.save();
        return t;
    }

    /**
     * Marks or unmarks a task as done, then saves the updated list.
     *
     * @param idx    the index of the task to mark/unmark
     * @param isMark {@code true} to mark as done, {@code false} to unmark
     * @return the updated task
     */
    public Task mark(int idx, boolean isMark) {
        this.tasks.get(idx).mark(isMark);
        this.save();
        return this.tasks.get(idx);
    }

    /**
     * Removes a task from the list and saves the updated list.
     *
     * @param idx the index of the task to remove
     * @return the removed task
     */
    public Task remove(int idx) {
        Task t = this.tasks.get(idx);
        this.tasks.remove(idx);
        this.save();
        return t;
    }

    /**
     * Returns the number of tasks in the list.
     *
     * @return the size of the task list
     */
    public int size() {
        return this.tasks.size();
    }

    /**
     * Returns a formatted string representing all tasks in the list, numbered line by line.
     *
     * @return a string listing all tasks
     */
    public String list() {
        int i = 1;
        StringBuilder list = new StringBuilder();
        for (Task t: tasks) {
            list.append(i).append(".").append(t).append("\n");
            i++;
        }
        return list.isEmpty() ? "No items in list" : list.toString();
    }

    /**
     * Searches for tasks that contain the specified keyword or criteria.
     * Filters the current task list and returns a new list of matching tasks.
     *
     * @param criteria The keyword or phrase to search for within the tasks.
     * @return An {@code ArrayList} containing all tasks that match the given criteria.
     */
    public ArrayList<Task> find(String criteria) {
        return this.tasks.stream()
                .filter((t) -> t.containsKeyword(criteria))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    /**
     * Saves the current task list to persistent storage using {@link DefaultStorage}.
     */
    private void save() {
        DefaultStorage.getInstance().save(this.tasks);
    }
}
