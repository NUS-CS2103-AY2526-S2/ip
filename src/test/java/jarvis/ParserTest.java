package jarvis;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

import jarvis.command.Command;
import jarvis.command.DeadlineCommand;
import jarvis.command.EventCommand;
import jarvis.command.JarvisException;
import jarvis.command.TodoCommand;
import jarvis.parser.Parser;
import jarvis.storage.TaskStorage;
import jarvis.task.Deadline;
import jarvis.task.Event;
import jarvis.task.Task;
import jarvis.task.ToDo;
import jarvis.ui.Ui;

public class ParserTest {
    @Test
    public void todoCreationTest_success() {
        Path tempFile = null;
        try {
            tempFile = Files.createTempFile("parser-test-todo", ".txt");
            ArrayList<Task> tasks = new ArrayList<>();
            Ui ui = new Ui();
            TaskStorage storage = new TaskStorage(tempFile.toString());

            Command command = Parser.parse("todo Read book");
            assertTrue(command instanceof TodoCommand);

            command.execute(tasks, ui, storage);

            assertEquals(1, tasks.size());
            assertTrue(tasks.get(0) instanceof ToDo);
            assertEquals("Read book", tasks.get(0).getDescription());
            assertFalse(tasks.get(0).isDone());
        } catch (Exception e) {
            fail("Exception should not be thrown for valid todo command");
        } finally {
            if (tempFile != null) {
                tempFile.toFile().delete();
            }
        }
    }

    @Test
    public void todoCreationTest_missingDescription() {
        Path tempFile = null;
        try {
            tempFile = Files.createTempFile("parser-test-todo-missing", ".txt");
            ArrayList<Task> tasks = new ArrayList<>();
            Ui ui = new Ui();
            TaskStorage storage = new TaskStorage(tempFile.toString());

            Command command = Parser.parse("todo ");
            command.execute(tasks, ui, storage);
            fail("Exception should be thrown for missing description");
        } catch (JarvisException e) {
            assertEquals("The description of a todo cannot be empty.", e.getMessage());
        } catch (Exception e) {
            fail("Unexpected exception type: " + e.getMessage());
        } finally {
            if (tempFile != null) {
                tempFile.toFile().delete();
            }
        }
    }

    @Test
    public void deadlineCreationTest_success() {
        Path tempFile = null;
        try {
            tempFile = Files.createTempFile("parser-test-deadline", ".txt");
            ArrayList<Task> tasks = new ArrayList<>();
            Ui ui = new Ui();
            TaskStorage storage = new TaskStorage(tempFile.toString());

            Command command = Parser.parse("deadline Submit report /by 1 Dec 2023 6pm");
            assertTrue(command instanceof DeadlineCommand);

            command.execute(tasks, ui, storage);

            assertEquals(1, tasks.size());
            assertTrue(tasks.get(0) instanceof Deadline);
            assertEquals("Submit report", tasks.get(0).getDescription());
            assertEquals("2023-12-01T18:00:00", ((Deadline) tasks.get(0)).getBy());
            assertFalse(tasks.get(0).isDone());
        } catch (Exception e) {
            fail("Exception should not be thrown for valid deadline command");
        } finally {
            if (tempFile != null) {
                tempFile.toFile().delete();
            }
        }
    }

    @Test
    public void deadlineCreationTest_missingBy() {
        Path tempFile = null;
        try {
            tempFile = Files.createTempFile("parser-test-deadline-missing", ".txt");
            ArrayList<Task> tasks = new ArrayList<>();
            Ui ui = new Ui();
            TaskStorage storage = new TaskStorage(tempFile.toString());

            Command command = Parser.parse("deadline Submit report");
            command.execute(tasks, ui, storage);
            fail("Exception should be thrown for missing /by");
        } catch (JarvisException e) {
            assertEquals("Please specify a deadline using '/by'.", e.getMessage());
        } catch (Exception e) {
            fail("Unexpected exception type: " + e.getMessage());
        } finally {
            if (tempFile != null) {
                tempFile.toFile().delete();
            }
        }
    }

    @Test
    public void eventCreationTest_success() {
        Path tempFile = null;
        try {
            tempFile = Files.createTempFile("parser-test-event", ".txt");
            ArrayList<Task> tasks = new ArrayList<>();
            Ui ui = new Ui();
            TaskStorage storage = new TaskStorage(tempFile.toString());

            Command command = Parser.parse("event Team meeting /from 15/11/2023 10:00 /to 15/11/2023 12:00");
            assertTrue(command instanceof EventCommand);

            command.execute(tasks, ui, storage);

            assertEquals(1, tasks.size());
            assertTrue(tasks.get(0) instanceof Event);
            assertEquals("Team meeting", tasks.get(0).getDescription());
            assertEquals("2023-11-15T10:00:00", ((Event) tasks.get(0)).getFrom());
            assertEquals("2023-11-15T12:00:00", ((Event) tasks.get(0)).getTo());
            assertFalse(tasks.get(0).isDone());
        } catch (Exception e) {
            fail("Exception should not be thrown for valid event command");
        } finally {
            if (tempFile != null) {
                tempFile.toFile().delete();
            }
        }
    }

    @Test
    public void eventCreationTest_missingFromOrTo() {
        Path tempFile = null;
        try {
            tempFile = Files.createTempFile("parser-test-event-missing", ".txt");
            ArrayList<Task> tasks = new ArrayList<>();
            Ui ui = new Ui();
            TaskStorage storage = new TaskStorage(tempFile.toString());

            Command command = Parser.parse("event Team meeting");
            command.execute(tasks, ui, storage);
            fail("Exception should be thrown for missing /from or /to");
        } catch (JarvisException e) {
            assertEquals("Please specify an event using '/from' and '/to'.", e.getMessage());
        } catch (Exception e) {
            fail("Unexpected exception type: " + e.getMessage());
        } finally {
            if (tempFile != null) {
                tempFile.toFile().delete();
            }
        }
    }

}
