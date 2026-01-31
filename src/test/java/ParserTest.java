import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

public class ParserTest {
    @Test
    public void todoCreationTest_success() {
        try {
            Task todo = Parser.parse("todo Read book");
            assertEquals("Read book", todo.getDescription());
            assertEquals(false, todo.isDone());
        } catch (Exception e) {
            fail("Exception should not be thrown for valid todo command");
        }
    }

    @Test
    public void todoCreationTest_missingDescription() {
        try {
            Parser.parse("todo ");
            fail("Exception should be thrown for missing description");
        } catch (Exception e) {
            assertEquals("The description of a todo cannot be empty.", e.getMessage());
        }
    }

    @Test
    public void deadlineCreationTest_success() {
        try {
            Task deadline = Parser.parse("deadline Submit report /by 2023-12-01");
            assertEquals("Submit report", deadline.getDescription());
            assertEquals("2023-12-01", ((Deadline) deadline).getBy());
            assertEquals(false, deadline.isDone());
        } catch (Exception e) {
            fail("Exception should not be thrown for valid deadline command");
        }
    }

    @Test
    public void deadlineCreationTest_missingBy() {
        try {
            Parser.parse("deadline Submit report");
            fail("Exception should be thrown for missing /by");
        } catch (Exception e) {
            assertEquals("The deadline command must include a /by clause.", e.getMessage());
        }
    }

    @Test
    public void eventCreationTest_success() {
        try {
            Task event = Parser.parse("event Team meeting /at 2023-11-15 10:00");
            assertEquals("Team meeting", event.getDescription());
            assertEquals("2023-11-15 10:00", ((Event) event).getAt());
            assertEquals(false, event.isDone());
        } catch (Exception e) {
            fail("Exception should not be thrown for valid event command");
        }
    }

    @Test
    public void eventCreationTest_missingAt() {
        try {
            Parser.parse("event Team meeting");
            fail("Exception should be thrown for missing /at");
        } catch (Exception e) {
            assertEquals("The event command must include a /at clause.", e.getMessage());
        }
    }

}