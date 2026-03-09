package luna.gui;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import luna.Luna;

/**
 * A GUI for Duke using FXML.
 */
public class Main extends Application {
    private static final String APP_TITLE = "Luna"; // The product name to display in the window title bar
    private Luna luna = new Luna();

    @Override
    public void start(Stage stage) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("/view/MainWindow.fxml"));
            AnchorPane ap = fxmlLoader.load();
            Scene scene = new Scene(ap);

            // Global styling (padding, fonts, colors, bubble styles)
            scene.getStylesheets().add(Main.class.getResource("/view/styles.css").toExternalForm());

            stage.setTitle(APP_TITLE);
            stage.setScene(scene);
            fxmlLoader.<MainWindow>getController().setLuna(luna); // inject the Luna instance
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
