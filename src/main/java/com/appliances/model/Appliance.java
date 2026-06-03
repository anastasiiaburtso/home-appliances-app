package com.appliances.model;

import java.util.Objects;
/**
 * Aбстрактний базовий клас для всіх домашніх електроприладів.
 * Визначає загальні характеристики: назву, потужність та стан увімкнення.
 */
public abstract class Appliance {

    private Long id;
    private String name;
    private int power;
    private boolean isOn;
    private final String type;    // тип фіксується при створенні — незмінний

    public Appliance(String name, int power, String type) {
        this.name = name;
        this.power = power;
        this.type = type;
        this.isOn = false;
    }

    /**
     * Повертає текстовий опис специфічних характеристик приладу.
     * Кожен підклас реалізує цей метод по-своєму — поліморфізм.
     */
    public abstract String getDescription();

    // бізнеc-методи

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Appliance other)) return false;
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }


    @Override
    public String toString() {
        return String.format("[%s] %s | %d Вт | %s",
                type, name, power, isOn ? "Увімкнено" : "Вимкнено");
    }
}
