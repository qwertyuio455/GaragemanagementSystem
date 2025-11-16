package dao;

import model.Customer;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO extends DAO {

    public List<Customer> searchCustomer(String name) {
        List<Customer> list = new ArrayList<>();
        String sql =
            "SELECT id, name, phone, address, Userid " +
            "FROM Customer WHERE name LIKE ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + name + "%");

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Customer c = new Customer();
                c.setId(rs.getInt("id"));
                c.setName(rs.getString("name"));
                c.setPhone(rs.getString("phone"));
                c.setAddress(rs.getString("address"));
                c.setUserId(rs.getInt("Userid"));
                list.add(c);
            }
        } catch (Exception e) { e.printStackTrace(); }

        return list;
    }
}
