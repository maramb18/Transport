package org.example.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.entities.*;
import org.example.services.TransportTypeService;
import org.example.services.VehiculeService;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

/** Simplified Admin Controller. */
public class AdminController {

    private User currentUser;

    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    // --- Vehicle Management ---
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
    private ComboBox<String> filterTypeComboBox;
    @FXML
    private TableView<BaseVehicule> vehiculeTable;
    @FXML
    private TableColumn<BaseVehicule, Integer> colVehiculeId;
    @FXML
    private TableColumn<BaseVehicule, String> colVehiculeType;
    @FXML
    private TableColumn<BaseVehicule, String> colVehiculeCompagnie;
    @FXML
    private TableColumn<BaseVehicule, String> colVehiculeNumero;
    @FXML
    private TableColumn<BaseVehicule, Integer> colVehiculeCapacite;
    @FXML
    private TableColumn<BaseVehicule, Double> colVehiculePrix;

    // --- Transport Type Management ---
    @FXML
    private TextField typeNomField;
    @FXML
    private TextField typePrixField;

    @FXML
    private TableView<TransportType> typeTable;
    @FXML
    private TableColumn<TransportType, Integer> colTypeId;
    @FXML
    private TableColumn<TransportType, String> colTypeNom;
    @FXML
    private TableColumn<TransportType, Double> colTypePrix;

    private VehiculeService vehiculeService = new VehiculeService();
    private TransportTypeService typeService = new TransportTypeService();

    private ObservableList<BaseVehicule> vehiculeList = FXCollections.observableArrayList();
    private ObservableList<TransportType> typeList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        setupVehiculeTable();
        setupTypeTable();
        loadInitialData();

        vehiculeTable.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null)
                fillVehiculeFields(newVal);
        });

        typeTable.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null)
                fillTypeFields(newVal);
        });
    }

    private void setupVehiculeTable() {
        colVehiculeId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colVehiculeType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colVehiculeCompagnie.setCellValueFactory(new PropertyValueFactory<>("compagnie"));
        colVehiculeNumero.setCellValueFactory(new PropertyValueFactory<>("numero"));
        colVehiculeCapacite.setCellValueFactory(new PropertyValueFactory<>("capacite"));
        colVehiculePrix.setCellValueFactory(new PropertyValueFactory<>("prix"));
    }

    private void setupTypeTable() {
        colTypeId.setCellValueFactory(new PropertyValueFactory<>("idType"));
        colTypeNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colTypePrix.setCellValueFactory(new PropertyValueFactory<>("prixDepart"));
    }

    private void loadInitialData() {
        rafraichirVehicules();
        refreshTypes();
    }

    @FXML
    private void rafraichirVehicules() {
        vehiculeList.setAll(vehiculeService.listerTous());
        vehiculeTable.setItems(vehiculeList);
    }

    @FXML
    private void refreshTypes() {
        List<TransportType> types = typeService.lister();
        typeList.setAll(types);
        typeTable.setItems(typeList);

        ObservableList<String> typeNames = FXCollections.observableArrayList(
                types.stream().map(TransportType::getNom).collect(Collectors.toList()));
        typeComboBox.setItems(typeNames);
        filterTypeComboBox.setItems(typeNames);
    }

    @FXML
    private void ajouterVehicule() {
        try {
            BaseVehicule v = createVehiculeInstance(typeComboBox.getValue());
            updateVehiculeFromFields(v);
            vehiculeService.ajouter(v);
            rafraichirVehicules();
            clearVehiculeFields();
        } catch (Exception e) {
            showAlert("Erreur", "Vérifiez les champs du véhicule.");
        }
    }

    @FXML
    private void modifierVehicule() {
        BaseVehicule selected = vehiculeTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            try {
                updateVehiculeFromFields(selected);
                vehiculeService.modifier(selected);
                rafraichirVehicules();
            } catch (Exception e) {
                showAlert("Erreur", "Modification impossible.");
            }
        }
    }

    @FXML
    private void supprimerVehicule() {
        BaseVehicule selected = vehiculeTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            vehiculeService.supprimer(selected.getType(), selected.getId());
            rafraichirVehicules();
        }
    }

    @FXML
    private void ajouterType() {
        try {
            TransportType t = new TransportType();
            t.setNom(typeNomField.getText());
            t.setPrixDepart(Double.parseDouble(typePrixField.getText()));
            typeService.ajouter(t);
            refreshTypes();
            typeNomField.clear();
            typePrixField.clear();
        } catch (Exception e) {
            showAlert("Erreur", "Vérifiez les champs de la catégorie.");
        }
    }

    @FXML
    private void modifierType() {
        TransportType selected = typeTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            try {
                selected.setNom(typeNomField.getText());
                selected.setPrixDepart(Double.parseDouble(typePrixField.getText()));
                typeService.modifier(selected);
                refreshTypes();
            } catch (Exception e) {
                showAlert("Erreur", "Modification impossible.");
            }
        }
    }

    @FXML
    private void supprimerType() {
        TransportType selected = typeTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            typeService.supprimer(selected.getIdType());
            refreshTypes();
        }
    }

    @FXML
    private void filtrerVehicules() {
        String filter = filterTypeComboBox.getValue();
        if (filter == null || filter.isEmpty()) {
            vehiculeTable.setItems(vehiculeList);
        } else {
            ObservableList<BaseVehicule> filtered = FXCollections.observableArrayList(
                    vehiculeList.stream().filter(v -> v.getType().equals(filter)).collect(Collectors.toList()));
            vehiculeTable.setItems(filtered);
        }
    }

    private void fillVehiculeFields(BaseVehicule v) {
        typeComboBox.setValue(v.getType());
        compagnieField.setText(v.getCompagnie());
        numeroField.setText(v.getNumero());
        capaciteField.setText(String.valueOf(v.getCapacite()));
        prixField.setText(String.valueOf(v.getPrix()));
    }

    private void fillTypeFields(TransportType t) {
        typeNomField.setText(t.getNom());
        typePrixField.setText(String.valueOf(t.getPrixDepart()));
    }

    private void updateVehiculeFromFields(BaseVehicule v) {
        v.setCompagnie(compagnieField.getText());
        v.setNumero(numeroField.getText());
        v.setCapacite(Integer.parseInt(capaciteField.getText()));
        v.setPrix(Double.parseDouble(prixField.getText()));
        v.setDisponible(true);
    }

    private BaseVehicule createVehiculeInstance(String type) {
        if (type == null)
            return new GenericVehicule("Inconnu");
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

    private void clearVehiculeFields() {
        compagnieField.clear();
        numeroField.clear();
        capaciteField.clear();
        prixField.clear();
    }

    @FXML
    private void handleLogout() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
            Scene scene = new Scene(loader.load(), 1000, 600);
            Stage stage = (Stage) vehiculeTable.getScene().getWindow();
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
