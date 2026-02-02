package shadebot.tasks;

import shadebot.storage.DefaultStorage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class TaskList {
    private final ArrayList<Task> tasks;

    public TaskList() {
        this(new ArrayList<Task>());
    }

    public TaskList(ArrayList<Task> tasks) {
        this.tasks = tasks;
    }

    public Task add(Task t) {
        this.tasks.add(t);
        this.save();
        return t;
    }

    public Task mark(int idx, boolean isMark) {
        this.tasks.get(idx).mark(isMark);
        this.save();
        return this.tasks.get(idx);
    }

    public Task remove(int idx) {
        Task t = this.tasks.get(idx);
        this.tasks.remove(idx);
        this.save();
        return t;
    }

    public int size() {
        return this.tasks.size();
    }

    public String list() {
        int i = 1;
        StringBuilder list = new StringBuilder();
        for (Task t: tasks) {
            list.append(i).append(".").append(t).append("\n");
            i++;
        }
        return list.toString();
    }

    public ArrayList<Task> find(String criteria) {
        return this.tasks.stream()
                .filter((t) -> t.containsKeyword(criteria))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    private void save() {
        DefaultStorage.getInstance().save(this.tasks);
    }
}
