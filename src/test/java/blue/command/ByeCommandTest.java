package blue.command;

import blue.TaskList;
import blue.Ui;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ByeCommandTest {
    @Test
    public void isExit_returnsTrue() {
        ByeCommand cmd = new ByeCommand();
        assertTrue(cmd.isExit());
    }
}
