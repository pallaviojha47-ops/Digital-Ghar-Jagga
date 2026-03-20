package view;

import controller.AppController;
import controller.PropertyController;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import model.Property;

public class PropertyManagementView extends BaseView {

    private final PropertyController controller = new PropertyController();
    private final FlowPane cards = new FlowPane();

    public PropertyManagementView(AppController appController) {
        HBox header = sectionHeader("Property Management", "Manage all your properties in one place");
        Button addProperty = new Button("+ Add Property");
        addProperty.getStyleClass().add("primary-button");
        header.getChildren().add(addProperty);

        TextField search = new TextField();
        search.setPromptText("Search properties by name or address...");
        search.getStyleClass().add("text-field-modern");

        cards.setHgap(20);
        cards.setVgap(20);
        cards.setPadding(new Insets(8, 0, 0, 0));

        loadProperties(appController);

        addProperty.setOnAction(e -> showPropertyForm(appController, -1));

        getChildren().addAll(header, search, cards);
    }

    private void loadProperties(AppController appController) {
        cards.getChildren().clear();

        for (Property p : controller.getPropertiesByLandlord(appController.getCurrentUser().getId())) {
            VBox card = new VBox(12);
            card.getStyleClass().add("property-card");
            card.setPrefWidth(380);

            Label n = new Label(p.getPropertyName());
            n.getStyleClass().add("property-title");

            Label a = new Label(p.getAddress());
            Label s = new Label(p.getStatus());
            s.getStyleClass().add("status-pill");

            HBox top = new HBox(n, new Region(), s);
            HBox.setHgrow(top.getChildren().get(1), Priority.ALWAYS);

            Label type = new Label("Type: " + p.getType());
            Label rent = new Label("Rent: Rs. " + String.format("%,.0f", p.getMonthlyRent()) + "/month");
            Label tenant = new Label("Tenant: " + p.getTenantName());

            Button edit = new Button("Edit");
            Button delete = new Button("Delete");
            edit.getStyleClass().add("primary-button");
            delete.getStyleClass().add("danger-menu");

            edit.setOnAction(e -> showPropertyForm(appController, p.getId()));

            delete.setOnAction(e -> {
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Delete property " + p.getPropertyName() + "?",
                        ButtonType.YES, ButtonType.NO);
                alert.showAndWait().ifPresent(btn -> {
                    if (btn == ButtonType.YES) {
                        controller.deleteProperty(p.getId());
                        loadProperties(appController);
                    }
                });
            });

            HBox actions = new HBox(10, edit, delete);

            card.getChildren().addAll(top, a, type, rent, tenant, actions);
            cards.getChildren().add(card);
        }
    }

    private void showPropertyForm(AppController appController, int propertyId) {
        Stage stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle(propertyId == -1 ? "Add Property" : "Update Property");

        VBox root = new VBox(12);
        root.setPadding(new Insets(20));

        TextField code = new TextField();
        TextField name = new TextField();
        TextField address = new TextField();
        TextField type = new TextField();
        TextField rent = new TextField();
        ComboBox<String> status = new ComboBox<>();
        status.getItems().addAll("VACANT", "OCCUPIED");
        status.setValue("VACANT");

        if (propertyId != -1) {
            Property p = controller.getPropertyById(propertyId);
            if (p != null) {
                code.setText(p.getPropertyCode());
                name.setText(p.getPropertyName());
                address.setText(p.getAddress());
                type.setText(p.getType());
                rent.setText(String.valueOf(p.getMonthlyRent()));
                status.setValue(p.getStatus());
            }
        }

        Button save = new Button("Save");
        save.getStyleClass().add("success-button");

        save.setOnAction(e -> {
            Property p = new Property();
            p.setId(propertyId);
            p.setPropertyCode(code.getText());
            p.setPropertyName(name.getText());
            p.setAddress(address.getText());
            p.setType(type.getText());
            p.setMonthlyRent(Double.parseDouble(rent.getText()));
            p.setStatus(status.getValue());

            boolean ok;
            if (propertyId == -1) {
                ok = controller.addProperty(p, appController.getCurrentUser().getId());
            } else {
                ok = controller.updateProperty(p);
            }

            if (ok) {
                loadProperties(appController);
                stage.close();
            }
        });

        root.getChildren().addAll(
                new Label("Property Code"), code,
                new Label("Property Name"), name,
                new Label("Address"), address,
                new Label("Type"), type,
                new Label("Monthly Rent"), rent,
                new Label("Status"), status,
                save
        );

        Scene scene = new Scene(root, 420, 500);
        scene.getStylesheets().add(getClass().getResource("/application/application.css").toExternalForm());
        stage.setScene(scene);
        stage.showAndWait();
    }
}