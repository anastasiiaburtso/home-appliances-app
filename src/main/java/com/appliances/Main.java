package com.appliances;

import com.appliances.ui.MainApp;
import javafx.application.Application;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Точка входу в програму.
 */
public class Main {

    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Програма запускається...");

        Application.launch(MainApp.class, args);
    }

}