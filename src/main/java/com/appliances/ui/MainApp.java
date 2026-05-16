package com.appliances.ui;

import javafx.application.Application;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Головний клас JavaFX застосунку.
 */

public class MainApp extends Application {

    private static final Logger logger = LogManager.getLogger(MainApp.class);

    @Override
    public void start(Stage primaryStage) {
        logger.info("Графічний інтерфейс запускається...");

        primaryStage.setTitle("Управління домашніми електроприладами");

        // Поки що просто показуємо порожнє вікно —
        // далі додамо повноцінний інтерфейс
        MainController controller = new MainController(primaryStage);
        controller.show();
    }
}
