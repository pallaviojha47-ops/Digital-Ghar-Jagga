package dao;

import config.DBUtil;
import model.Receipt;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReceiptDAO {
    public List<Receipt> getAllByLandlord(int landlordId) {
        List<Receipt> list = new ArrayList<>();
        String sql = "SELECT r.id, r.receipt_no, r.generated_date, u.full_name tenant_name, pr.property_name, p.amount, r.period_label " +
                "FROM receipts r JOIN payments p ON r.payment_id=p.id JOIN users u ON p.tenant_id=u.id JOIN properties pr ON p.property_id=pr.id " +
                "WHERE pr.landlord_id=? ORDER BY r.generated_date DESC";
        try (Connection con = DBUtil.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, landlordId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Receipt(
                        rs.getInt("id"), rs.getString("receipt_no"), String.valueOf(rs.getDate("generated_date")),
                        rs.getString("tenant_name"), rs.getString("property_name"), rs.getDouble("amount"), rs.getString("period_label")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Receipt> getAllByTenant(int tenantId) {
        List<Receipt> list = new ArrayList<>();
        String sql = "SELECT r.id, r.receipt_no, r.generated_date, u.full_name tenant_name, pr.property_name, p.amount, r.period_label " +
                "FROM receipts r JOIN payments p ON r.payment_id=p.id JOIN users u ON p.tenant_id=u.id JOIN properties pr ON p.property_id=pr.id " +
                "WHERE p.tenant_id=? ORDER BY r.generated_date DESC";
        try (Connection con = DBUtil.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, tenantId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Receipt(
                        rs.getInt("id"), rs.getString("receipt_no"), String.valueOf(rs.getDate("generated_date")),
                        rs.getString("tenant_name"), rs.getString("property_name"), rs.getDouble("amount"), rs.getString("period_label")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
