package com.appliances.model;

/**
 * Aбстрактний базовий клас для всіх домашніх електроприладів.
 * Визначає загальні характеристики: назву, потужність та стан увімкнення.
 */
public class Appliance {

    private Long id;
    private String name;
    private int power;
    private boolean isOn;
    private String type;

    public Appliance(String name, int power, String type) {
        this.name = name;
        this.power = power;
        this.type = type;
        this.isOn = false;
    }

    // бізнез-методи

    public void turnOn(){
        this.isOn = true;
    }

    public void turnOff(){
        this.isOn = false;
    }

    // геттери та сеттери

    public Long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPower() {
        return power;
    }

    public void setPower(int power) {
        this.power = power;
    }

    public boolean isOn() {
        return isOn;
    }

    public void setOn(boolean on) {
        isOn = on;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | %d Вт | %s",
                type, name, power, isOn ? "Увімкнено" : "Вимкнено");
    }
}

