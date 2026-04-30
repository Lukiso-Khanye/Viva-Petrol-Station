package application;

import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        try {
            Parent root = SceneNavigator.loadFXML("Login.fxml");
            Scene scene = new Scene(root);
           
            var css = SceneNavigator.getResourceUrl("style.css");
            if (css != null) scene.getStylesheets().add(css.toExternalForm());

            primaryStage.setTitle("Viva Petrol Station");
            primaryStage.setScene(scene);
            primaryStage.setResizable(false);
            primaryStage.show();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}

