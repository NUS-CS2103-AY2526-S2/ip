package krex;

/**
 * JavaFX {@link Application} subclass for the Krex chatbot GUI.
 * Creates the main window and displays it to the user.
 */

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    private final Krex krex = new Krex();

    /**
     * {@inheritDoc}
     * Sets up the primary stage with a {@link MainWindow} scene.
     */
    @Override
    public void start(Stage stage) {
        MainWindow window = new MainWindow(krex);
        Scene scene = new Scene(window.getRoot(), 500, 600);

        stage.setTitle("Krex");
        stage.setScene(scene);
        stage.show();
    }
}