package model;

public class Property {
    private int id;
    private String propertyCode;
    private String propertyName;
    private String address;
    private String type;
    private double monthlyRent;
    private String status;
    private String tenantName;

    public Property() {}

    public Property(int id, String propertyCode, String propertyName, String address, String type, double monthlyRent, String status, String tenantName) {
        this.id = id;
        this.propertyCode = propertyCode;
        this.propertyName = propertyName;
        this.address = address;
        this.type = type;
        this.monthlyRent = monthlyRent;
        this.status = status;
        this.tenantName = tenantName;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getPropertyCode() { return propertyCode; }
    public void setPropertyCode(String propertyCode) { this.propertyCode = propertyCode; }
    public String getPropertyName() { return propertyName; }
    public void setPropertyName(String propertyName) { this.propertyName = propertyName; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public double getMonthlyRent() { return monthlyRent; }
    public void setMonthlyRent(double monthlyRent) { this.monthlyRent = monthlyRent; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getTenantName() { return tenantName; }
    public void setTenantName(String tenantName) { this.tenantName = tenantName; }
}
