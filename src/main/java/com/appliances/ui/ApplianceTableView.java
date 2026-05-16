package com.appliances.ui;

import com.appliances.model.Appliance;
import com.appliances.service.ApplianceService;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.scene.control.*;

/**
 * Компонент таблиці для відображення списку електроприладів.
 */
public class ApplianceTableView {

    private final ApplianceService service;

    public ApplianceTableView(ApplianceService service) {
        this.service = service;
    }

    public TableView<Appliance> build() {
        TableView<Appliance> tableView = new TableView<>();
        tableView.setPlaceholder(new Label("Список приладів порожній. Додайте перший прилад."));

        // Колонка: Назва
        TableColumn<Appliance, String> colName = new TableColumn<>("Назва");
        colName.setMinWidth(200);
        colName.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getName()));

        // Колонка: Тип
        TableColumn<Appliance, String> colType = new TableColumn<>("Тип");
        colType.setMinWidth(150);
        colType.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getType()));

        // Колонка: Потужність
        TableColumn<Appliance, Integer> colPower = new TableColumn<>("Потужність (Вт)");
        colPower.setMinWidth(130);
        colPower.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getPower()).asObject());

        // Колонка: Стан
        TableColumn<Appliance, String> colState = new TableColumn<>("Стан");
        colState.setMinWidth(120);
        colState.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().isOn() ? "> Увімкнено" : "> Вимкнено"));

        tableView.getColumns().addAll(colName, colType, colPower, colState);

        // Завантаження даних з бази
        tableView.setItems(FXCollections.observableArrayList(service.getAllAppliances()));

        return tableView;
    }
}