package com.appliances.model;

/**
 * Чайник — конкретний тип електроприладу.
 */
public class Kettle extends Appliance {

    private static final double MIN_VOLUME = 0.5;
    private static final double MAX_VOLUME = 5.0;

    private double volume; // об'єм у літрах

    public Kettle(String name, int power, double volume) {
        super(name, power, "Чайник");
        this.volume = clamp(volume, MIN_VOLUME, MAX_VOLUME);
    }

    @Override
    public String getDescription() {
        return String.format("Чайник, об'єм: %.1f л", volume);
    }

    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        this.volume = clamp(volume, MIN_VOLUME, MAX_VOLUME);
    }

    private double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Об'єм: %.1f л", volume);
    }
}
