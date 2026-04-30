package application;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;

public class RegisterController {

    @FXML private TextField txtUsername;
    @FXML private PasswordField txtPassword;
    @FXML private TextField txtFullname;
    @FXML private TextField txtEmail;
    @FXML private TextField txtCarReg;
    @FXML private ComboBox<String> cboCarModel;
    @FXML private AnchorPane root;

    @FXML
    public void initialize() {
       
        cboCarModel.getItems().addAll(
                "Toyota Corolla", 
                "Volkswagen Polo", 
                "Hyundai i20", 
                "BMW 320i",
                "Mercedes C200",
               "Toyota Hilux",
               "Nissan NP200",
                "Renault Kwid"
        );
    }

    @FXML
    private void handleRegister() {
        String username = txtUsername.getText().trim();
        String password = txtPassword.getText();
        String fullname = txtFullname.getText().trim();
        String email = txtEmail.getText().trim();
        String carModel = cboCarModel.getValue();
        String carReg = txtCarReg.getText().trim();

       
        if (username.isBlank() || password.isBlank() || fullname.isBlank()) {
            new Alert(Alert.AlertType.WARNING, "Please fill required fields: username, password and full name").show();
            return;
        }

        if (UserStore.exists(username)) {
            new Alert(Alert.AlertType.ERROR, "Username already exists. Choose another.").show();
            return;
        }

        
        boolean ok = UserStore.register(username, password, fullname, email, 
                carModel == null ? "" : carModel, carReg);

        if (ok) {
            new Alert(Alert.AlertType.INFORMATION, "Registration successful! You can now login.").show();
            SceneNavigator.switchScene(root, "Login.fxml", "Login");
        } else {
            new Alert(Alert.AlertType.ERROR, "Registration failed.").show();
        }
    }

    @FXML
    private void goLogin() {
        SceneNavigator.switchScene(root, "Login.fxml", "Login");
    }
}