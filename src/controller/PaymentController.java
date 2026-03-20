package controller;

import dao.PaymentDAO;
import model.Payment;

import java.sql.Date;
import java.util.List;

public class PaymentController {
    private final PaymentDAO dao = new PaymentDAO();

    public List<Payment> getPaymentsByLandlord(int landlordId) {
        return dao.getAllByLandlord(landlordId);
    }

    public List<Payment> getPaymentsByTenant(int tenantId) {
        return dao.getAllByTenant(tenantId);
    }

    public boolean addPayment(int tenantId, int propertyId, double amount, Date dueDate) {
        return dao.addPayment(tenantId, propertyId, amount, dueDate);
    }

    public boolean markAsPaid(int paymentId, Date paidDate) {
        return dao.markAsPaid(paymentId, paidDate);
    }
}