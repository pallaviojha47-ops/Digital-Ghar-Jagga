package controller;

import dao.PropertyDAO;
import model.Property;

import java.util.List;

public class PropertyController {
    private final PropertyDAO dao = new PropertyDAO();

    public List<Property> getPropertiesByLandlord(int landlordId) {
        return dao.getAllByLandlord(landlordId);
    }

    public boolean addProperty(Property property, int landlordId) {
        return dao.addProperty(property, landlordId);
    }

    public boolean updateProperty(Property property) {
        return dao.updateProperty(property);
    }

    public boolean deleteProperty(int propertyId) {
        return dao.deleteProperty(propertyId);
    }

    public Property getPropertyById(int propertyId) {
        return dao.getPropertyById(propertyId);
    }
}