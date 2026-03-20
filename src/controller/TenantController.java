package controller;

import dao.TenantDAO;
import model.Tenant;
import model.User;

import java.util.List;

public class TenantController {
    private final TenantDAO dao = new TenantDAO();

    public List<Tenant> getTenantsByLandlord(int landlordId) {
        return dao.getAllByLandlord(landlordId);
    }

    public boolean addTenant(User tenant) {
        return dao.addTenant(tenant);
    }

    public boolean updateTenant(User tenant) {
        return dao.updateTenant(tenant);
    }

    public boolean deleteTenant(int tenantId) {
        return dao.deleteTenant(tenantId);
    }

    public User getTenantById(int tenantId) {
        return dao.getTenantById(tenantId);
    }
}