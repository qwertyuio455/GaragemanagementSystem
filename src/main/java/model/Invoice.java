package model;

import java.time.LocalDate;
import java.util.List;

public class Invoice {
    private int id;
    private LocalDate date;
    private String status;
    private double amount;

    private int customerUserId;
    private int staffUserId;

    private Customer customer;
    private Staff staff;
    private List<RepairedCar> listRepairedCar;
    private List<InvoiceLine> listUsedServicePart;
    private Payment payment;

    public Invoice() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public int getCustomerUserId() { return customerUserId; }
    public void setCustomerUserId(int customerUserId) { this.customerUserId = customerUserId; }

    public int getStaffUserId() { return staffUserId; }
    public void setStaffUserId(int staffUserId) { this.staffUserId = staffUserId; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public Staff getStaff() { return staff; }
    public void setStaff(Staff staff) { this.staff = staff; }

    public List<RepairedCar> getListRepairedCar() { return listRepairedCar; }
    public void setListRepairedCar(List<RepairedCar> listRepairedCar) { this.listRepairedCar = listRepairedCar; }

    public List<InvoiceLine> getListUsedServicePart() { return listUsedServicePart; }
    public void setListUsedServicePart(List<InvoiceLine> listUsedServicePart) { this.listUsedServicePart = listUsedServicePart; }

    public Payment getPayment() { return payment; }
    public void setPayment(Payment payment) { this.payment = payment; }
}
