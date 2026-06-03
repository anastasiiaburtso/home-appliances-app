package com.appliances.model;

/**
 * Лампа — конкретний тип електроприладу.
 */
public class Lamp extends Appliance {

    private static final int MIN_BRIGHTNESS = 1;
    private static final int MAX_BRIGHTNESS = 100;

    private int brightness; // яскравість у %

    public Lamp(String name, int power, int brightness) {
        super(name, power, "Лампа");
        this.brightness = (brightness >= MIN_BRIGHTNESS && brightness <= MAX_BRIGHTNESS)
                ? brightness : MAX_BRIGHTNESS;
    }

    @Override
    public String getDescription() {
        return String.format("Лампа, яскравість: %d%%", brightness);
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
