package blue;

import java.util.ArrayList;
import java.util.stream.Collectors;

import blue.task.Task;

/**
 * Represents a list of tasks in the Blue application.
 * Provides methods to add, retrieve, remove, and manage tasks.
 */
public class TaskList {
    private ArrayList<Task> tasks;

    /**
     * Creates a new empty TaskList.
     */
    public TaskList() {
        this.tasks = new ArrayList<>();
    }

    /**
     * Creates a new TaskList with the specified tasks.
     *
     * @param tasks The ArrayList of tasks to initialize the TaskList with.
     */
    public TaskList(ArrayList<Task> tasks) {
        this.tasks = tasks;
    }

    /**
     * Adds a task to the task list.
     *
     * @param task The task to add.
     */
    public void add(Task task) {
        assert task != null : "task should not be null";
        tasks.add(task);
    }

    public Task get(int index) {
        assert index >= 0 && index < tasks.size() : "index should be within valid range";
        return tasks.get(index);
    }

    /**
     * Removes and returns the task at the specified index.
     *
     * @param index The index of the task to remove.
     * @return The removed task.
     */
    public Task remove(int index) {
        assert index >= 0 && index < tasks.size() : "index should be within valid range";
        return tasks.remove(index);
    }

    public int size() {
        return tasks.size();
    }

    public ArrayList<Task> getTasks() {
        return tasks;
    }

    /**
     * Finds all tasks that contain the given keyword in their description.
     *
     * @param keyword the keyword to search for
     * @return a new TaskList containing all matching tasks
     */
    public TaskList find(String keyword) {
        assert keyword != null : "keyword should not be null";
        ArrayList<Task> matchingTasks = tasks.stream()
                .filter(task -> task.getDescription().contains(keyword))
                .collect(Collectors.toCollection(ArrayList::new));
        return new TaskList(matchingTasks);
    }
}
