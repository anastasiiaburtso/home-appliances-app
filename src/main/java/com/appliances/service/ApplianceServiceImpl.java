package com.appliances.service;

import com.appliances.dao.ApplianceDao;
import com.appliances.model.Appliance;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Реалізація бізнес-логіки для управління електроприладами.
 */
public class ApplianceServiceImpl implements ApplianceService {

    private static final Logger logger = LogManager.getLogger(ApplianceServiceImpl.class);
    private final ApplianceDao applianceDao;

    public ApplianceServiceImpl(ApplianceDao applianceDao) {
        this.applianceDao = applianceDao;
    }

    @Override
    public void addAppliance(Appliance appliance) {
        if (appliance == null) {
            logger.warn("Спроба додати порожній прилад.");
            return;
        }
        applianceDao.save(appliance);
        logger.info("Додано прилад: {}", appliance.getName());
    }

    @Override
    public void removeAppliance(Long id) {
        if (id == null) {
            logger.warn("Спроба видалити прилад з порожнім id.");
            return;
        }
        applianceDao.delete(id);
        logger.info("Видалено прилад з id={}", id);
    }

    @Override
    public void updateAppliance(Appliance appliance) {
        if (appliance == null || appliance.getId() == null) {
            logger.warn("Спроба оновити порожній прилад.");
            return;
        }
        applianceDao.update(appliance);
        logger.info("Оновлено прилад: {}", appliance.getName());
    }

    @Override
    public void toggleState(Long id) {
        Appliance appliance = applianceDao.findById(id);
        if (appliance == null) {
            logger.warn("Прилад з id={} не знайдено.", id);
            return;
        }
        if (appliance.isOn()) {
            appliance.turnOff();
        } else {
            appliance.turnOn();
        }
        applianceDao.update(appliance);
        logger.info("Змінено стан приладу '{}' на: {}",
                appliance.getName(), appliance.isOn() ? "Увімкнено" : "Вимкнено");
    }

    @Override
    public List<Appliance> getAllAppliances() {
        return applianceDao.findAll();
    }

    @Override
    public List<Appliance> sortByPower() {
        List<Appliance> sorted = applianceDao.findAll()
                .stream()
                .sorted(Comparator.comparingInt(Appliance::getPower))
                .collect(Collectors.toList());
        logger.debug("Список відсортовано за потужністю.");
        return sorted;
    }

    @Override
    public List<Appliance> findByPowerRange(int min, int max) {
        List<Appliance> result = applianceDao.findAll()
                .stream()
                .filter(a -> a.getPower() >= min && a.getPower() <= max)
                .collect(Collectors.toList());
        logger.debug("Знайдено {} приладів у діапазоні [{} - {}] Вт.",
                result.size(), min, max);
        return result;
    }

    @Override
    public int calculateTotalPower() {
        int total = applianceDao.findAll()
                .stream()
                .filter(Appliance::isOn)
                .mapToInt(Appliance::getPower)
                .sum();
        logger.info("Загальна потужність увімкнених приладів: {} Вт.", total);
        return total;
    }
}
