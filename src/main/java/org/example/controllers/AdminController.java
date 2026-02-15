package org.example.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import org.example.entities.TransportType;
import org.example.entities.User;
import org.example.services.TransportTypeService;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

public class AdminController {

    private User currentUser;
    private TransportTypeService typeService = new TransportTypeService();

    @FXML
    public void initialize() {
    }

    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    @FXML
    private void ouvrirListe() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/vehicule_table_view.fxml"));
            Scene scene = new Scene(loader.load(), 1000, 700);

            // Pass types for filtering
            VehiculeListController controller = loader.getController();
            List<String> types = typeService.lister().stream()
                    .map(TransportType::getNom)
                    .collect(Collectors.toList());
            types.add(0, "Tous les types");
            controller.setFilterItems(FXCollections.observableArrayList(types));

            Stage stage = (Stage) (javafx.stage.Window.getWindows().stream().filter(w -> w.isShowing()).findFirst()
                    .orElse(null));
            if (stage != null)
                stage.setScene(scene);
        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible d'ouvrir la liste.");
        }
    }

    @FXML
    private void ouvrirListeTypes() {
        loadScene("/fxml/type_table_view.fxml");
    }

    private void loadScene(String fxml) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
            Scene scene = new Scene(loader.load(), 1000, 700);
            Stage stage = (Stage) (javafx.stage.Window.getWindows().stream().filter(w -> w.isShowing()).findFirst()
                    .orElse(null));
            if (stage != null)
                stage.setScene(scene);
        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible d'ouvrir la vue : " + fxml);
        }
    }

    @FXML
    private void handleLogout() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
            Scene scene = new Scene(loader.load(), 1000, 600);
            Stage stage = (Stage) javafx.stage.Window.getWindows().filtered(w -> w.isShowing()).get(0);
            stage.setScene(scene);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
