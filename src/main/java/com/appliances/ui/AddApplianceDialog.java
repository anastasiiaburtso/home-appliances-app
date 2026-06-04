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
import javafx.scene.control.TableView;

/**
 * Діалогове вікно для додавання нового електроприладу.
 */
public class AddApplianceDialog {

    private final ApplianceService service;
    private final TableView<com.appliances.model.Appliance> tableView;

    public AddApplianceDialog(ApplianceService service,
                              TableView<com.appliances.model.Appliance> tableView) {
        this.service = service;
        this.tableView = tableView;
    }

    public void show() {
        Stage dialog = new Stage();
        dialog.setTitle("Додати прилад");
        dialog.initModality(Modality.APPLICATION_MODAL);

        // Поля вводу
        TextField tfName  = new TextField();
        tfName.setPromptText("Назва приладу");

        TextField tfPower = new TextField();
        tfPower.setPromptText("Потужність (Вт)");

        ComboBox<String> cbType = new ComboBox<>(FXCollections.observableArrayList(
                "Холодильник", "Лампа", "Чайник", "Пральна машина"
        ));
        cbType.setPromptText("Оберіть тип");

        TextField tfExtra = new TextField();
        tfExtra.setPromptText("Додатковий параметр");

        Label lblExtra = new Label("Додатковий параметр:");

        // Змінювання підказки залежно від типу
        cbType.setOnAction(e -> {
            switch (cbType.getValue()) {
                case "Холодильник"    -> {
                    lblExtra.setText("Температура (°C, від -20 до 10):");
                    tfExtra.setPromptText("напр. -5");
                }
                case "Лампа"         -> {
                    lblExtra.setText("Яскравість (%, від 1 до 100):");
                    tfExtra.setPromptText("напр. 80");
                }
                case "Чайник"        -> {
                    lblExtra.setText("Об'єм (л, від 0.5 до 5.0):");
                    tfExtra.setPromptText("напр. 1.7");
                }
                case "Пральна машина" -> {
                    lblExtra.setText("Макс. завантаження (кг):");
                    tfExtra.setPromptText("напр. 7");
                }
            }
        });

        Button btnSave   = new Button("Зберегти");
        Button btnCancel = new Button("Скасувати");
        btnCancel.getStyleClass().add("button-cancel");

        Label lblError = new Label();
        lblError.setStyle("-fx-text-fill: red;");

        // Обробник збереження
        btnSave.setOnAction(e -> {
            try {
                String name  = tfName.getText().trim();
                int power    = Integer.parseInt(tfPower.getText().trim());
                String type  = cbType.getValue();
                String extra = tfExtra.getText().trim();

                if (name.isEmpty() || type == null || extra.isEmpty()) {
                    lblError.setText("Заповніть усі поля!");
                    return;
                }

                Appliance appliance = switch (type) {
                    case "Холодильник"    -> new Fridge(name, power,
                            Integer.parseInt(extra));
                    case "Лампа"         -> new Lamp(name, power,
                            Integer.parseInt(extra));
                    case "Чайник"        -> new Kettle(name, power,
                            Double.parseDouble(extra.replace(',', '.')));
                    case "Пральна машина" -> new WashingMachine(name, power,
                            Integer.parseInt(extra));
                    default -> throw new IllegalArgumentException("Невідомий тип");
                };

                service.addAppliance(appliance);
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

        grid.add(new Label("Назва:"),     0, 0);
        grid.add(tfName,                  1, 0);
        grid.add(new Label("Тип:"),       0, 1);
        grid.add(cbType,                  1, 1);
        grid.add(new Label("Потужність:"),0, 2);
        grid.add(tfPower,                 1, 2);
        grid.add(lblExtra,                0, 3);
        grid.add(tfExtra,                 1, 3);
        grid.add(lblError,                0, 4, 2, 1);

        HBox buttons = new HBox(10, btnSave, btnCancel);
        grid.add(buttons,                 0, 5, 2, 1);

        Scene scene = new Scene(grid, 380, 280);
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        dialog.setScene(scene);
        dialog.showAndWait();
    }
}