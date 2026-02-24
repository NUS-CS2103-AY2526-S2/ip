package shadebot.ui;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import shadebot.Shade;

/**
 * A GUI for Shade using FXML.
 * This class serves as the main entry point for the JavaFX application,
 * responsible for initializing the primary stage and loading the main UI layout.
 */
public class Main extends Application {
    /**
     * The core instance of the Shade chatbot logic.
     */
    private Shade shadeBot = new Shade();

    /**
     * Starts the JavaFX application.
     * This method loads the {@code MainWindow.fxml} layout, configures the primary
     * stage with a title and minimum dimensions, injects the bot instance into
     * the UI controller, and displays the initial welcome message to the user.
     *
     * @param stage The primary stage for this application, onto which
     *      the application scene is set and displayed.
     */
    @Override
    public void start(Stage stage) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("/view/MainWindow.fxml"));
            AnchorPane ap = fxmlLoader.load();
            Scene scene = new Scene(ap);
            stage.setScene(scene);
            stage.setTitle("Shade"); // Add window title

            stage.setMinHeight(220);
            stage.setMinWidth(417);

            fxmlLoader.<MainWindow>getController().setBot(shadeBot);
            stage.show();
            fxmlLoader.<MainWindow>getController().displayWelcome(
                    "Hello! I'm Shade\nWhat can I do for you?\nType 'help' for more commands", null);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
