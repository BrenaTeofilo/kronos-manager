package br.com.kronos.dao;

import br.com.kronos.factory.ConnectionFactory;
import br.com.kronos.model.Access;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class AccessDAO {

    public boolean registerAccess(Access access) {
        String sql = "INSERT INTO Access (user_id, date_time) VALUES (?, ?)";

        try (Connection conn = ConnectionFactory.connect()) {
            if (conn == null) {
                return false;
            }
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, access.getUserId());
                stmt.setTimestamp(2, new Timestamp(access.getDateTime().getTime()));
                stmt.executeUpdate();
                System.out.println("[DAO]: Access saved for user " + access.getUserId());
                return true;
            }
        } catch (SQLException e) {
            System.out.println("[SQL ERROR in registerAccess]: " + e.getMessage());
            return false;
        }
    }

    // Each row: {access id, user id, user name, date and time}
    public List<Object[]> listAccesses() {
        List<Object[]> rows = new ArrayList<>();
        String sql = "SELECT a.id, a.user_id, u.name, a.date_time "
                   + "FROM Access a JOIN User u ON u.id = a.user_id "
                   + "ORDER BY a.date_time DESC";
        SimpleDateFormat fmt = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        try (Connection conn = ConnectionFactory.connect()) {
            if (conn == null) {
                return rows;
            }
            try (PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    rows.add(new Object[]{
                        rs.getInt("id"),
                        rs.getInt("user_id"),
                        rs.getString("name"),
                        fmt.format(rs.getTimestamp("date_time"))
                    });
                }
            }
        } catch (SQLException e) {
            System.out.println("[SQL ERROR in listAccesses]: " + e.getMessage());
        }
        return rows;
    }
}
