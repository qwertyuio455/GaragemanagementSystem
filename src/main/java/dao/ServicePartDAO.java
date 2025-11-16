package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.ServicePart;

public class ServicePartDAO extends DAO {

    public ServicePartDAO() {
        super();
    }

    public List<ServicePart> searchServicePart(String key) {
        List<ServicePart> list = new ArrayList<>();
        String sql = "SELECT id, name, unitPrice, type, des " +
                     "FROM ServicePart WHERE name LIKE ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + key + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ServicePart sp = new ServicePart();
                    sp.setId(rs.getInt("id"));
                    sp.setName(rs.getString("name"));
                    sp.setUnitPrice(rs.getDouble("unitPrice"));
                    sp.setType(rs.getString("type"));
                    sp.setDes(rs.getString("des"));
                    list.add(sp);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public ServicePart getDetail(Integer id) {
        String sql = "SELECT id, name, unitPrice, type, des " +
                     "FROM ServicePart WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    ServicePart sp = new ServicePart();
                    sp.setId(rs.getInt("id"));
                    sp.setName(rs.getString("name"));
                    sp.setUnitPrice(rs.getDouble("unitPrice"));
                    sp.setType(rs.getString("type"));
                    sp.setDes(rs.getString("des"));
                    return sp;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}