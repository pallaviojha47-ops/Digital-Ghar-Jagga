package view;

import controller.AppController;
import controller.DashboardController;
import controller.PaymentController;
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
import model.DashboardStats;
import model.Payment;

import java.sql.Date;
import java.time.LocalDate;

public class PaymentManagementView extends BaseView {

    private final PaymentController paymentController = new PaymentController();
    private final DashboardController dashboardController = new DashboardController();
    private final ObservableList<Payment> paymentList = FXCollections.observableArrayList();
    private final TableView<Payment> table = new TableView<>();

    public PaymentManagementView(AppController appController) {
        DashboardStats stats = dashboardController.getLandlordStats(appController.getCurrentUser().getId());

        HBox header = sectionHeader("Payment Management", "Track and manage rent payments");
        Button recordBtn = new Button("+ Record Payment");
        recordBtn.getStyleClass().add("primary-button");
        header.getChildren().add(recordBtn);

        GridPane statGrid = new GridPane();
        statGrid.setHgap(18);
        statGrid.add(stat("Total Collected", "Rs. " + String.format("%,.0f", stats.getTotalCollected())), 0, 0);
        statGrid.add(stat("Pending Payments", "Rs. " + String.format("%,.0f", stats.getPendingPayments())), 1, 0);
        statGrid.add(stat("Overdue", "Rs. " + String.format("%,.0f", stats.getOverduePayments())), 2, 0);
        statGrid.add(stat("This Month", "Rs. " + String.format("%,.0f", stats.getThisMonth())), 3, 0);

        TextField search = new TextField();
        search.setPromptText("Search by tenant or property...");
        search.getStyleClass().add("text-field-modern");

        table.getStyleClass().add("modern-table");
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);
        table.getColumns().add(col("TENANT", "tenantName"));
        table.getColumns().add(col("PROPERTY", "propertyName"));
        table.getColumns().add(col("AMOUNT", "amount"));
        table.getColumns().add(col("DUE DATE", "dueDate"));
        table.getColumns().add(col("PAID DATE", "paidDate"));
        table.getColumns().add(col("STATUS", "status"));

        TableColumn<Payment, String> actionCol = new TableColumn<>("ACTIONS");
        actionCol.setCellValueFactory(data -> new SimpleStringProperty(""));
        actionCol.setCellFactory(param -> new TableCell<>() {
            private final Button markPaid = new Button("Mark Paid");

            {
                markPaid.getStyleClass().add("success-button");
                markPaid.setOnAction(e -> {
                    Payment payment = getTableView().getItems().get(getIndex());
                    if (!"PAID".equalsIgnoreCase(payment.getStatus())) {
                        paymentController.markAsPaid(payment.getId(), Date.valueOf(LocalDate.now()));
                        loadPayments(appController);
                    }
                });
            }

            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    Payment payment = getTableView().getItems().get(getIndex());
                    setGraphic("PAID".equalsIgnoreCase(payment.getStatus()) ? null : markPaid);
                }
            }
        });

        table.getColumns().add(actionCol);

        loadPayments(appController);

        recordBtn.setOnAction(e -> showRecordPaymentForm(appController));

        getChildren().addAll(header, statGrid, search, table);
    }

    private void loadPayments(AppController appController) {
        paymentList.setAll(paymentController.getPaymentsByLandlord(appController.getCurrentUser().getId()));
        table.setItems(paymentList);
    }

    private void showRecordPaymentForm(AppController appController) {
        Stage stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("Record Payment");

        VBox root = new VBox(12);
        root.setPadding(new Insets(20));

        TextField tenantIdField = new TextField();
        TextField propertyIdField = new TextField();
        TextField amountField = new TextField();
        DatePicker dueDatePicker = new DatePicker();

        tenantIdField.setPromptText("Tenant ID");
        propertyIdField.setPromptText("Property ID");
        amountField.setPromptText("Amount");

        Button save = new Button("Save");
        save.getStyleClass().add("success-button");

        save.setOnAction(e -> {
            int tenantId = Integer.parseInt(tenantIdField.getText());
            int propertyId = Integer.parseInt(propertyIdField.getText());
            double amount = Double.parseDouble(amountField.getText());
            Date dueDate = Date.valueOf(dueDatePicker.getValue());

            boolean ok = paymentController.addPayment(tenantId, propertyId, amount, dueDate);
            if (ok) {
                loadPayments(appController);
                stage.close();
            }
        });

        root.getChildren().addAll(
                new Label("Tenant ID"), tenantIdField,
                new Label("Property ID"), propertyIdField,
                new Label("Amount"), amountField,
                new Label("Due Date"), dueDatePicker,
                save
        );

        Scene scene = new Scene(root, 400, 380);
        scene.getStylesheets().add(getClass().getResource("/application/application.css").toExternalForm());
        stage.setScene(scene);
        stage.showAndWait();
    }

    private VBox stat(String title, String value) {
        VBox box = new VBox(12);
        box.getStyleClass().add("stat-card");
        Label t = new Label(title);
        t.getStyleClass().add("stat-title");
        Label v = new Label(value);
        v.getStyleClass().add("stat-value");
        box.getChildren().addAll(t, v);
        return box;
    }

    private TableColumn<Payment, ?> col(String title, String prop) {
        TableColumn<Payment, Object> col = new TableColumn<>(title);
        col.setCellValueFactory(new PropertyValueFactory<>(prop));
        return col;
    }
}