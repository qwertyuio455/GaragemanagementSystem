package dao;

import java.sql.*;
import java.util.*;

import model.Assignment;
import model.Car;
import model.Customer;
import model.Invoice;
import model.InvoiceLine;
import model.RepairedCar;
import model.ServicePart;
import model.Staff;

public class InvoiceDAO extends DAO {

    public List<Invoice> getUnpaidInvoice(int customerId) {
        List<Invoice> list = new ArrayList<>();
        String sql = "SELECT id, date, status, amount FROM Invoice " +
                     "WHERE CustomerUserid = ? AND status = 'UNPAID'";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, customerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Invoice inv = new Invoice();
                    inv.setId(rs.getInt("id"));
                    inv.setDate(rs.getDate("date").toLocalDate());
                    inv.setStatus(rs.getString("status"));
                    inv.setAmount(rs.getDouble("amount"));
                    list.add(inv);
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public Invoice getInvoiceDetail(int invoiceId) {

        Invoice invoice = null;

        String sql =
            "SELECT " +
            "   i.id AS invoiceId, i.date, i.status, i.amount, " +

            "   c.id AS cusId, c.name AS cusName, c.phone AS cusPhone, c.address AS cusAddress, " +

            "   sf.name AS staffName, " +  // Sales staff name only

            "   rc.id AS rcId, rc.repairCode, rc.status AS rcStatus, rc.note AS rcNote, " +
            "   car.id AS carId, car.licensePlate, car.brand, car.model, car.year, " +

            "   il.id AS ilId, il.quantity, il.unitPrice, il.Assignmentid, " +

            "   sp.id AS spId, sp.name AS spName, sp.unitPrice AS spPrice, sp.type AS spType, sp.des AS spDes, " +

            "   a.id AS assignId, a.dateTime AS assignDateTime, a.note AS assignNote, " +

            "   ts.id AS techId, ts.name AS techName, ts.phone AS techPhone, ts.role AS techRole " +

            "FROM Invoice i " +
            "LEFT JOIN Customer c ON c.Userid = i.CustomerUserid " +
            "LEFT JOIN Staff sf ON sf.Userid = i.StaffUserid " +          // SALE STAFF
            "LEFT JOIN RepairedCar rc ON rc.Invoiceid = i.id " +
            "LEFT JOIN Car car ON car.id = rc.Carid " +
            "LEFT JOIN InvoiceLine il ON il.Invoiceid = i.id " +
            "LEFT JOIN ServicePart sp ON sp.id = il.ServicePartid " +
            "LEFT JOIN Assignment a ON a.id = il.Assignmentid " +
            "LEFT JOIN Staff ts ON ts.id = a.technicalStaffId " +         // TECHNICAL STAFF (from Staff)
            "WHERE i.id = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, invoiceId);
            ResultSet rs = ps.executeQuery();

            List<RepairedCar> repairedList = new ArrayList<>();
            List<InvoiceLine> lineList = new ArrayList<>();

            while (rs.next()) {

                // =====================================================
                // INIT INVOICE ONLY ON FIRST ROW
                // =====================================================
                if (invoice == null) {
                    invoice = new Invoice();

                    invoice.setId(rs.getInt("invoiceId"));
                    invoice.setDate(rs.getDate("date").toLocalDate());
                    invoice.setStatus(rs.getString("status"));
                    invoice.setAmount(rs.getDouble("amount"));

                    // CUSTOMER
                    Customer cus = new Customer();
                    cus.setId(rs.getInt("cusId"));
                    cus.setName(rs.getString("cusName"));
                    cus.setPhone(rs.getString("cusPhone"));
                    cus.setAddress(rs.getString("cusAddress"));
                    invoice.setCustomer(cus);

                    // SALES STAFF
                    Staff sale = new Staff();
                    sale.setName(rs.getString("staffName")); // chỉ name
                    invoice.setStaff(sale);
                }

                // =====================================================
                // REPAIRED CAR + CAR
                // =====================================================
                int rcId = rs.getInt("rcId");
                if (rcId != 0 && repairedList.stream().noneMatch(x -> x.getId() == rcId)) {

                    RepairedCar rc = new RepairedCar();
                    rc.setId(rcId);
                    rc.setRepairCode(rs.getString("repairCode"));
                    rc.setStatus(rs.getString("rcStatus"));
                    rc.setNote(rs.getString("rcNote"));

                    Car car = new Car();
                    car.setId(rs.getInt("carId"));
                    car.setLicensePlate(rs.getString("licensePlate"));
                    car.setBrand(rs.getString("brand"));
                    car.setModel(rs.getString("model"));
                    car.setYear(rs.getInt("year"));

                    rc.setCar(car);
                    repairedList.add(rc);
                }

                // =====================================================
                // INVOICE LINE + SERVICE PART
                // =====================================================
                int ilId = rs.getInt("ilId");
                if (ilId != 0 && lineList.stream().noneMatch(x -> x.getId() == ilId)) {

                    InvoiceLine il = new InvoiceLine();
                    il.setId(ilId);
                    il.setQuantity(rs.getInt("quantity"));
                    il.setUnitPrice(rs.getDouble("unitPrice"));

                    // SERVICE PART
                    ServicePart sp = new ServicePart();
                    sp.setId(rs.getInt("spId"));
                    sp.setName(rs.getString("spName"));
                    sp.setUnitPrice(rs.getDouble("spPrice"));
                    sp.setType(rs.getString("spType"));
                    sp.setDes(rs.getString("spDes"));
                    il.setServicePart(sp);

                    // ASSIGNMENT + TECHNICAL STAFF
                    int assignId = rs.getInt("assignId");
                    if (assignId != 0) {

                        Assignment a = new Assignment();
                        a.setId(assignId);

                        Timestamp tss = rs.getTimestamp("assignDateTime");
                        if (tss != null) a.setDateTime(tss.toLocalDateTime());

                        a.setNote(rs.getString("assignNote"));

                        // TECHNICAL STAFF = Staff
                        int techId = rs.getInt("techId");
                        if (techId != 0) {
                            Staff tech = new Staff();
                            tech.setId(techId);
                            tech.setName(rs.getString("techName"));
                            tech.setPhone(rs.getString("techPhone"));
                            tech.setRole(rs.getString("techRole")); // phải = "TECHNICAL_STAFF"

                            a.setTechnicalStaff(tech);  // <=== cập nhật đúng model
                        }

                        il.setAssignment(a);
                    }

                    lineList.add(il);
                }
            }

            if (invoice != null) {
                invoice.setListRepairedCar(repairedList);
                invoice.setListUsedServicePart(lineList);
            }
            double total = 0;
            for (InvoiceLine line : lineList) {
                total += line.getQuantity() * line.getUnitPrice();
            }
            invoice.setAmount(total);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return invoice;
    }


    public boolean updateStatus(int invoiceId, String status) {
        String sql = "UPDATE Invoice SET status = ? WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, invoiceId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }
}
