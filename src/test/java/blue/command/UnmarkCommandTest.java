package blue.command;

import static org.junit.jupiter.api.Assertions.assertFalse;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import blue.BlueException;
import blue.Storage;
import blue.TaskList;
import blue.task.Todo;

public class UnmarkCommandTest {
    private static final String TEST_FILE_PATH = "./data/test.txt";

    @AfterEach
    public void cleanup() throws IOException {
        Files.deleteIfExists(Paths.get(TEST_FILE_PATH));
    }

    @Test
    public void execute_validIndex_unmarksTask() throws BlueException {
        TaskList tasks = new TaskList();
        Todo task = new Todo("test task");
        task.mark();
        tasks.add(task);
        UnmarkCommand cmd = new UnmarkCommand(new int[]{0});
        Storage storage = new Storage(TEST_FILE_PATH);
        cmd.execute(tasks, storage);
        assertFalse(tasks.get(0).isDone());
    }

    @Test
    public void execute_multipleIndices_unmarksAllTasks() throws BlueException {
        TaskList tasks = new TaskList();
        Todo task1 = new Todo("test task 1");
        Todo task2 = new Todo("test task 2");
        Todo task3 = new Todo("test task 3");
        task1.mark();
        task2.mark();
        task3.mark();
        tasks.add(task1);
        tasks.add(task2);
        tasks.add(task3);
        UnmarkCommand cmd = new UnmarkCommand(new int[]{0, 2});
        Storage storage = new Storage(TEST_FILE_PATH);
        cmd.execute(tasks, storage);
        assertFalse(tasks.get(0).isDone());
        assertFalse(tasks.get(2).isDone());
    }
}
