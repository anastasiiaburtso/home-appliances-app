package com.appliances.dao;

import com.appliances.model.Appliance;
import java.util.List;

/**
 * Інтерфейс для роботи з базою даних електроприладів.
 */
public interface ApplianceDao {

    void save(Appliance appliance);

    void update(Appliance appliance);

    void delete(Long id);

    List<Appliance> findAll();

    Appliance findById(Long id);
}
