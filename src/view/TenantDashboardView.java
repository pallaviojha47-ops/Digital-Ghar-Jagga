package view;

import controller.AppController;
import controller.PaymentController;
import controller.ReceiptController;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import model.Payment;
import model.Receipt;

import java.util.List;

public class TenantDashboardView extends BaseView {
    public TenantDashboardView(AppController appController) {
        PaymentController paymentController = new PaymentController();
        ReceiptController receiptController = new ReceiptController();

        List<Payment> payments = paymentController.getPaymentsByTenant(appController.getCurrentUser().getId());
        List<Receipt> receipts = receiptController.getReceiptsByTenant(appController.getCurrentUser().getId());

        VBox alertBox = new VBox(6);
        alertBox.getStyleClass().add("alert-box");
        Label a1 = new Label("Rent Payment Due");
        a1.getStyleClass().add("alert-title");
        Label a2 = new Label("Your rent payment is due soon. Please make the payment on time.");
        a2.getStyleClass().add("alert-text");
        alertBox.getChildren().addAll(a1, a2);

        GridPane stats = new GridPane();
        stats.setHgap(18);
        stats.add(simpleStat("Current Due", "Rs. 15,000", "Due soon"), 0, 0);
        stats.add(simpleStat("Total Paid", "Rs. 45,000", "Last 3 months"), 1, 0);
        stats.add(simpleStat("Receipts", String.valueOf(receipts.size()), "Available to download"), 2, 0);

        TableView<Payment> history = new TableView<>();
        history.getStyleClass().add("modern-table");
        history.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);
        history.getColumns().add(col("PERIOD", "dueDate"));
        history.getColumns().add(col("AMOUNT", "amount"));
        history.getColumns().add(col("DATE", "paidDate"));
        history.getColumns().add(col("STATUS", "status"));
        history.getItems().addAll(payments);

        VBox historyCard = new VBox(16, titleLabel("Payment History"), history);
        historyCard.getStyleClass().add("content-card");

        VBox receiptCards = new VBox(16, titleLabel("My Receipts"));
        receiptCards.getStyleClass().add("content-card");
        for (Receipt r : receipts) {
            VBox card = new VBox(8);
            card.getStyleClass().add("receipt-mini-card");
            Label n = new Label(r.getReceiptNo());
            n.getStyleClass().add("receipt-no");
            Label p = new Label(r.getPeriod());
            Label a = new Label("Rs. " + String.format("%,.0f", r.getAmount()));
            a.getStyleClass().add("receipt-amount");
            receiptCards.getChildren().addAll(card);
            card.getChildren().addAll(n, p, a);
        }

        getChildren().addAll(alertBox, stats, historyCard, receiptCards);
    }

    private VBox simpleStat(String title, String value, String meta) {
        VBox box = new VBox(10);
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

    private Label titleLabel(String text) {
        Label l = new Label(text);
        l.getStyleClass().add("card-title");
        return l;
    }

    private TableColumn<Payment, ?> col(String title, String prop) {
        TableColumn<Payment, Object> col = new TableColumn<>(title);
        col.setCellValueFactory(new PropertyValueFactory<>(prop));
        return col;
    }
}
