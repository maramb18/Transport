package org.example.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.entities.*;
import org.example.services.TransportTypeService;
import org.example.services.VehiculeService;

import java.util.stream.Collectors;

public class VehiculeFormController {

    @FXML
    private Label formTitle;
    @FXML
    private ComboBox<String> typeComboBox;
    @FXML
    private TextField compagnieField;
    @FXML
    private TextField numeroField;
    @FXML
    private TextField capaciteField;
    @FXML
    private TextField prixField;
    @FXML
    private Button saveBtn;

    private VehiculeService vehiculeService = new VehiculeService();
    private TransportTypeService typeService = new TransportTypeService();
    private BaseVehicule currentVehicule;
    private boolean isEditMode = false;

    @FXML
    public void initialize() {
        typeComboBox.setItems(FXCollections.observableArrayList(
                typeService.lister().stream().map(TransportType::getNom).collect(Collectors.toList())));
    }

    public void setVehicule(BaseVehicule v) {
        this.currentVehicule = v;
        this.isEditMode = (v != null);

        if (isEditMode) {
            formTitle.setText("Modifier le Véhicule");
            typeComboBox.setValue(v.getType());
            compagnieField.setText(v.getCompagnie());
            numeroField.setText(v.getNumero());
            capaciteField.setText(String.valueOf(v.getCapacite()));
            prixField.setText(String.valueOf(v.getPrix()));
        } else {
            formTitle.setText("Ajouter un Véhicule");
        }
    }

    @FXML
    private void handleSave() {
        try {
            String type = typeComboBox.getValue();
            if (type == null)
                throw new Exception("Type requis");

            BaseVehicule v = isEditMode ? currentVehicule : createInstance(type);
            v.setType(type);
            v.setCompagnie(compagnieField.getText());
            v.setNumero(numeroField.getText());
            v.setCapacite(Integer.parseInt(capaciteField.getText()));
            v.setPrix(Double.parseDouble(prixField.getText()));
            v.setDisponible(true);

            if (isEditMode) {
                vehiculeService.modifier(v);
            } else {
                vehiculeService.ajouter(v);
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
                    getClass().getResource("/fxml/vehicule_table_view.fxml"));
            javafx.scene.Scene scene = new javafx.scene.Scene(loader.load(), 1000, 700);
            Stage stage = (Stage) compagnieField.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private BaseVehicule createInstance(String type) {
        switch (type) {
            case "Bus":
                return new Bus();
            case "Taxi":
                return new Taxi();
            case "Voiture":
                return new Voiture();
            case "Scooter":
                return new Scooter();
            default:
                return new GenericVehicule(type);
        }
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
