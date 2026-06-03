package com.appliances.ui;

import com.appliances.dao.ApplianceDaoImpl;
import com.appliances.dao.DatabaseManager;
import com.appliances.service.ApplianceService;
import com.appliances.service.ApplianceServiceImpl;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Головний контролер JavaFX інтерфейсу.
 * Відповідає за відображення головного вікна програми.
 */
public class MainController {

    private static final Logger logger = LogManager.getLogger(MainController.class);

    private final Stage stage;
    private final ApplianceService service;

    public MainController(Stage stage) {
        this.stage = stage;
        this.service = new ApplianceServiceImpl(new ApplianceDaoImpl());
    }

    public void show() {
        // Верхня панель з кнопками
        Button btnAdd    = new Button("Додати прилад");
        Button btnEdit   = new Button("Редагувати");
        Button btnDelete = new Button("Видалити");
        Button btnToggle = new Button("Увімк./Вимк.");
        Button btnSort   = new Button("Сортувати за потужністю");
        Button btnSearch = new Button("Пошук за діапазоном");
        Button btnPower  = new Button("Підрахувати потужність");

        ToolBar toolBar = new ToolBar(
                btnAdd, btnEdit, btnDelete, btnToggle,
                new Separator(),
                btnSort, btnSearch,
                new Separator(),
                btnPower
        );

        // Таблиця приладів
        TableView<com.appliances.model.Appliance> tableView =
                new ApplianceTableView(service).build();

        // Нижня панель статусу
        Label statusLabel = new Label("Готово.");
        HBox statusBar = new HBox(statusLabel);
        statusBar.setPadding(new Insets(5, 10, 5, 10));

        // Головний layout
        BorderPane root = new BorderPane();
        root.setTop(toolBar);
        root.setCenter(tableView);
        root.setBottom(statusBar);

        // Обробники кнопок
        btnAdd.setOnAction(e -> {
            int sizeBefore = tableView.getItems().size();
            new AddApplianceDialog(service, tableView).show();
            // Статус оновлюється лише якщо прилад дійсно було додано
            if (tableView.getItems().size() > sizeBefore) {
                statusLabel.setText("Прилад додано.");
                logger.info("Користувач додав прилад.");
            }
        });

        btnEdit.setOnAction(e -> {
            var selected = tableView.getSelectionModel().getSelectedItem();
            if (selected == null) {
                showAlert("Виберіть прилад для редагування!");
                return;
            }
            new EditApplianceDialog(service, tableView, selected).show();
            statusLabel.setText("Прилад відредаговано.");
            logger.info("Відредаговано прилад: {}", selected.getName());
        });

        btnDelete.setOnAction(e -> {
            var selected = tableView.getSelectionModel().getSelectedItem();
            if (selected == null) {
                showAlert("Виберіть прилад для видалення!");
                return;
            }
            service.removeAppliance(selected.getId());
            tableView.getItems().remove(selected);
            statusLabel.setText("Прилад видалено.");
            logger.info("Видалено прилад: {}", selected.getName());
        });

        btnToggle.setOnAction(e -> {
            var selected = tableView.getSelectionModel().getSelectedItem();
            if (selected == null) {
                showAlert("Виберіть прилад!");
                return;
            }
            service.toggleState(selected.getId());
            tableView.getItems().setAll(service.getAllAppliances());
            statusLabel.setText("Стан змінено.");
        });

        btnSort.setOnAction(e -> {
            tableView.getItems().setAll(service.sortByPower());
            statusLabel.setText("Список відсортовано за потужністю.");
        });

        btnSearch.setOnAction(e -> {
            new SearchDialog(service, tableView).show();
            statusLabel.setText("Пошук виконано.");
        });

        btnPower.setOnAction(e -> {
            int total = service.calculateTotalPower();
            statusLabel.setText("Загальна потужність увімкнених: " + total + " Вт");
            showAlert("Загальна споживана потужність увімкнених приладів:\n" + total + " Вт");
        });

        // Показ вікна
        Scene scene = new Scene(root, 900, 600);
        String css = getClass().getResource("/styles.css").toExternalForm();
        scene.getStylesheets().add(css);
        stage.setScene(scene);
        stage.setOnCloseRequest(e -> {
            DatabaseManager.getInstance().closeConnection();
            logger.info("Програма завершила роботу.");
        });
        stage.show();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Інформація");
        alert.setHeaderText(null);
        alert.setContentText(message);

        // Підключаємо наш темний стиль до віконця повідомлення
        alert.getDialogPane().getStylesheets().add(
                getClass().getResource("/styles.css").toExternalForm()
        );

        alert.showAndWait();
    }
}