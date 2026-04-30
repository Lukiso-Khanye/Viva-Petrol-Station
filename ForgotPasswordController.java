package application;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class ForgotPasswordController {

    @FXML private TextField txtUsername;
    @FXML private PasswordField txtNewPassword;
    @FXML private AnchorPane root;

    @FXML
    private void handleReset() {
        String u = txtUsername.getText().trim();
        String p = txtNewPassword.getText();
        if (u.isBlank() || p.isBlank()) {
            new Alert(Alert.AlertType.WARNING, "Enter username and new password").show();
            return;
        }
        if (!UserStore.exists(u)) {
            new Alert(Alert.AlertType.ERROR, "Username not found").show();
            return;
        }
        boolean ok = UserStore.resetPassword(u, p);
        if (ok) {
            new Alert(Alert.AlertType.INFORMATION, "Password reset successful. Please login.").show();
            SceneNavigator.switchScene(root, "Login.fxml", "Login");
        } else {
            new Alert(Alert.AlertType.ERROR, "Could not reset password.").show();
        }
    }

    @FXML
    private void goLogin() {
        SceneNavigator.switchScene(root, "Login.fxml", "Login");
    }
}
