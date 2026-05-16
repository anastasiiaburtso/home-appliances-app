package com.appliances.model;

/**
 * Чайник — конкретний тип електроприладу.
 */
public class Kettle extends Appliance {

    private double volume; // об'єм у літрах

    public Kettle(String name, int power, double volume) {
        super(name, power, "Чайник");
        this.volume = volume;
    }

    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Об'єм: %.1f л", volume);
    }
}
