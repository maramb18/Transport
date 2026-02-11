package org.example.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.entities.User;
import org.example.services.UserService;

/** Controller for login authentication. */
public class LoginController {

    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Label errorLabel;

    private UserService userService = new UserService();

    @FXML
    public void initialize() {
        // Ensure default users exist
        userService.createDefaultUsers();
    }

    @FXML
    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Veuillez remplir tous les champs");
            errorLabel.setVisible(true);
            return;
        }

        User user = userService.authenticate(username, password);

        if (user != null) {
            try {
                String fxml = user.isAdmin() ? "/fxml/admin.fxml" : "/fxml/user_menu.fxml";
                FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
                Scene scene = new Scene(loader.load(), 1000, 600);

                // Pass user to controller
                if (user.isAdmin()) {
                    AdminController controller = loader.getController();
                    controller.setCurrentUser(user);
                } else {
                    UserMenuController controller = loader.getController();
                    controller.setCurrentUser(user);
                }

                Stage stage = (Stage) usernameField.getScene().getWindow();
                stage.setScene(scene);
            } catch (Exception e) {
                e.printStackTrace();
                showAlert("Erreur", "Impossible de charger l'interface");
            }
        } else {
            errorLabel.setText("Identifiants incorrects");
            errorLabel.setVisible(true);
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
