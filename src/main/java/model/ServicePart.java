package model;

public class ServicePart {
    private int id;
    private String name;
    private double unitPrice;
    private String type;   
    private String des;

    public ServicePart() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getDes() { return des; }
    public void setDes(String des) { this.des = des; }
}
