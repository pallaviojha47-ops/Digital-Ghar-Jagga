package dao;

import config.DBUtil;
import model.Tenant;
import model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TenantDAO {

    public List<Tenant> getAllByLandlord(int landlordId) {
        List<Tenant> list = new ArrayList<>();
        String sql = "SELECT u.id, u.full_name, u.email, u.phone, p.property_name, p.monthly_rent, p.status " +
                "FROM properties p JOIN users u ON p.tenant_id = u.id WHERE p.landlord_id=?";
        try (Connection con = DBUtil.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, landlordId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Tenant(
                        rs.getInt("id"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("property_name"),
                        rs.getDouble("monthly_rent"),
                        "OCCUPIED".equalsIgnoreCase(rs.getString("status")) ? "Active" : "Inactive"
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean addTenant(User tenant) {
        String sql = "INSERT INTO users(full_name,email,phone,username,password,address,role) VALUES(?,?,?,?,?,?,?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, tenant.getFullName());
            ps.setString(2, tenant.getEmail());
            ps.setString(3, tenant.getPhone());
            ps.setString(4, tenant.getUsername());
            ps.setString(5, tenant.getPassword());
            ps.setString(6, tenant.getAddress());
            ps.setString(7, "TENANT");
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateTenant(User tenant) {
        String sql = "UPDATE users SET full_name=?, email=?, phone=?, username=?, address=? WHERE id=? AND role='TENANT'";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, tenant.getFullName());
            ps.setString(2, tenant.getEmail());
            ps.setString(3, tenant.getPhone());
            ps.setString(4, tenant.getUsername());
            ps.setString(5, tenant.getAddress());
            ps.setInt(6, tenant.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteTenant(int tenantId) {
        String clearProperty = "UPDATE properties SET tenant_id=NULL, status='VACANT' WHERE tenant_id=?";
        String deleteUser = "DELETE FROM users WHERE id=? AND role='TENANT'";

        try (Connection con = DBUtil.getConnection()) {
            con.setAutoCommit(false);

            try (PreparedStatement ps1 = con.prepareStatement(clearProperty);
                 PreparedStatement ps2 = con.prepareStatement(deleteUser)) {

                ps1.setInt(1, tenantId);
                ps1.executeUpdate();

                ps2.setInt(1, tenantId);
                int deleted = ps2.executeUpdate();

                con.commit();
                return deleted > 0;
            } catch (SQLException e) {
                con.rollback();
                e.printStackTrace();
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public User getTenantById(int tenantId) {
        String sql = "SELECT * FROM users WHERE id=? AND role='TENANT'";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, tenantId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setFullName(rs.getString("full_name"));
                u.setEmail(rs.getString("email"));
                u.setPhone(rs.getString("phone"));
                u.setUsername(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                u.setAddress(rs.getString("address"));
                u.setRole(rs.getString("role"));
                return u;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}