package model;

public class Part {
    private int id;
    private int restockQuantity;
    private int servicePartId;

    private ServicePart servicePart;

    public Part() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getRestockQuantity() { return restockQuantity; }
    public void setRestockQuantity(int restockQuantity) { this.restockQuantity = restockQuantity; }

    public int getServicePartId() { return servicePartId; }
    public void setServicePartId(int servicePartId) { this.servicePartId = servicePartId; }

    public ServicePart getServicePart() { return servicePart; }
    public void setServicePart(ServicePart servicePart) { this.servicePart = servicePart; }
}
