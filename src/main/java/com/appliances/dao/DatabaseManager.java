package com.appliances.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Відповідає за підключення до бази даних SQLite
 * та створення таблиць при першому запуску.
 */
public class DatabaseManager {

    private static final Logger logger = LogManager.getLogger(DatabaseManager.class);
    private static final String DB_URL =
            System.getProperty("db.url", "jdbc:sqlite:appliances.db");

    private static volatile DatabaseManager instance;
    private Connection connection;

    private DatabaseManager() {
        connect();
        createTable();
    }

    // Повертає єдиний екземпляр DatabaseManager
    public static DatabaseManager getInstance() {
        if (instance == null) {
            synchronized (DatabaseManager.class) {
                if (instance == null) {
                    instance = new DatabaseManager();
                }
            }
        }
        return instance;
    }

    // Скидає singleton — використовується лише в тестах.
    static void resetForTesting() {
        synchronized (DatabaseManager.class) {
            if (instance != null) {
                instance.closeConnection();
                instance = null;
            }
        }
    }

    private void connect() {
        try {
            connection = DriverManager.getConnection(DB_URL);
            logger.info("Підключення до бази даних SQLite встановлено.");
        } catch (SQLException e) {
            logger.error("Помилка підключення до бази даних!", e);
        }
    }

    /**
     * Створює таблицю appliances якщо вона ще не існує.
     */
    private void createTable() {
        String sql = """
                CREATE TABLE IF NOT EXISTS appliances (
                    id          INTEGER PRIMARY KEY AUTOINCREMENT,
                    name        TEXT    NOT NULL,
                    power       INTEGER NOT NULL,
                    type        TEXT    NOT NULL,
                    is_on       INTEGER NOT NULL DEFAULT 0,
                    extra_param TEXT
                );
                """;
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sql);
            logger.info("Таблиця 'appliances' готова до роботи.");
        } catch (SQLException e) {
            logger.error("Помилка створення таблиці!", e);
        }
    }

    public Connection getConnection() {
        return connection;
    }

    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                logger.info("Підключення до бази даних закрито.");
            }
        } catch (SQLException e) {
            logger.error("Помилка закриття підключення!", e);
        }
    }
}
