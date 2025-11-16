package dao;

import java.sql.*;

public class PaymentDAO extends DAO {

    public boolean savePayment(int invoiceId, double amount, String method) {
        String sql = "INSERT INTO Payment(amount, paymentDateTime, method, Invoiceid) " +
                     "VALUES(?, NOW(), ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, amount);
            ps.setString(2, method);
            ps.setInt(3, invoiceId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }
}

