package org.example.services;

import org.example.entities.User;
import org.example.utils.DatabaseConnection;

import java.sql.*;

/** Service for user authentication and management. */
public class UserService {

    public User authenticate(String username, String password) {
        String sql = "SELECT * FROM user WHERE username=? AND password=?";
        try (Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new User(
                        rs.getInt("idUser"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null; // Authentication failed
    }

    public void createDefaultUsers() {
        String sql = "INSERT IGNORE INTO user (username, password, role) VALUES (?, ?, ?)";
        try (Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            // Create user
            ps.setString(1, "user");
            ps.setString(2, "user123");
            ps.setString(3, "USER");
            ps.executeUpdate();

            // Create admin
            ps.setString(1, "admin");
            ps.setString(2, "admin123");
            ps.setString(3, "ADMIN");
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
