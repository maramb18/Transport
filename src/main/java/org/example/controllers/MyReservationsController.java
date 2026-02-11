package org.example.controllers;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.entities.Reservation;
import org.example.entities.User;
import org.example.services.ReservationService;

import java.time.format.DateTimeFormatter;
import java.util.List;

/** Controller for viewing user's reservations. */
public class MyReservationsController {

    private User currentUser;

    @FXML
    private TableView<Reservation> reservationTable;
    @FXML
    private TableColumn<Reservation, String> colId;
    @FXML
    private TableColumn<Reservation, String> colType;
    @FXML
    private TableColumn<Reservation, String> colCompagnie;
    @FXML
    private TableColumn<Reservation, String> colNumero;
    @FXML
    private TableColumn<Reservation, String> colCapacite;
    @FXML
    private TableColumn<Reservation, String> colDate;
    @FXML
    private TableColumn<Reservation, String> colStatut;
    @FXML
    private TableColumn<Reservation, String> colPrix;
    @FXML
    private Label totalLabel;

    private ReservationService reservationService = new ReservationService();

    @FXML
    public void initialize() {
        // Setup table columns
        colId.setCellValueFactory(data -> new SimpleStringProperty(String.valueOf(data.getValue().getIdReservation())));
        colType.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTransportType()));
        colCompagnie.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTransportCompagnie()));
        colNumero.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTransportNumero()));
        colCapacite.setCellValueFactory(
                data -> new SimpleStringProperty(String.valueOf(data.getValue().getTransportCapacite())));
        colDate.setCellValueFactory(data -> {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            return new SimpleStringProperty(data.getValue().getDateReservation().format(formatter));
        });
        colStatut.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getStatut()));
        colPrix.setCellValueFactory(
                data -> new SimpleStringProperty(String.format("%.2f", data.getValue().getTransportPrix())));
    }

    public void setCurrentUser(User user) {
        this.currentUser = user;
        loadReservations();
    }

    private void loadReservations() {
        if (currentUser != null) {
            List<Reservation> reservations = reservationService.listerParUser(currentUser.getIdUser());
            reservationTable.getItems().clear();
            reservationTable.getItems().addAll(reservations);
            totalLabel.setText(String.valueOf(reservations.size()));
        }
    }

    @FXML
    private void goBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/user_menu.fxml"));
            Scene scene = new Scene(loader.load(), 1000, 600);

            UserMenuController controller = loader.getController();
            controller.setCurrentUser(currentUser);

            Stage stage = (Stage) reservationTable.getScene().getWindow();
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
            Stage stage = (Stage) reservationTable.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
