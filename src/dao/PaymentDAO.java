package dao;

import config.DBUtil;
import model.Payment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO {

    public List<Payment> getAllByLandlord(int landlordId) {
        List<Payment> list = new ArrayList<>();
        String sql = "SELECT p.id, u.full_name tenant_name, pr.property_name, p.amount, p.due_date, p.paid_date, p.status " +
                "FROM payments p JOIN users u ON p.tenant_id=u.id JOIN properties pr ON p.property_id=pr.id " +
                "WHERE pr.landlord_id=? ORDER BY p.due_date DESC";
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

    public List<Payment> getAllByTenant(int tenantId) {
        List<Payment> list = new ArrayList<>();
        String sql = "SELECT p.id, u.full_name tenant_name, pr.property_name, p.amount, p.due_date, p.paid_date, p.status " +
                "FROM payments p JOIN users u ON p.tenant_id=u.id JOIN properties pr ON p.property_id=pr.id " +
                "WHERE p.tenant_id=? ORDER BY p.due_date DESC";
        try (Connection con = DBUtil.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, tenantId);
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

    public boolean addPayment(int tenantId, int propertyId, double amount, Date dueDate) {
        String sql = "INSERT INTO payments(tenant_id, property_id, amount, due_date, paid_date, status) VALUES(?,?,?,?,NULL,'PENDING')";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, tenantId);
            ps.setInt(2, propertyId);
            ps.setDouble(3, amount);
            ps.setDate(4, dueDate);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean markAsPaid(int paymentId, Date paidDate) {
        String sql = "UPDATE payments SET paid_date=?, status='PAID' WHERE id=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, paidDate);
            ps.setInt(2, paymentId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}