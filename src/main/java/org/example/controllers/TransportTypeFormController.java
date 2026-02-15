package org.example.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.entities.TransportType;
import org.example.services.TransportTypeService;

public class TransportTypeFormController {

    @FXML
    private Label formTitle;
    @FXML
    private TextField nomField;
    @FXML
    private TextField prixField;
    @FXML
    private Button saveBtn;

    private TransportTypeService typeService = new TransportTypeService();
    private TransportType currentType;
    private boolean isEditMode = false;

    public void setType(TransportType t) {
        this.currentType = t;
        this.isEditMode = (t != null);

        if (isEditMode) {
            formTitle.setText("Modifier la Catégorie");
            nomField.setText(t.getNom());
            prixField.setText(String.valueOf(t.getPrixDepart()));
        } else {
            formTitle.setText("Nouvelle Catégorie");
        }
    }

    @FXML
    private void handleSave() {
        try {
            TransportType t = isEditMode ? currentType : new TransportType();
            t.setNom(nomField.getText());
            t.setPrixDepart(Double.parseDouble(prixField.getText()));

            if (isEditMode) {
                typeService.modifier(t);
            } else {
                typeService.ajouter(t);
            }
            handleBack();
        } catch (Exception e) {
            showAlert("Erreur", "Veuillez vérifier les champs Saisis.");
        }
    }

    @FXML
    private void handleBack() {
        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(
                    getClass().getResource("/fxml/type_table_view.fxml"));
            javafx.scene.Scene scene = new javafx.scene.Scene(loader.load(), 1000, 700);
            Stage stage = (Stage) nomField.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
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
