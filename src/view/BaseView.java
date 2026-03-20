package view;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public abstract class BaseView extends VBox {
    public BaseView() {
        setSpacing(20);
        setPadding(new Insets(24));
        getStyleClass().add("content-root");
    }

    protected HBox sectionHeader(String title, String subtitle) {
        VBox text = new VBox(4);
        Label titleLbl = new Label(title);
        titleLbl.getStyleClass().add("page-title");
        Label subLbl = new Label(subtitle);
        subLbl.getStyleClass().add("page-subtitle");
        text.getChildren().addAll(titleLbl, subLbl);
        HBox box = new HBox(text, new Region());
        return box;
    }
}
