package application;

import javafx.animation.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

public class LoginController {

    @FXML private TextField txtUsername;
    @FXML private PasswordField txtPassword;
    @FXML private Button btnLogin;
    @FXML private Hyperlink linkRegister;
    @FXML private Hyperlink linkForgot;
    @FXML private AnchorPane root;
    @FXML private StackPane btnStack;
    @FXML private Pane particlePane;
    
    

    @FXML
    public void initialize() {
        
        FadeTransition ft = new FadeTransition(Duration.seconds(0.9), root);
        ft.setFromValue(0);
        ft.setToValue(1);
        ft.play();

        
        if (particlePane != null) particlePane.setMouseTransparent(true);

       
        if (btnStack != null) btnStack.addEventHandler(MouseEvent.MOUSE_MOVED, this::spawnParticleAtMouse);
    }

    private void spawnParticleAtMouse(MouseEvent e) {
      
        double x = e.getX();
        double y = e.getY();
        Circle c = new Circle(x, y, 3, Color.web("#ffffff", 0.95));
        c.setStroke(Color.web("#90caf9"));
        c.setStrokeWidth(0.6);

        particlePane.getChildren().add(c);

        TranslateTransition tt = new TranslateTransition(Duration.millis(700), c);
        tt.setByY(-30 - Math.random() * 20);
        tt.setByX((Math.random() - 0.5) * 60);

        FadeTransition fade = new FadeTransition(Duration.millis(700), c);
        fade.setFromValue(1.0);
        fade.setToValue(0.0);

        ScaleTransition st = new ScaleTransition(Duration.millis(700), c);
        st.setToX(2.5); st.setToY(2.5);

        ParallelTransition p = new ParallelTransition(tt, fade, st);
        p.setOnFinished(ev -> particlePane.getChildren().remove(c));
        p.play();
    }

    @FXML
    private void handleLogin() {
        String u = txtUsername.getText().trim();
        String p = txtPassword.getText();

        if (u.isEmpty() || p.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Enter username and password").show();
            return;
        }

        if (UserStore.authenticate(u, p)) {
            SceneNavigator.switchScene(root, "FuelRequest.fxml", "Request Fuel");
        } else {
            new Alert(Alert.AlertType.ERROR, "Invalid credentials. If you don't have an account register first.").show();
        }
    }

    @FXML
    private void goRegister() {
        SceneNavigator.switchScene(root, "Register.fxml", "Register");
    }

    @FXML
    private void goForgot() {
        SceneNavigator.switchScene(root, "ForgotPassword.fxml", "Reset Password");
    }
}