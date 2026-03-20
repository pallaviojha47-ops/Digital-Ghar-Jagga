package model;

public class Payment {
    private int id;
    private String tenantName;
    private String propertyName;
    private double amount;
    private String dueDate;
    private String paidDate;
    private String status;

    public Payment() {}

    public Payment(int id, String tenantName, String propertyName, double amount, String dueDate, String paidDate, String status) {
        this.id = id;
        this.tenantName = tenantName;
        this.propertyName = propertyName;
        this.amount = amount;
        this.dueDate = dueDate;
        this.paidDate = paidDate;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTenantName() { return tenantName; }
    public void setTenantName(String tenantName) { this.tenantName = tenantName; }
    public String getPropertyName() { return propertyName; }
    public void setPropertyName(String propertyName) { this.propertyName = propertyName; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }
    public String getPaidDate() { return paidDate; }
    public void setPaidDate(String paidDate) { this.paidDate = paidDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
