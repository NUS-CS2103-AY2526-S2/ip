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
import blue.Ui;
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
        UnmarkCommand cmd = new UnmarkCommand(0);
        Ui ui = new Ui();
        Storage storage = new Storage(TEST_FILE_PATH);
        cmd.execute(tasks, ui, storage);
        assertFalse(tasks.get(0).isDone());
    }
}
