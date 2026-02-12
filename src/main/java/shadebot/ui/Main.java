package shadebot.ui;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import shadebot.Shade;

public class Main extends Application {

    private Shade shadeBot = new Shade();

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