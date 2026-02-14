package jarvis.ui;

import java.io.IOException;

import java.util.List;

import jarvis.Jarvis;
import jarvis.storage.TaskStorage;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

/**
 * A GUI for Jarvis using FXML.
 */
public class Main extends Application {

    @Override
    public void start(Stage stage) {
        try {
            List<String> rawArgs = getParameters().getRaw();
            String dataPath = rawArgs.isEmpty() ? TaskStorage.FILE_PATH : rawArgs.get(0);
            Jarvis jarvis = new Jarvis(dataPath);
            FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("/view/MainWindow.fxml"));
            AnchorPane ap = fxmlLoader.load();
            Scene scene = new Scene(ap);
            stage.setScene(scene);
            fxmlLoader.<MainWindow>getController().setJarvis(jarvis);  // inject the Jarvis instance
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
