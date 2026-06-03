package com.appliances.model;

/**
 * Холодильник — конкретний тип електроприладу.
 */
public class Fridge extends Appliance {

    private static final int MIN_TEMP = -20;
    private static final int MAX_TEMP = 10;

    private int temperature; // цільова температура у °C

    public Fridge(String name, int power, int temperature) {
        super(name, power, "Холодильник");
        this.temperature = clamp(temperature, MIN_TEMP, MAX_TEMP);
    }

    @Override
    public String getDescription() {
        return String.format("Холодильник, температура: %d°C", temperature);
    }

    public int getTemperature() {
        return temperature;
    }

    public void setTemperature(int temperature) {
        this.temperature = clamp(temperature, MIN_TEMP, MAX_TEMP);
    }

    private int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Температура: %d°C", temperature);
    }
}
