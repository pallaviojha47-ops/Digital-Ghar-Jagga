package view;

import controller.AppController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DashboardLayout extends BorderPane {
    public DashboardLayout(AppController appController, Parent content) {
        getStyleClass().add("dashboard-root");

        VBox sidebar = new VBox(10);
        sidebar.getStyleClass().add("sidebar");
        sidebar.setPrefWidth(240);
        sidebar.setPadding(new Insets(28, 18, 28, 18));

        Label logo = new Label("Digital Ghar-\nJagga");
        logo.getStyleClass().add("sidebar-title");
        Label role = new Label(appController.getCurrentUser().getRole().equalsIgnoreCase("ADMIN") ? "Landlord" : "Tenant");
        role.getStyleClass().add("sidebar-role");
        VBox header = new VBox(6, logo, role);

        Button dashboardBtn = menuButton("Dashboard");
        dashboardBtn.setOnAction(e -> appController.showDashboard());

        sidebar.getChildren().addAll(header, dashSpacer());
        sidebar.getChildren().add(dashboardBtn);

        if ("ADMIN".equalsIgnoreCase(appController.getCurrentUser().getRole())) {
            Button tenantsBtn = menuButton("Tenants");
            Button propertiesBtn = menuButton("Properties");
            Button paymentsBtn = menuButton("Payments");
            Button receiptsBtn = menuButton("Receipts");
            tenantsBtn.setOnAction(e -> appController.showTenants());
            propertiesBtn.setOnAction(e -> appController.showProperties());
            paymentsBtn.setOnAction(e -> appController.showPayments());
            receiptsBtn.setOnAction(e -> appController.showReceipts());
            sidebar.getChildren().addAll(tenantsBtn, propertiesBtn, paymentsBtn, receiptsBtn);
        }

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Button logoutBtn = menuButton("Logout");
        logoutBtn.getStyleClass().add("danger-menu");
        logoutBtn.setOnAction(e -> appController.logout());

        sidebar.getChildren().addAll(spacer, logoutBtn);

        HBox topbar = new HBox();
        topbar.getStyleClass().add("topbar");
        topbar.setPadding(new Insets(18, 28, 18, 28));
        topbar.setAlignment(Pos.CENTER_LEFT);
        Label welcome = new Label("Welcome, " + appController.getCurrentUser().getFullName());
        welcome.getStyleClass().add("welcome-title");
        Region grow = new Region();
        HBox.setHgrow(grow, Priority.ALWAYS);
        Label date = new Label(LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy")));
        date.getStyleClass().add("top-date");
        topbar.getChildren().addAll(welcome, grow, date);

        setLeft(sidebar);
        setTop(topbar);
        setCenter(content);
    }

    private Button menuButton(String text) {
        Button button = new Button(text);
        button.getStyleClass().add("menu-button");
        button.setMaxWidth(Double.MAX_VALUE);
        return button;
    }

    private Region dashSpacer() {
        Region r = new Region();
        r.setMinHeight(20);
        return r;
    }
}
