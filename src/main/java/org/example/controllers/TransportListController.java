package org.example.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import org.example.entities.*;
import org.example.services.ReservationService;
import org.example.services.VehiculeService;

import java.time.LocalDateTime;
import java.util.List;

/** Simplified Transport List Controller. */
public class TransportListController {

    private User currentUser;
    private String transportType;

    @FXML
    private Label titleLabel;
    @FXML
    private FlowPane transportCardsPane;

    private VehiculeService vehiculeService = new VehiculeService();
    private ReservationService reservationService = new ReservationService();

    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    public void setTransportType(String type) {
        this.transportType = type;
        titleLabel.setText("Liste des " + type + "s");
        loadVehicules();
    }

    private void loadVehicules() {
        displayVehiculesAsCards(vehiculeService.listerParType(transportType));
    }

    private void displayVehiculesAsCards(List<BaseVehicule> vehicules) {
        transportCardsPane.getChildren().clear();
        for (BaseVehicule v : vehicules) {
            transportCardsPane.getChildren().add(createSimpleVehiculeCard(v));
        }
    }

    private VBox createSimpleVehiculeCard(BaseVehicule vehicule) {
        VBox card = new VBox(15);
        card.getStyleClass().add("transport-card");
        card.setAlignment(Pos.CENTER);
        card.setPrefSize(300, 280);

        Label compLabel = new Label(vehicule.getCompagnie());
        compLabel.getStyleClass().add("title-label");
        compLabel.setStyle("-fx-font-size: 20px;");

        Label numLabel = new Label("N° " + vehicule.getNumero());
        numLabel.getStyleClass().add("subtitle-label");

        Label capLabel = new Label("👥 Capacité: " + vehicule.getCapacite());
        capLabel.getStyleClass().add("subtitle-label");
        capLabel.setStyle("-fx-font-weight: bold;");

        Label priceLabel = new Label(String.format("%.2f DT", vehicule.getPrix()));
        priceLabel.getStyleClass().add("title-label");
        priceLabel.setStyle("-fx-font-size: 22px; -fx-text-fill: -success-green;");

        Button reserveBtn = new Button("Réserver");
        reserveBtn.getStyleClass().add("button-primary");
        reserveBtn.setMaxWidth(Double.MAX_VALUE);
        reserveBtn.setOnAction(e -> handleReservation(vehicule));

        card.getChildren().addAll(compLabel, numLabel, capLabel, priceLabel, reserveBtn);
        return card;
    }

    private void handleReservation(BaseVehicule vehicule) {
        if (currentUser == null)
            return;
        Reservation r = new Reservation();
        r.setIdUser(currentUser.getIdUser());
        r.setTypeTransport(vehicule.getType());
        r.setIdVehicule(vehicule.getId());
        r.setDateReservation(LocalDateTime.now());
        r.setStatut("CONFIRMED");

        reservationService.ajouter(r);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Succès");
        alert.setHeaderText(null);
        alert.setContentText("Réservation effectuée pour " + vehicule.getCompagnie());
        alert.showAndWait();
    }

    @FXML
    private void goBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/user_menu.fxml"));
            Scene scene = new Scene(loader.load(), 1000, 600);
            UserMenuController c = loader.getController();
            c.setCurrentUser(currentUser);
            Stage stage = (Stage) transportCardsPane.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleLogout() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
            Scene scene = new Scene(loader.load(), 1000, 600);
            Stage stage = (Stage) transportCardsPane.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
