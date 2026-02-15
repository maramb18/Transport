package org.example.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.entities.TransportType;
import org.example.entities.User;
import org.example.services.TransportTypeService;

import java.util.List;

/** Simplified User Menu Controller. */
public class UserMenuController {

    private User currentUser;
    private TransportTypeService typeService = new TransportTypeService();

    @FXML
    private BorderPane rootPane;
    @FXML
    private FlowPane cardsContainer;

    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    @FXML
    public void initialize() {
        loadTransportTypes();
    }

    private void loadTransportTypes() {
        cardsContainer.getChildren().clear();
        List<TransportType> types = typeService.lister();
        for (TransportType type : types) {
            cardsContainer.getChildren().add(createSimpleCard(type));
        }
    }

    private VBox createSimpleCard(TransportType type) {
        VBox card = new VBox(20);
        card.getStyleClass().add("transport-card");
        card.setAlignment(Pos.CENTER);
        card.setPrefSize(280, 220);

        Label nameLabel = new Label(type.getNom());
        nameLabel.getStyleClass().add("title-label");
        nameLabel.setStyle("-fx-font-size: 22px;");

        Label priceLabel = new Label("À partir de " + type.getPrixDepart() + " DT");
        priceLabel.getStyleClass().add("subtitle-label");
        priceLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: -success-green;");

        card.getChildren().addAll(nameLabel, priceLabel);
        card.setOnMouseClicked(event -> navigateToTransportList(type.getNom()));

        return card;
    }

    private void navigateToTransportList(String type) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/transport_list.fxml"));
            Scene scene = new Scene(loader.load(), 1000, 600);
            TransportListController controller = loader.getController();
            controller.setCurrentUser(currentUser);
            controller.setTransportType(type);
            Stage stage = (Stage) rootPane.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void showMyReservations() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/my_reservations.fxml"));
            Scene scene = new Scene(loader.load(), 1000, 600);
            MyReservationsController controller = loader.getController();
            controller.setCurrentUser(currentUser);
            Stage stage = (Stage) rootPane.getScene().getWindow();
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
            Stage stage = (Stage) rootPane.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
