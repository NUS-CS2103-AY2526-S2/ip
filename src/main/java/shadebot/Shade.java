package shadebot;

import shadebot.storage.DefaultStorage;
import shadebot.tasks.TaskList;
import shadebot.ui.Ui;

/**
 * Main shadebot.Shade class.
 */
public class Shade {
    public static void main(String[] args) {
        Ui.getInstance().run(new TaskList(DefaultStorage.getInstance().load()));
    }
}
