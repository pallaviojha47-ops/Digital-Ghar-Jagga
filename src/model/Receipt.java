package model;

public class Receipt {
    private int id;
    private String receiptNo;
    private String date;
    private String tenantName;
    private String propertyName;
    private double amount;
    private String period;

    public Receipt() {}

    public Receipt(int id, String receiptNo, String date, String tenantName, String propertyName, double amount, String period) {
        this.id = id;
        this.receiptNo = receiptNo;
        this.date = date;
        this.tenantName = tenantName;
        this.propertyName = propertyName;
        this.amount = amount;
        this.period = period;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getReceiptNo() { return receiptNo; }
    public void setReceiptNo(String receiptNo) { this.receiptNo = receiptNo; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getTenantName() { return tenantName; }
    public void setTenantName(String tenantName) { this.tenantName = tenantName; }
    public String getPropertyName() { return propertyName; }
    public void setPropertyName(String propertyName) { this.propertyName = propertyName; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getPeriod() { return period; }
    public void setPeriod(String period) { this.period = period; }
}
