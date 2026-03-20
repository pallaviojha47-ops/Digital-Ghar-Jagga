package controller;

import dao.DashboardDAO;
import model.DashboardStats;
import model.Payment;

import java.util.List;

public class DashboardController {
    private final DashboardDAO dao = new DashboardDAO();

    public DashboardStats getLandlordStats(int landlordId) {
        return dao.getLandlordStats(landlordId);
    }

    public List<Payment> getPendingPaymentsForLandlord(int landlordId) {
        return dao.getPendingPaymentsForLandlord(landlordId);
    }
}
