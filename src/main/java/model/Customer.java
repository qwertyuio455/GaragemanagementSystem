package model;

public class Customer {
    private int id;
    private String name;
    private String phone;
    private String address;
    private int userId;

    public Customer() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
}
