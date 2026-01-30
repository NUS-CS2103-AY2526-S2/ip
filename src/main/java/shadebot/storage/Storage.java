package shadebot.storage;

import shadebot.tasks.Task;
import shadebot.tasks.TaskList;

import java.io.IOException;
import java.util.ArrayList;

public interface Storage {
    public void save(ArrayList<Task> tasks) throws IOException;
    public ArrayList<Task> load() throws IOException, ClassNotFoundException;
}
