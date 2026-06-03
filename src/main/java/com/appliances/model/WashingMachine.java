package com.appliances.model;

/**
 * Пральна машина — конкретний тип електроприладу.
 */
public class WashingMachine extends Appliance {

    private static final int MIN_LOAD = 1;
    private static final int MAX_LOAD = 20;

    private int maxLoad; // максимальне завантаження у кг

    public WashingMachine(String name, int power, int maxLoad) {
        super(name, power, "Пральна машина");
        this.maxLoad = clamp(maxLoad, MIN_LOAD, MAX_LOAD);
    }

    @Override
    public String getDescription() {
        return String.format("Пральна машина, макс. завантаження: %d кг", maxLoad);
    }

    public int getMaxLoad() {
        return maxLoad;
    }

    public void setMaxLoad(int maxLoad) {
        this.maxLoad = clamp(maxLoad, MIN_LOAD, MAX_LOAD);
    }

    private int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Завантаження: %d кг", maxLoad);
    }
}
