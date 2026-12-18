package br.com.kronos.dao;

import br.com.kronos.model.User;
import br.com.kronos.factory.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    public void registerUser(User user) {
        String sql = "INSERT INTO User (name, telephone, address, type, access_password, plan, health_observations, pay_status) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.connect()) {
            if (conn != null) {
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setString(1, user.getName());
                    stmt.setString(2, user.getTelephone());
                    stmt.setString(3, user.getAddress());
                    stmt.setString(4, user.getType());
                    stmt.setString(5, user.getAccessPassword());
                    stmt.setString(6, user.getPlan());
                    stmt.setString(7, user.getHealthObservations());
                    stmt.setString(8, user.getPayStatus());

                    stmt.executeUpdate();
                    System.out.println("[DAO]: User " + user.getName() + " saved in MySQL.");
                }
            } else {
                System.out.println("[DAO]: Connection is null. Check the driver or the database.");
            }
        } catch (SQLException e) {
            System.out.println("[SQL ERROR in registerUser]: " + e.getMessage());
        }
    }

    // Returns every user (students and employees)
    public List<User> listUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM User";

        try (Connection conn = ConnectionFactory.connect()) {
            if (conn == null) {
                return users;
            }
            try (PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    User u = new User();
                    u.setId(rs.getInt("id"));
                    u.setName(rs.getString("name"));
                    u.setTelephone(rs.getString("telephone"));
                    u.setAddress(rs.getString("address"));
                    u.setType(rs.getString("type"));
                    u.setAccessPassword(rs.getString("access_password"));
                    u.setPlan(rs.getString("plan"));
                    u.setHealthObservations(rs.getString("health_observations"));
                    u.setPayStatus(rs.getString("pay_status"));
                    users.add(u);
                }
            }
        } catch (SQLException e) {
            System.out.println("[SQL ERROR in listUsers]: " + e.getMessage());
        }
        return users;
    }

    // Used after a payment is registered
    public boolean updatePayStatus(int userId, String payStatus) {
        String sql = "UPDATE User SET pay_status = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.connect()) {
            if (conn == null) {
                return false;
            }
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, payStatus);
                stmt.setInt(2, userId);
                return stmt.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            System.out.println("[SQL ERROR in updatePayStatus]: " + e.getMessage());
            return false;
        }
    }
}
