package blue.command;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import blue.BlueException;
import blue.Storage;
import blue.TaskList;
import blue.Ui;
import blue.task.Event;

public class EventCommandTest {
    private static final String TEST_FILE_PATH = "./data/test.txt";

    @AfterEach
    public void cleanup() throws IOException {
        Files.deleteIfExists(Paths.get(TEST_FILE_PATH));
    }

    @Test
    public void execute_validEvent_addsTask() throws BlueException {
        EventCommand cmd = new EventCommand("meeting", "2024-12-25 1400", "2024-12-25 1600");
        TaskList tasks = new TaskList();
        Ui ui = new Ui();
        Storage storage = new Storage(TEST_FILE_PATH);
        cmd.execute(tasks, ui, storage);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0) instanceof Event);
    }
}
