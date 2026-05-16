package com.appliances.model;

/**
 * Холодильник — конкретний тип електроприладу.
 */
public class Fridge extends Appliance {
    private int temperature; // цільова температура у °C

    public Fridge(String name, int power, int temperature) {
        super(name, power, "Холодильник");
        this.temperature = temperature;
    }

    public int getTemperature() {
        return temperature;
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Температура: %d°C", temperature);
    }
}
