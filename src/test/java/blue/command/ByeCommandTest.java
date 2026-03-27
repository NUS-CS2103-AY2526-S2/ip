package blue.command;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class ByeCommandTest {
    @Test
    public void isExit_returnsTrue() {
        ByeCommand cmd = new ByeCommand();
        assertTrue(cmd.isExit());
    }
}
