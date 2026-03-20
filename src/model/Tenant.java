package model;

public class Tenant {
    private int id;
    private String name;
    private String email;
    private String phone;
    private String property;
    private double rent;
    private String status;

    public Tenant() {}

    public Tenant(int id, String name, String email, String phone, String property, double rent, String status) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.property = property;
        this.rent = rent;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getProperty() { return property; }
    public void setProperty(String property) { this.property = property; }
    public double getRent() { return rent; }
    public void setRent(double rent) { this.rent = rent; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
