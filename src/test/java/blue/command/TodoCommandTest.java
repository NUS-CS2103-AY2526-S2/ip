package blue.command;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import blue.BlueException;
import blue.Storage;
import blue.TaskList;
import blue.Ui;

public class TodoCommandTest {
    private static final String TEST_FILE_PATH = "./data/test.txt";

    @AfterEach
    public void cleanup() throws IOException {
        Files.deleteIfExists(Paths.get(TEST_FILE_PATH));
    }

    @Test
    public void execute_validDescription_addsTask() throws BlueException {
        TodoCommand cmd = new TodoCommand("read book");
        TaskList tasks = new TaskList();
        Ui ui = new Ui();
        Storage storage = new Storage(TEST_FILE_PATH);
        cmd.execute(tasks, ui, storage);
        assertEquals(1, tasks.size());
        assertEquals("read book", tasks.get(0).getDescription());
    }
}
