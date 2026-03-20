package view;

import controller.AppController;
import controller.ReceiptController;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import model.Receipt;

public class ReceiptManagementView extends BaseView {
    public ReceiptManagementView(AppController appController) {
        ReceiptController controller = new ReceiptController();
        HBox header = sectionHeader("Receipt Management", "View and download payment receipts");
        FlowPane flow = new FlowPane();
        flow.setHgap(20);
        flow.setVgap(20);
        flow.setPadding(new Insets(12, 0, 0, 0));

        for (Receipt r : controller.getReceiptsByLandlord(appController.getCurrentUser().getId())) {
            VBox card = new VBox(10);
            card.getStyleClass().add("receipt-card");
            card.setPrefWidth(360);
            Label no = new Label(r.getReceiptNo());
            no.getStyleClass().add("receipt-no");
            Label date = new Label(r.getDate());
            Label tenant = new Label("Tenant: " + r.getTenantName());
            Label property = new Label("Property: " + r.getPropertyName());
            Label amount = new Label("Amount: Rs. " + String.format("%,.0f", r.getAmount()));
            Label period = new Label("Period: " + r.getPeriod());
            Button view = new Button("View");
            Button download = new Button("Download");
            view.getStyleClass().add("secondary-button");
            download.getStyleClass().add("success-button");
            HBox actions = new HBox(12, view, download);
            card.getChildren().addAll(no, date, tenant, property, amount, period, actions);
            flow.getChildren().add(card);
        }
        getChildren().addAll(header, flow);
    }
}
