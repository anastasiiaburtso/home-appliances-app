package com.appliances.ui;

import com.appliances.model.*;
import com.appliances.service.ApplianceService;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * Діалогове вікно для редагування існуючого електроприладу.
 */
public class EditApplianceDialog {

    private final ApplianceService service;
    private final TableView<Appliance> tableView;
    private final Appliance appliance;

    public EditApplianceDialog(ApplianceService service,
                               TableView<Appliance> tableView,
                               Appliance appliance) {
        this.service = service;
        this.tableView = tableView;
        this.appliance = appliance;
    }

    public void show() {
        Stage dialog = new Stage();
        dialog.setTitle("Редагувати прилад: " + appliance.getName());
        dialog.initModality(Modality.APPLICATION_MODAL);

        //  Поля вводу заповнені поточними значеннями
        TextField tfName = new TextField(appliance.getName());
        TextField tfPower = new TextField(String.valueOf(appliance.getPower()));

        Label lblType = new Label("Тип: " + appliance.getType());
        lblType.setStyle("-fx-font-weight: bold;");

        TextField tfExtra = new TextField(getExtraValue());
        Label lblExtra = new Label(getExtraLabel());

        Label lblError = new Label();
        lblError.setStyle("-fx-text-fill: red;");

        Button btnSave   = new Button("Зберегти");
        Button btnCancel = new Button("Скасувати");
        btnCancel.getStyleClass().add("button-cancel");

        btnSave.setOnAction(e -> {
            try {
                String name  = tfName.getText().trim();
                int power    = Integer.parseInt(tfPower.getText().trim());
                String extra = tfExtra.getText().trim().replace(',', '.');

                if (name.isEmpty() || extra.isEmpty()) {
                    lblError.setText("Заповніть усі поля!");
                    return;
                }

                // Оновлюємо поля приладу
                appliance.setName(name);
                appliance.setPower(power);
                updateExtraParam(extra);

                service.updateAppliance(appliance);
                tableView.getItems().setAll(service.getAllAppliances());
                dialog.close();

            } catch (NumberFormatException ex) {
                lblError.setText("Перевірте правильність введених чисел!");
            }
        });

        btnCancel.setOnAction(e -> dialog.close());

        // Layout
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));

        grid.add(lblType,                   0, 0, 2, 1);
        grid.add(new Label("Назва:"),       0, 1);
        grid.add(tfName,                    1, 1);
        grid.add(new Label("Потужність:"),  0, 2);
        grid.add(tfPower,                   1, 2);
        grid.add(lblExtra,                  0, 3);
        grid.add(tfExtra,                   1, 3);
        grid.add(lblError,                  0, 4, 2, 1);

        HBox buttons = new HBox(10, btnSave, btnCancel);
        grid.add(buttons,                   0, 5, 2, 1);

        Scene scene = new Scene(grid, 380, 260);
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        dialog.setScene(scene);
        dialog.showAndWait();
    }

    // Допоміжні методи

    private String getExtraLabel() {
        return switch (appliance.getType()) {
            case "Холодильник"    -> "Температура (°C):";
            case "Лампа"         -> "Яскравість (%):";
            case "Чайник"        -> "Об'єм (л):";
            case "Пральна машина" -> "Завантаження (кг):";
            default -> "Параметр:";
        };
    }

    private String getExtraValue() {
        return switch (appliance) {
            case Fridge f         -> String.valueOf(f.getTemperature());
            case Lamp l           -> String.valueOf(l.getBrightness());
            case Kettle k         -> String.valueOf(k.getVolume());
            case WashingMachine w -> String.valueOf(w.getMaxLoad());
            default -> "";
        };
    }

    private void updateExtraParam(String extra) {
        switch (appliance) {
            case Fridge f         -> f.setTemperature(Integer.parseInt(extra));
            case Lamp l           -> l.setBrightness(Integer.parseInt(extra));
            case Kettle k         -> k.setVolume(Double.parseDouble(extra));
            case WashingMachine w -> w.setMaxLoad(Integer.parseInt(extra));
            default -> {}
        }
    }
}
