package com.appliances.model;

/**
 * Пральна машина — конкретний тип електроприладу.
 */
public class WashingMachine extends Appliance {
    private int maxLoad; // максимальне завантаження у кг

    public WashingMachine(String name, int power, int maxLoad) {
        super(name, power, "Пральна машина");
        this.maxLoad = maxLoad;
    }

    public int getMaxLoad() {
        return maxLoad;
    }

    public void setMaxLoad(int maxLoad) {
        this.maxLoad = maxLoad;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Завантаження: %d кг", maxLoad);
    }
}
