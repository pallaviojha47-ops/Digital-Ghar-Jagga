package model;

public class DashboardStats {
    private int totalProperties;
    private int totalTenants;
    private int vacantProperties;
    private int occupiedProperties;
    private double totalCollected;
    private double pendingPayments;
    private double overduePayments;
    private double thisMonth;

    public int getTotalProperties() { return totalProperties; }
    public void setTotalProperties(int totalProperties) { this.totalProperties = totalProperties; }
    public int getTotalTenants() { return totalTenants; }
    public void setTotalTenants(int totalTenants) { this.totalTenants = totalTenants; }
    public int getVacantProperties() { return vacantProperties; }
    public void setVacantProperties(int vacantProperties) { this.vacantProperties = vacantProperties; }
    public int getOccupiedProperties() { return occupiedProperties; }
    public void setOccupiedProperties(int occupiedProperties) { this.occupiedProperties = occupiedProperties; }
    public double getTotalCollected() { return totalCollected; }
    public void setTotalCollected(double totalCollected) { this.totalCollected = totalCollected; }
    public double getPendingPayments() { return pendingPayments; }
    public void setPendingPayments(double pendingPayments) { this.pendingPayments = pendingPayments; }
    public double getOverduePayments() { return overduePayments; }
    public void setOverduePayments(double overduePayments) { this.overduePayments = overduePayments; }
    public double getThisMonth() { return thisMonth; }
    public void setThisMonth(double thisMonth) { this.thisMonth = thisMonth; }
}
