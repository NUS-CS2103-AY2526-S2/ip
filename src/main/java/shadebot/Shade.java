package shadebot;

import shadebot.exceptions.UnknownCommandException;
import shadebot.parsers.DefaultParser;
import shadebot.storage.DefaultStorage;
import shadebot.tasks.Task;
import shadebot.tasks.TaskList;
import shadebot.ui.Ui;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * The main entry point for ShadeBot.
 * <p>
 * Initializes the {@link TaskList} from persistent storage and
 * starts the {@link Ui} for user interaction.
 */
public class Shade {
    public static void main(String[] args) {
        Ui.getInstance().run(new TaskList(DefaultStorage.getInstance().load()));
    }
}
