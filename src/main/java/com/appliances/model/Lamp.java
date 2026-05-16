package com.appliances.model;

/**
 * Лампа — конкретний тип електроприладу.
 */
public class Lamp extends Appliance {

    private int brightness; // яскравість у %

    public Lamp(String name, int power, int brightness) {
        super(name, power, "Лампа");
        this.brightness = (brightness > 0 && brightness <= 100) ? brightness : 100;
    }

    public int getBrightness() {
        return brightness;
    }

    public void setBrightness(int brightness) {
        this.brightness = brightness;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Яскравість: %d%%", brightness);
    }
}
