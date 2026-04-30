package application;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class SceneNavigator {

    
    public static Parent loadFXML(String fxml) throws IOException {
        URL res = getResourceUrl(fxml);
        if (res == null) {
         
            res = SceneNavigator.class.getResource("/application/" + fxml);
        }
        if (res == null) throw new IOException("Resource not found: " + fxml);
        return FXMLLoader.load(res);
    }

  
    public static URL getResourceUrl(String name) {
        URL res = SceneNavigator.class.getResource(name);
        if (res == null) res = SceneNavigator.class.getResource("/application/" + name);
        return res;
    }

    
    public static void switchScene(javafx.scene.layout.Region currentRoot, String fxml, String title) {
        try {
            Parent p = loadFXML(fxml);
            Scene scene = new Scene(p);
            var css = getResourceUrl("style.css");
            if (css != null) scene.getStylesheets().add(css.toExternalForm());
            Stage stage = (Stage) currentRoot.getScene().getWindow();
            stage.setTitle(title);
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
            Platform.runLater(() -> new Alert(Alert.AlertType.ERROR, "Failed to load view: " + fxml + "\n" + e.getMessage()).show());
        }
    }
}