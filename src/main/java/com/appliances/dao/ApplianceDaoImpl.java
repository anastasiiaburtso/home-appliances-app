package com.appliances.dao;

import com.appliances.model.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Реалізація ApplianceDao для роботи з базою даних SQLite.
 */
public class ApplianceDaoImpl implements ApplianceDao{

    private static final Logger logger = LogManager.getLogger(ApplianceDaoImpl.class);
    private final Connection connection;

    public ApplianceDaoImpl() {
        this.connection = DatabaseManager.getInstance().getConnection();
    }

    @Override
    public void save(Appliance appliance) {
        String sql = "INSERT INTO appliances (name, power, type, is_on, extra_param) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, appliance.getName());
            pstmt.setInt(2, appliance.getPower());
            pstmt.setString(3, appliance.getType());
            pstmt.setInt(4, appliance.isOn() ? 1 : 0);
            pstmt.setString(5, getExtraParam(appliance));
            pstmt.executeUpdate();

            ResultSet keys = pstmt.getGeneratedKeys();
            if (keys.next()) {
                appliance.setId(keys.getLong(1));
            }
            logger.info("Прилад '{}' збережено у базі даних.", appliance.getName());
        } catch (SQLException e) {
            logger.error("Помилка збереження приладу '{}'!", appliance.getName(), e);
        }
    }

    @Override
    public void update(Appliance appliance) {
        String sql = "UPDATE appliances SET name=?, power=?, type=?, is_on=?, extra_param=? WHERE id=?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, appliance.getName());
            pstmt.setInt(2, appliance.getPower());
            pstmt.setString(3, appliance.getType());
            pstmt.setInt(4, appliance.isOn() ? 1 : 0);
            pstmt.setString(5, getExtraParam(appliance));
            pstmt.setLong(6, appliance.getId());
            pstmt.executeUpdate();
            logger.info("Прилад '{}' оновлено.", appliance.getName());
        } catch (SQLException e) {
            logger.error("Помилка оновлення приладу '{}'!", appliance.getName(), e);
        }
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM appliances WHERE id=?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            pstmt.executeUpdate();
            logger.info("Прилад з id={} видалено.", id);
        } catch (SQLException e) {
            logger.error("Помилка видалення приладу з id={}!", id, e);
        }
    }

    @Override
    public List<Appliance> findAll() {
        List<Appliance> list = new ArrayList<>();
        String sql = "SELECT * FROM appliances";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRowToAppliance(rs));
            }
            logger.debug("Завантажено {} приладів з бази даних.", list.size());
        } catch (SQLException e) {
            logger.error("Помилка завантаження списку приладів!", e);
        }
        return list;
    }

    @Override
    public Appliance findById(Long id) {
        String sql = "SELECT * FROM appliances WHERE id=?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return mapRowToAppliance(rs);
            }
        } catch (SQLException e) {
            logger.error("Помилка пошуку приладу з id={}!", id, e);
        }
        return null;
    }

    // --- Допоміжні методи ---

    /**
     * Перетворює рядок з бази даних на об'єкт Appliance.
     */
    private Appliance mapRowToAppliance(ResultSet rs) throws SQLException {
        long id = rs.getLong("id");
        String name = rs.getString("name");
        int power = rs.getInt("power");
        String type = rs.getString("type");
        boolean isOn = rs.getInt("is_on") == 1;
        String extra = rs.getString("extra_param");

        Appliance appliance = switch (type) {
            case "Холодильник" -> new Fridge(name, power,
                    extra != null ? Integer.parseInt(extra) : 4);
            case "Лампа" -> new Lamp(name, power,
                    extra != null ? Integer.parseInt(extra) : 100);
            case "Чайник" -> new Kettle(name, power,
                    extra != null ? Double.parseDouble(extra) : 1.5);
            case "Пральна машина" -> new WashingMachine(name, power,
                    extra != null ? Integer.parseInt(extra) : 7);
            default -> throw new IllegalArgumentException("Невідомий тип приладу: " + type);
        };

        appliance.setId(id);
        appliance.setOn(isOn);
        return appliance;
    }

    /**
     * Отримує додатковий параметр приладу для збереження у БД.
     */
    private String getExtraParam(Appliance appliance) {
        return switch (appliance) {
            case Fridge f -> String.valueOf(f.getTemperature());
            case Lamp l -> String.valueOf(l.getBrightness());
            case Kettle k -> String.valueOf(k.getVolume());
            case WashingMachine w -> String.valueOf(w.getMaxLoad());
            default -> null;
        };
    }
}
