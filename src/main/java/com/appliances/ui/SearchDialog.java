package com.appliances.ui;

import com.appliances.model.Appliance;
import com.appliances.service.ApplianceService;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.List;

/**
 * Діалогове вікно для пошуку приладів за діапазоном потужності.
 */
public class SearchDialog {

    private final ApplianceService service;
    private final TableView<Appliance> tableView;

    public SearchDialog(ApplianceService service, TableView<Appliance> tableView) {
        this.service = service;
        this.tableView = tableView;
    }

    public void show() {
        Stage dialog = new Stage();
        dialog.setTitle("Пошук за діапазоном потужності");
        dialog.initModality(Modality.APPLICATION_MODAL);

        TextField tfMin = new TextField();
        tfMin.setPromptText("напр. 100");

        TextField tfMax = new TextField();
        tfMax.setPromptText("напр. 2000");

        Label lblError  = new Label();
        lblError.setStyle("-fx-text-fill: red;");

        Button btnSearch = new Button("Знайти");
        Button btnReset  = new Button("Показати всі");
        Button btnClose  = new Button("Закрити");
        btnClose.getStyleClass().add("button-cancel");

        btnSearch.setOnAction(e -> {
            try {
                int min = Integer.parseInt(tfMin.getText().trim());
                int max = Integer.parseInt(tfMax.getText().trim());

                if (min > max) {
                    lblError.setText("Мінімум не може бути більшим за максимум!");
                    return;
                }

                List<Appliance> result = service.findByPowerRange(min, max);
                tableView.setItems(FXCollections.observableArrayList(result));

                if (result.isEmpty()) {
                    lblError.setText("Приладів у діапазоні [" + min + " - " + max + " Вт] не знайдено.");
                } else {
                    lblError.setText("Знайдено: " + result.size() + " прилад(и/ів).");
                    lblError.setStyle("-fx-text-fill: green;");
                    dialog.close();
                }
            } catch (NumberFormatException ex) {
                lblError.setText("Введіть коректні числа!");
            }
        });

        btnReset.setOnAction(e -> {
            tableView.setItems(
                    FXCollections.observableArrayList(service.getAllAppliances()));
            dialog.close();
        });

        btnClose.setOnAction(e -> dialog.close());

        // Layout
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));

        grid.add(new Label("Мінімальна потужність (Вт):"), 0, 0);
        grid.add(tfMin,                                     1, 0);
        grid.add(new Label("Максимальна потужність (Вт):"), 0, 1);
        grid.add(tfMax,                                     1, 1);
        grid.add(lblError,                                  0, 2, 2, 1);

        HBox buttons = new HBox(10, btnSearch, btnReset, btnClose);
        grid.add(buttons,                                   0, 3, 2, 1);

        Scene scene = new Scene(grid, 400, 200);
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        dialog.setScene(scene);
        dialog.showAndWait();
    }
}
