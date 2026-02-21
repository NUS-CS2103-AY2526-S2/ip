import java.io.IOException;

import blue.Blue;
import gui.MainWindow;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

/**
 * A GUI for Blue using FXML.
 */
public class Main extends Application {

    private Blue blue = new Blue();

    @Override
    public void start(Stage stage) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("/view/MainWindow.fxml"));
            AnchorPane ap = fxmlLoader.load();
            Scene scene = new Scene(ap);
            stage.setScene(scene);
            stage.setTitle("Blue");
            stage.setResizable(true);
            stage.setMinWidth(320);
            stage.setMinHeight(450);
            fxmlLoader.<MainWindow>getController().setBlue(blue);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
