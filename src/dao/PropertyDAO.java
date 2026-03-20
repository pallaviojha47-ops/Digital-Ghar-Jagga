package dao;

import config.DBUtil;
import model.Property;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PropertyDAO {

    public List<Property> getAllByLandlord(int landlordId) {
        List<Property> list = new ArrayList<>();
        String sql = "SELECT p.*, u.full_name tenant_name FROM properties p LEFT JOIN users u ON p.tenant_id=u.id WHERE p.landlord_id=?";
        try (Connection con = DBUtil.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, landlordId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Property(
                        rs.getInt("id"),
                        rs.getString("property_code"),
                        rs.getString("property_name"),
                        rs.getString("address"),
                        rs.getString("type"),
                        rs.getDouble("monthly_rent"),
                        rs.getString("status"),
                        rs.getString("tenant_name") == null ? "-" : rs.getString("tenant_name")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean addProperty(Property p, int landlordId) {
        String sql = "INSERT INTO properties(property_code, property_name, address, type, monthly_rent, status, landlord_id, tenant_id) VALUES(?,?,?,?,?,?,?,NULL)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getPropertyCode());
            ps.setString(2, p.getPropertyName());
            ps.setString(3, p.getAddress());
            ps.setString(4, p.getType());
            ps.setDouble(5, p.getMonthlyRent());
            ps.setString(6, p.getStatus());
            ps.setInt(7, landlordId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateProperty(Property p) {
        String sql = "UPDATE properties SET property_code=?, property_name=?, address=?, type=?, monthly_rent=?, status=? WHERE id=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getPropertyCode());
            ps.setString(2, p.getPropertyName());
            ps.setString(3, p.getAddress());
            ps.setString(4, p.getType());
            ps.setDouble(5, p.getMonthlyRent());
            ps.setString(6, p.getStatus());
            ps.setInt(7, p.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteProperty(int propertyId) {
        String sql = "DELETE FROM properties WHERE id=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, propertyId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Property getPropertyById(int propertyId) {
        String sql = "SELECT * FROM properties WHERE id=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, propertyId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Property p = new Property();
                p.setId(rs.getInt("id"));
                p.setPropertyCode(rs.getString("property_code"));
                p.setPropertyName(rs.getString("property_name"));
                p.setAddress(rs.getString("address"));
                p.setType(rs.getString("type"));
                p.setMonthlyRent(rs.getDouble("monthly_rent"));
                p.setStatus(rs.getString("status"));
                return p;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}