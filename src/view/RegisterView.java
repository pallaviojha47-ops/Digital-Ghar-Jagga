package view;

import controller.AppController;
import controller.AuthController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import model.User;

public class RegisterView extends StackPane {
    public RegisterView(AppController appController) {
        AuthController authController = new AuthController();
        getStyleClass().add("auth-root");

        VBox card = new VBox(18);
        card.setMaxWidth(840);
        card.setPadding(new Insets(38));
        card.getStyleClass().add("auth-card");

        Label icon = new Label("🏢");
        icon.getStyleClass().add("auth-icon");
        StackPane iconWrap = new StackPane(icon);
        iconWrap.getStyleClass().add("icon-wrap-green");
        iconWrap.setPrefSize(80, 80);

        Label title = new Label("Create Account");
        title.getStyleClass().add("auth-title");
        Label subtitle = new Label("Join Digital Ghar-Jagga today");
        subtitle.getStyleClass().add("auth-subtitle");
        VBox heading = new VBox(8, iconWrap, title, subtitle);
        heading.setAlignment(Pos.CENTER);

        Label roleLbl = new Label("Register as");
        roleLbl.getStyleClass().add("field-label");
        ToggleGroup roleGroup = new ToggleGroup();
        ToggleButton adminBtn = new ToggleButton("Landlord/Admin");
        ToggleButton tenantBtn = new ToggleButton("Tenant/User");
        adminBtn.setToggleGroup(roleGroup);
        tenantBtn.setToggleGroup(roleGroup);
        adminBtn.setSelected(true);
        adminBtn.getStyleClass().add("role-toggle");
        tenantBtn.getStyleClass().add("role-toggle");
        HBox roleBox = new HBox(20, adminBtn, tenantBtn);
        HBox.setHgrow(adminBtn, Priority.ALWAYS);
        HBox.setHgrow(tenantBtn, Priority.ALWAYS);
        adminBtn.setMaxWidth(Double.MAX_VALUE);
        tenantBtn.setMaxWidth(Double.MAX_VALUE);

        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(16);

        TextField fullName = field("Full Name");
        TextField email = field("Email");
        TextField phone = field("Phone Number");
        TextField username = field("Username");
        PasswordField password = new PasswordField();
        password.getStyleClass().add("text-field-modern");
        PasswordField confirm = new PasswordField();
        confirm.getStyleClass().add("text-field-modern");
        TextField address = field("Address");

        grid.add(label("Full Name"), 0, 0); grid.add(fullName, 0, 1);
        grid.add(label("Email"), 1, 0); grid.add(email, 1, 1);
        grid.add(label("Phone Number"), 0, 2); grid.add(phone, 0, 3);
        grid.add(label("Username"), 1, 2); grid.add(username, 1, 3);
        grid.add(label("Password"), 0, 4); grid.add(password, 0, 5);
        grid.add(label("Confirm Password"), 1, 4); grid.add(confirm, 1, 5);
        grid.add(label("Address"), 0, 6); grid.add(address, 0, 7, 2, 1);

        ColumnConstraints c1 = new ColumnConstraints();
        c1.setPercentWidth(50);
        ColumnConstraints c2 = new ColumnConstraints();
        c2.setPercentWidth(50);
        grid.getColumnConstraints().addAll(c1, c2);

        Button registerBtn = new Button("Register");
        registerBtn.getStyleClass().addAll("success-button", "full-button");
        Hyperlink loginLink = new Hyperlink("Already have an account? Login");
        loginLink.getStyleClass().add("link-btn");
        Label message = new Label();
        message.getStyleClass().add("error-label");

        registerBtn.setOnAction(e -> {
            if (!password.getText().equals(confirm.getText())) {
                message.setText("Passwords do not match.");
                return;
            }
            User user = new User();
            user.setFullName(fullName.getText().trim());
            user.setEmail(email.getText().trim());
            user.setPhone(phone.getText().trim());
            user.setUsername(username.getText().trim());
            user.setPassword(password.getText().trim());
            user.setAddress(address.getText().trim());
            user.setRole(adminBtn.isSelected() ? "ADMIN" : "TENANT");

            if (authController.register(user)) {
                appController.showLogin();
            } else {
                message.setText("Registration failed. Username or email may already exist.");
            }
        });

        loginLink.setOnAction(e -> appController.showLogin());

        card.getChildren().addAll(heading, roleLbl, roleBox, grid, message, registerBtn, loginLink);
        getChildren().add(card);
    }

    private TextField field(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.getStyleClass().add("text-field-modern");
        return tf;
    }

    private Label label(String text) {
        Label l = new Label(text);
        l.getStyleClass().add("field-label");
        return l;
    }
}
