package dao;

import java.sql.*;

public class InvoiceLineDAO extends DAO {

    public boolean addServicePart(int invoiceId, int servicePartId, int quantity) throws Exception {
        if (quantity <= 0) throw new Exception("Invalid quantity");

        // Kiểm tra tồn kho nếu là PART
        String checkTypeSql = "SELECT type FROM ServicePart WHERE id = ?";
        String stockSql     = "SELECT restockQuantity FROM Part WHERE ServicePartid = ?";
        String updateStock  = "UPDATE Part SET restockQuantity = restockQuantity - ? WHERE ServicePartid = ?";
        String findLine     = "SELECT id, quantity FROM InvoiceLine WHERE Invoiceid=? AND ServicePartid=?";
        String insertLine   = "INSERT INTO InvoiceLine(quantity, unitPrice, Invoiceid, ServicePartid) " +
                              "SELECT ?, unitPrice, ?, ? FROM ServicePart WHERE id=?";
        String updateLine   = "UPDATE InvoiceLine SET quantity = quantity + ? WHERE id=?";

        try {
            con.setAutoCommit(false);

            // check type
            String type = null;
            try (PreparedStatement ps = con.prepareStatement(checkTypeSql)) {
                ps.setInt(1, servicePartId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) type = rs.getString("type");
                }
            }

            if ("PART".equalsIgnoreCase(type)) {
                int stock = 0;
                try (PreparedStatement ps = con.prepareStatement(stockSql)) {
                    ps.setInt(1, servicePartId);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) stock = rs.getInt(1);
                    }
                }
                if (stock < quantity) {
                    con.rollback();
                    throw new Exception("Not enough stock");
                }
                try (PreparedStatement ps = con.prepareStatement(updateStock)) {
                    ps.setInt(1, quantity);
                    ps.setInt(2, servicePartId);
                    ps.executeUpdate();
                }
            }

            // kiểm tra đã có dòng chưa
            int lineId = -1;
            try (PreparedStatement ps = con.prepareStatement(findLine)) {
                ps.setInt(1, invoiceId);
                ps.setInt(2, servicePartId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) lineId = rs.getInt("id");
                }
            }

            if (lineId == -1) {
                try (PreparedStatement ps = con.prepareStatement(insertLine)) {
                    ps.setInt(1, quantity);
                    ps.setInt(2, invoiceId);
                    ps.setInt(3, servicePartId);
                    ps.setInt(4, servicePartId);
                    ps.executeUpdate();
                }
            } else {
                try (PreparedStatement ps = con.prepareStatement(updateLine)) {
                    ps.setInt(1, quantity);
                    ps.setInt(2, lineId);
                    ps.executeUpdate();
                }
            }

            con.commit();
            return true;

        } catch (Exception e) {
            con.rollback();
            throw e;
        } finally {
            con.setAutoCommit(true);
        }
    }
}
