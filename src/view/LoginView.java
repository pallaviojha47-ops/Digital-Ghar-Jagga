package view;

import controller.AppController;
import controller.AuthController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import model.User;

public class LoginView extends StackPane {
    public LoginView(AppController appController) {
        AuthController authController = new AuthController();

        getStyleClass().add("auth-root");

        VBox card = new VBox(18);
        card.setMaxWidth(560);
        card.setPadding(new Insets(38));
        card.getStyleClass().add("auth-card");

        Label icon = new Label("🏢");
        icon.getStyleClass().add("auth-icon");
        StackPane iconWrap = new StackPane(icon);
        iconWrap.getStyleClass().add("icon-wrap-blue");
        iconWrap.setPrefSize(80, 80);
        iconWrap.setMaxSize(80, 80);

        Label title = new Label("Digital Ghar-Jagga");
        title.getStyleClass().add("auth-title");
        Label subtitle = new Label("House and Rent Management System");
        subtitle.getStyleClass().add("auth-subtitle");

        VBox heading = new VBox(8, iconWrap, title, subtitle);
        heading.setAlignment(Pos.CENTER);

        Label userLbl = new Label("Email / Username");
        userLbl.getStyleClass().add("field-label");
        TextField userField = new TextField();
        userField.setPromptText("Enter your email or username");
        userField.getStyleClass().add("text-field-modern");

        Label passLbl = new Label("Password");
        passLbl.getStyleClass().add("field-label");
        PasswordField passField = new PasswordField();
        passField.setPromptText("Enter your password");
        passField.getStyleClass().add("text-field-modern");

        Label roleLbl = new Label("Login as");
        roleLbl.getStyleClass().add("field-label");
        ToggleGroup roleGroup = new ToggleGroup();
        RadioButton admin = new RadioButton("Landlord/Admin");
        RadioButton tenant = new RadioButton("Tenant/User");
        admin.setToggleGroup(roleGroup);
        tenant.setToggleGroup(roleGroup);
        admin.setSelected(true);
        HBox roles = new HBox(40, admin, tenant);

        Button loginBtn = new Button("Login");
        loginBtn.getStyleClass().addAll("primary-button", "full-button");
        Button createBtn = new Button("Create Account");
        createBtn.getStyleClass().addAll("success-button", "full-button");
        Hyperlink forgot = new Hyperlink("Forgot Password?");
        forgot.getStyleClass().add("link-btn");

        Label message = new Label();
        message.getStyleClass().add("error-label");

        loginBtn.setOnAction(e -> {
            String role = admin.isSelected() ? "ADMIN" : "TENANT";
            User user = authController.login(userField.getText().trim(), passField.getText().trim(), role);
            if (user != null) {
                appController.setCurrentUser(user);
                appController.showDashboard();
            } else {
                message.setText("Invalid credentials.");
            }
        });

        createBtn.setOnAction(e -> appController.showRegister());

        card.getChildren().addAll(
                heading,
                userLbl, userField,
                passLbl, passField,
                roleLbl, roles,
                message,
                loginBtn,
                createBtn,
                forgot
        );
        card.setAlignment(Pos.CENTER_LEFT);

        getChildren().add(card);
    }
}
