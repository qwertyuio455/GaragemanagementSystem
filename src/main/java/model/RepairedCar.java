package model;

public class RepairedCar {
    private int id;
    private String repairCode;
    private String status;
    private String note;
    private int invoiceId;
    private int carId;

    private Car car; 

    public RepairedCar() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getRepairCode() { return repairCode; }
    public void setRepairCode(String repairCode) { this.repairCode = repairCode; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }

    public int getInvoiceId() { return invoiceId; }
    public void setInvoiceId(int invoiceId) { this.invoiceId = invoiceId; }

    public int getCarId() { return carId; }
    public void setCarId(int carId) { this.carId = carId; }

    public Car getCar() { return car; }
    public void setCar(Car car) { this.car = car; }
}
