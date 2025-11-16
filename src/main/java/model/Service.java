package model;

public class Service {
    private int id;
    private String status;
    private int servicePartId;
    private ServicePart servicePart;

    public Service() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getServicePartId() { return servicePartId; }
    public void setServicePartId(int servicePartId) { this.servicePartId = servicePartId; }

    public ServicePart getServicePart() { return servicePart; }
    public void setServicePart(ServicePart servicePart) { this.servicePart = servicePart; }
}
