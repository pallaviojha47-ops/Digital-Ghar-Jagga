package controller;

import dao.ReceiptDAO;
import model.Receipt;

import java.util.List;

public class ReceiptController {
    private final ReceiptDAO dao = new ReceiptDAO();

    public List<Receipt> getReceiptsByLandlord(int landlordId) {
        return dao.getAllByLandlord(landlordId);
    }

    public List<Receipt> getReceiptsByTenant(int tenantId) {
        return dao.getAllByTenant(tenantId);
    }
}
