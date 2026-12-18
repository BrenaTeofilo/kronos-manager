package br.com.kronos.dao;

import br.com.kronos.factory.ConnectionFactory;
import br.com.kronos.model.Payment;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO {

    public boolean registerPayment(Payment payment) {
        String sql = "INSERT INTO Payment (user_id, `value`, date_payment) VALUES (?, ?, ?)";

        try (Connection conn = ConnectionFactory.connect()) {
            if (conn == null) {
                return false;
            }
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, payment.getIdUser());
                stmt.setBigDecimal(2, BigDecimal.valueOf(payment.getValue()));
                stmt.setTimestamp(3, new Timestamp(payment.getDatePayment().getTime()));
                stmt.executeUpdate();
                System.out.println("[DAO]: Payment saved for user " + payment.getIdUser());
                return true;
            }
        } catch (SQLException e) {
            System.out.println("[SQL ERROR in registerPayment]: " + e.getMessage());
            return false;
        }
    }

    // Each row: {payment id, user id, user name, value, date}
    public List<Object[]> listPayments() {
        List<Object[]> rows = new ArrayList<>();
        String sql = "SELECT p.id, p.user_id, u.name, p.`value`, p.date_payment "
                   + "FROM Payment p JOIN User u ON u.id = p.user_id "
                   + "ORDER BY p.date_payment DESC";
        SimpleDateFormat fmt = new SimpleDateFormat("dd/MM/yyyy HH:mm");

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
                        "R$ " + rs.getBigDecimal("value").toPlainString(),
                        fmt.format(rs.getTimestamp("date_payment"))
                    });
                }
            }
        } catch (SQLException e) {
            System.out.println("[SQL ERROR in listPayments]: " + e.getMessage());
        }
        return rows;
    }
}
