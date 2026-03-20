package view;

import controller.AppController;
import controller.TenantController;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import model.Tenant;
import model.User;

public class TenantManagementView extends BaseView {

    private final ObservableList<Tenant> tenantList = FXCollections.observableArrayList();
    private final TenantController controller = new TenantController();
    private final TableView<Tenant> table = new TableView<>();

    public TenantManagementView(AppController appController) {
        HBox header = sectionHeader("Tenant Management", "Manage all your tenants in one place");
        Button addTenant = new Button("+ Add Tenant");
        addTenant.getStyleClass().add("primary-button");
        header.getChildren().add(addTenant);

        TextField search = new TextField();
        search.setPromptText("Search tenants by name, email, or property...");
        search.getStyleClass().add("text-field-modern");

        table.getStyleClass().add("modern-table");
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        table.getColumns().add(col("NAME", "name"));
        table.getColumns().add(col("EMAIL", "email"));
        table.getColumns().add(col("PHONE", "phone"));
        table.getColumns().add(col("PROPERTY", "property"));
        table.getColumns().add(col("RENT", "rent"));
        table.getColumns().add(col("STATUS", "status"));

        TableColumn<Tenant, String> actionCol = new TableColumn<>("ACTIONS");
        actionCol.setCellValueFactory(data -> new SimpleStringProperty(""));
        actionCol.setCellFactory(param -> new TableCell<>() {
            private final Button editBtn = new Button("Edit");
            private final Button deleteBtn = new Button("Delete");
            private final HBox box = new HBox(10, editBtn, deleteBtn);

            {
                editBtn.getStyleClass().add("primary-button");
                deleteBtn.getStyleClass().add("danger-menu");

                editBtn.setOnAction(e -> {
                    Tenant tenant = getTableView().getItems().get(getIndex());
                    showTenantForm(appController, tenant.getId());
                });

                deleteBtn.setOnAction(e -> {
                    Tenant tenant = getTableView().getItems().get(getIndex());
                    Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Delete tenant " + tenant.getName() + "?",
                            ButtonType.YES, ButtonType.NO);
                    alert.showAndWait().ifPresent(btn -> {
                        if (btn == ButtonType.YES) {
                            controller.deleteTenant(tenant.getId());
                            loadTenants(appController);
                        }
                    });
                });
            }

            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : box);
            }
        });

        table.getColumns().add(actionCol);

        loadTenants(appController);

        addTenant.setOnAction(e -> showTenantForm(appController, -1));

        VBox wrap = new VBox(18, header, search, table);
        wrap.setPadding(new Insets(10));
        VBox.setVgrow(table, Priority.ALWAYS);
        getChildren().add(wrap);
    }

    private void loadTenants(AppController appController) {
        tenantList.setAll(controller.getTenantsByLandlord(appController.getCurrentUser().getId()));
        table.setItems(tenantList);
    }

    private void showTenantForm(AppController appController, int tenantId) {
        Stage stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle(tenantId == -1 ? "Add Tenant" : "Update Tenant");

        VBox root = new VBox(12);
        root.setPadding(new Insets(20));

        TextField fullName = new TextField();
        TextField email = new TextField();
        TextField phone = new TextField();
        TextField username = new TextField();
        PasswordField password = new PasswordField();
        TextField address = new TextField();

        fullName.setPromptText("Full Name");
        email.setPromptText("Email");
        phone.setPromptText("Phone");
        username.setPromptText("Username");
        password.setPromptText("Password");
        address.setPromptText("Address");

        if (tenantId != -1) {
            User existing = controller.getTenantById(tenantId);
            if (existing != null) {
                fullName.setText(existing.getFullName());
                email.setText(existing.getEmail());
                phone.setText(existing.getPhone());
                username.setText(existing.getUsername());
                password.setText(existing.getPassword());
                address.setText(existing.getAddress());
            }
        }

        Button save = new Button("Save");
        save.getStyleClass().add("success-button");

        save.setOnAction(e -> {
            User u = new User();
            u.setId(tenantId);
            u.setFullName(fullName.getText());
            u.setEmail(email.getText());
            u.setPhone(phone.getText());
            u.setUsername(username.getText());
            u.setPassword(password.getText());
            u.setAddress(address.getText());
            u.setRole("TENANT");

            boolean ok;
            if (tenantId == -1) {
                ok = controller.addTenant(u);
            } else {
                ok = controller.updateTenant(u);
            }

            if (ok) {
                loadTenants(appController);
                stage.close();
            }
        });

        root.getChildren().addAll(
                new Label("Full Name"), fullName,
                new Label("Email"), email,
                new Label("Phone"), phone,
                new Label("Username"), username,
                new Label("Password"), password,
                new Label("Address"), address,
                save
        );

        Scene scene = new Scene(root, 400, 500);
        scene.getStylesheets().add(getClass().getResource("/application/application.css").toExternalForm());
        stage.setScene(scene);
        stage.showAndWait();
    }

    private TableColumn<Tenant, ?> col(String title, String prop) {
        TableColumn<Tenant, Object> col = new TableColumn<>(title);
        col.setCellValueFactory(new PropertyValueFactory<>(prop));
        return col;
    }
}