package controller;

import javafx.scene.Scene;
import javafx.stage.Stage;
import model.User;
import view.*;

public class AppController {
    private final Stage stage;
    private User currentUser;

    public AppController(Stage stage) {
        this.stage = stage;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(User currentUser) {
        this.currentUser = currentUser;
    }

    public void showLogin() {
        setScene(new LoginView(this), 1450, 900, "Digital Ghar-Jagga - Login");
    }

    public void showRegister() {
        setScene(new RegisterView(this), 1450, 900, "Digital Ghar-Jagga - Register");
    }

    public void showDashboard() {
        if (currentUser == null) {
            showLogin();
            return;
        }
        if ("ADMIN".equalsIgnoreCase(currentUser.getRole())) {
            setScene(new DashboardLayout(this, new LandlordDashboardView(this)), 1450, 900, "Digital Ghar-Jagga - Dashboard");
        } else {
            setScene(new DashboardLayout(this, new TenantDashboardView(this)), 1450, 900, "Digital Ghar-Jagga - Dashboard");
        }
    }

    public void showTenants() {
        setScene(new DashboardLayout(this, new TenantManagementView(this)), 1450, 900, "Tenant Management");
    }

    public void showProperties() {
        setScene(new DashboardLayout(this, new PropertyManagementView(this)), 1450, 900, "Property Management");
    }

    public void showPayments() {
        setScene(new DashboardLayout(this, new PaymentManagementView(this)), 1450, 900, "Payment Management");
    }

    public void showReceipts() {
        setScene(new DashboardLayout(this, new ReceiptManagementView(this)), 1450, 900, "Receipt Management");
    }

    public void logout() {
        currentUser = null;
        showLogin();
    }

    private void setScene(javafx.scene.Parent root, double width, double height, String title) {
        Scene scene = new Scene(root, width, height);
        scene.getStylesheets().add(getClass().getResource("/application/application.css").toExternalForm());
        stage.setScene(scene);
        stage.setTitle(title);
        stage.setMaximized(true);
        stage.show();
    }
}
