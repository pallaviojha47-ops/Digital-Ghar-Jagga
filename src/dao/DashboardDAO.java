package dao;

import config.DBUtil;
import model.DashboardStats;
import model.Payment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DashboardDAO {

    public DashboardStats getLandlordStats(int landlordId) {
        DashboardStats stats = new DashboardStats();
        try (Connection con = DBUtil.getConnection()) {
            stats.setTotalProperties(singleInt(con, "SELECT COUNT(*) FROM properties WHERE landlord_id=" + landlordId));
            stats.setTotalTenants(singleInt(con, "SELECT COUNT(*) FROM properties WHERE landlord_id=" + landlordId + " AND tenant_id IS NOT NULL"));
            stats.setVacantProperties(singleInt(con, "SELECT COUNT(*) FROM properties WHERE landlord_id=" + landlordId + " AND status='VACANT'"));
            stats.setOccupiedProperties(singleInt(con, "SELECT COUNT(*) FROM properties WHERE landlord_id=" + landlordId + " AND status='OCCUPIED'"));
            stats.setTotalCollected(singleDouble(con,
                    "SELECT COALESCE(SUM(p.amount),0) FROM payments p JOIN properties pr ON p.property_id=pr.id WHERE pr.landlord_id=" + landlordId + " AND p.status='PAID'"));
            stats.setPendingPayments(singleDouble(con,
                    "SELECT COALESCE(SUM(p.amount),0) FROM payments p JOIN properties pr ON p.property_id=pr.id WHERE pr.landlord_id=" + landlordId + " AND p.status='PENDING'"));
            stats.setOverduePayments(singleDouble(con,
                    "SELECT COALESCE(SUM(p.amount),0) FROM payments p JOIN properties pr ON p.property_id=pr.id WHERE pr.landlord_id=" + landlordId + " AND p.status='OVERDUE'"));
            stats.setThisMonth(singleDouble(con,
                    "SELECT COALESCE(SUM(p.amount),0) FROM payments p JOIN properties pr ON p.property_id=pr.id WHERE pr.landlord_id=" + landlordId));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return stats;
    }

    public List<Payment> getPendingPaymentsForLandlord(int landlordId) {
        List<Payment> list = new ArrayList<>();
        String sql = "SELECT p.id, u.full_name tenant_name, pr.property_name, p.amount, p.due_date, p.paid_date, p.status " +
                "FROM payments p " +
                "JOIN users u ON p.tenant_id=u.id " +
                "JOIN properties pr ON p.property_id=pr.id " +
                "WHERE pr.landlord_id=? ORDER BY p.due_date ASC";
        try (Connection con = DBUtil.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, landlordId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Payment(
                        rs.getInt("id"),
                        rs.getString("tenant_name"),
                        rs.getString("property_name"),
                        rs.getDouble("amount"),
                        String.valueOf(rs.getDate("due_date")),
                        rs.getDate("paid_date") == null ? "-" : String.valueOf(rs.getDate("paid_date")),
                        rs.getString("status")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    private int singleInt(Connection con, String sql) throws SQLException {
        try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            rs.next();
            return rs.getInt(1);
        }
    }

    private double singleDouble(Connection con, String sql) throws SQLException {
        try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            rs.next();
            return rs.getDouble(1);
        }
    }
}
