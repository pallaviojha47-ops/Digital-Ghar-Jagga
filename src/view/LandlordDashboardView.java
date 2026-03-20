package view;

import controller.AppController;
import controller.DashboardController;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import model.DashboardStats;
import model.Payment;

public class LandlordDashboardView extends BaseView {
    public LandlordDashboardView(AppController appController) {
        DashboardController controller = new DashboardController();
        DashboardStats stats = controller.getLandlordStats(appController.getCurrentUser().getId());

        GridPane cards = new GridPane();
        cards.setHgap(18);
        cards.setVgap(18);

        cards.add(statCard("Total Properties", String.valueOf(stats.getTotalProperties()), "+2 this month"), 0, 0);
        cards.add(statCard("Total Tenants", String.valueOf(stats.getTotalTenants()), "+5 this month"), 1, 0);
        cards.add(statCard("Vacant Properties", String.valueOf(stats.getVacantProperties()), "Need attention"), 2, 0);
        cards.add(statCard("Occupied Properties", String.valueOf(stats.getOccupiedProperties()), "75% occupancy"), 3, 0);

        VBox alertBox = new VBox(6);
        alertBox.getStyleClass().add("alert-box");
        Label a1 = new Label("Rent Due Alerts");
        a1.getStyleClass().add("alert-title");
        Label a2 = new Label("You have pending rent payments due this month. Please follow up with tenants.");
        a2.getStyleClass().add("alert-text");
        alertBox.getChildren().addAll(a1, a2);

        TableView<Payment> paymentTable = new TableView<>();
        paymentTable.getStyleClass().add("modern-table");
        paymentTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);
        paymentTable.getColumns().add(column("TENANT", "tenantName"));
        paymentTable.getColumns().add(column("PROPERTY", "propertyName"));
        paymentTable.getColumns().add(column("AMOUNT", "amount"));
        paymentTable.getColumns().add(column("DUE DATE", "dueDate"));
        paymentTable.getColumns().add(column("STATUS", "status"));
        paymentTable.getItems().addAll(controller.getPendingPaymentsForLandlord(appController.getCurrentUser().getId()));

        VBox tableWrap = cardWrap("Pending Rent Payments", paymentTable);
        getChildren().addAll(cards, alertBox, tableWrap);
        setPadding(new Insets(24));
    }

    private VBox statCard(String title, String value, String meta) {
        VBox box = new VBox(12);
        box.getStyleClass().add("stat-card");
        Label t = new Label(title);
        t.getStyleClass().add("stat-title");
        Label v = new Label(value);
        v.getStyleClass().add("stat-value");
        Label m = new Label(meta);
        m.getStyleClass().add("stat-meta");
        box.getChildren().addAll(t, v, m);
        return box;
    }

    private VBox cardWrap(String title, TableView<Payment> table) {
        VBox wrap = new VBox(16);
        wrap.getStyleClass().add("content-card");
        Label lbl = new Label(title);
        lbl.getStyleClass().add("card-title");
        wrap.getChildren().addAll(lbl, table);
        return wrap;
    }

    private TableColumn<Payment, ?> column(String title, String property) {
        TableColumn<Payment, Object> col = new TableColumn<>(title);
        col.setCellValueFactory(new PropertyValueFactory<>(property));
        return col;
    }
}
