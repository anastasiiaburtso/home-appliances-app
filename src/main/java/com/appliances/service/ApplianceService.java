package com.appliances.service;

import com.appliances.model.Appliance;
import java.util.List;

/**
 * Інтерфейс бізнес-логіки для управління електроприладами.
 */
public interface ApplianceService {

    void addAppliance(Appliance appliance);

    void removeAppliance(Long id);

    void updateAppliance(Appliance appliance);

    void toggleState(Long id);

    List<Appliance> getAllAppliances();

    List<Appliance> sortByPower();

    List<Appliance> findByPowerRange(int min, int max);

    int calculateTotalPower();
}
