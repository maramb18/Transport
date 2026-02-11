package org.example.services;

import org.example.entities.*;
import org.example.utils.DatabaseConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/** Service for reservation management with new 2-level architecture. */
public class ReservationService {

    public void ajouter(Reservation r) {
        String sql = "INSERT INTO reservation(idUser, idTransport, typeTransport, idVehicule, dateReservation, statut) VALUES (?,?,?,?,?,?)";
        try (Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, r.getIdUser());
            // For backward compatibility, set idTransport to 0 if using new structure
            ps.setInt(2, r.getIdTransport() > 0 ? r.getIdTransport() : 0);
            ps.setString(3, r.getTypeTransport());
            ps.setInt(4, r.getIdVehicule());
            ps.setTimestamp(5, Timestamp.valueOf(r.getDateReservation()));
            ps.setString(6, r.getStatut());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Reservation> listerParUser(int idUser) {
        List<Reservation> list = new ArrayList<>();
        VehiculeService vehiculeService = new VehiculeService();

        // Query reservations for the user
        String sql = "SELECT * FROM reservation WHERE idUser = ? ORDER BY dateReservation DESC";

        try (Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idUser);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Reservation res = new Reservation(
                        rs.getInt("idReservation"),
                        rs.getInt("idUser"),
                        rs.getInt("idTransport"),
                        rs.getTimestamp("dateReservation").toLocalDateTime(),
                        rs.getString("statut"));

                // Get typeTransport and idVehicule from new columns
                String typeTransport = rs.getString("typeTransport");
                int idVehicule = rs.getInt("idVehicule");

                res.setTypeTransport(typeTransport);
                res.setIdVehicule(idVehicule);

                // Fetch vehicle details from appropriate table
                if (typeTransport != null && idVehicule > 0) {
                    BaseVehicule vehicule = vehiculeService.getById(typeTransport, idVehicule);
                    if (vehicule != null) {
                        res.setTransportType(vehicule.getType());
                        res.setTransportCompagnie(vehicule.getCompagnie());
                        res.setTransportNumero(vehicule.getNumero());
                        res.setTransportCapacite(vehicule.getCapacite());
                        res.setTransportPrix(vehicule.getPrix());
                    }
                }

                list.add(res);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
