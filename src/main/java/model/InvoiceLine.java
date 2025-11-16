package model;

public class InvoiceLine {
    private int id;
    private int quantity;
    private double unitPrice;
    private int invoiceId;
    private int servicePartId;
    private int assignmentId;

    private ServicePart servicePart; 
    private Assignment assignment;

    public InvoiceLine(){}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

    public int getInvoiceId() { return invoiceId; }
    public void setInvoiceId(int invoiceId) { this.invoiceId = invoiceId; }

    public int getServicePartId() { return servicePartId; }
    public void setServicePartId(int servicePartId) { this.servicePartId = servicePartId; }

    public int getAssignmentId() { return assignmentId; }
    public void setAssignmentId(int assignmentId) { this.assignmentId = assignmentId; }

    public ServicePart getServicePart() { return servicePart; }
    public void setServicePart(ServicePart servicePart) { this.servicePart = servicePart; }

    public Assignment getAssignment() { return assignment; }
    public void setAssignment(Assignment assignment) { this.assignment = assignment; }
}
