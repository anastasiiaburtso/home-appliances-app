package com.appliances.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Тести для класів моделі електроприладів.
 */
class ApplianceTest {

    // Fridge

    @Test
    void testFridgeCreation() {
        Fridge fridge = new Fridge("Samsung", 150, -5);

        assertEquals("Samsung", fridge.getName());
        assertEquals(150, fridge.getPower());
        assertEquals(-5, fridge.getTemperature());
        assertEquals("Холодильник", fridge.getType());
        assertFalse(fridge.isOn());
    }

    @Test
    void testFridgeTurnOn() {
        Fridge fridge = new Fridge("Samsung", 150, -5);
        fridge.turnOn();
        assertTrue(fridge.isOn());
    }

    @Test
    void testFridgeTurnOff() {
        Fridge fridge = new Fridge("Samsung", 150, -5);
        fridge.turnOn();
        fridge.turnOff();
        assertFalse(fridge.isOn());
    }

    @Test
    void testFridgeSetters() {
        Fridge fridge = new Fridge("Samsung", 150, -5);
        fridge.setName("LG");
        fridge.setPower(200);
        fridge.setTemperature(-10);
        fridge.setId(1L);

        assertEquals("LG", fridge.getName());
        assertEquals(200, fridge.getPower());
        assertEquals(-10, fridge.getTemperature());
        assertEquals(1L, fridge.getId());
    }

    @Test
    void testFridgeToString() {
        Fridge fridge = new Fridge("Samsung", 150, -5);
        String result = fridge.toString();
        assertNotNull(result);
        assertTrue(result.contains("Samsung"));
        assertTrue(result.contains("150"));
        assertTrue(result.contains("-5"));
    }

    // Lamp

    @Test
    void testLampCreation() {
        Lamp lamp = new Lamp("Philips", 60, 80);

        assertEquals("Philips", lamp.getName());
        assertEquals(60, lamp.getPower());
        assertEquals(80, lamp.getBrightness());
        assertEquals("Лампа", lamp.getType());
        assertFalse(lamp.isOn());
    }

    @Test
    void testLampBrightnessValidation() {
        // Яскравість поза діапазоном — має встановитись 100
        Lamp lamp = new Lamp("Philips", 60, 150);
        assertEquals(100, lamp.getBrightness());

        Lamp lamp2 = new Lamp("Philips", 60, 0);
        assertEquals(100, lamp2.getBrightness());
    }

    @Test
    void testLampTurnOnOff() {
        Lamp lamp = new Lamp("Philips", 60, 80);
        lamp.turnOn();
        assertTrue(lamp.isOn());
        lamp.turnOff();
        assertFalse(lamp.isOn());
    }

    @Test
    void testLampSetters() {
        Lamp lamp = new Lamp("Philips", 60, 80);
        lamp.setBrightness(50);
        assertEquals(50, lamp.getBrightness());
    }

    @Test
    void testLampToString() {
        Lamp lamp = new Lamp("Philips", 60, 80);
        String result = lamp.toString();
        assertNotNull(result);
        assertTrue(result.contains("Philips"));
        assertTrue(result.contains("80"));
    }

    // Kettle

    @Test
    void testKettleCreation() {
        Kettle kettle = new Kettle("Tefal", 2000, 1.7);

        assertEquals("Tefal", kettle.getName());
        assertEquals(2000, kettle.getPower());
        assertEquals(1.7, kettle.getVolume(), 0.01);
        assertEquals("Чайник", kettle.getType());
        assertFalse(kettle.isOn());
    }

    @Test
    void testKettleTurnOnOff() {
        Kettle kettle = new Kettle("Tefal", 2000, 1.7);
        kettle.turnOn();
        assertTrue(kettle.isOn());
        kettle.turnOff();
        assertFalse(kettle.isOn());
    }

    @Test
    void testKettleSetters() {
        Kettle kettle = new Kettle("Tefal", 2000, 1.7);
        kettle.setVolume(2.0);
        assertEquals(2.0, kettle.getVolume(), 0.01);
    }

    @Test
    void testKettleToString() {
        Kettle kettle = new Kettle("Tefal", 2000, 1.7);
        String result = kettle.toString();
        assertNotNull(result);
        assertTrue(result.contains("Tefal"));
        assertTrue(result.contains("2000"));
        // Перевірка частини числа, незалежно від локалі (крапка або кома)
        assertTrue(result.contains("1") && result.contains("7"));
    }

    // WashingMachine

    @Test
    void testWashingMachineCreation() {
        WashingMachine wm = new WashingMachine("Bosch", 2200, 7);

        assertEquals("Bosch", wm.getName());
        assertEquals(2200, wm.getPower());
        assertEquals(7, wm.getMaxLoad());
        assertEquals("Пральна машина", wm.getType());
        assertFalse(wm.isOn());
    }

    @Test
    void testWashingMachineTurnOnOff() {
        WashingMachine wm = new WashingMachine("Bosch", 2200, 7);
        wm.turnOn();
        assertTrue(wm.isOn());
        wm.turnOff();
        assertFalse(wm.isOn());
    }

    @Test
    void testWashingMachineSetters() {
        WashingMachine wm = new WashingMachine("Bosch", 2200, 7);
        wm.setMaxLoad(9);
        assertEquals(9, wm.getMaxLoad());
    }

    @Test
    void testWashingMachineToString() {
        WashingMachine wm = new WashingMachine("Bosch", 2200, 7);
        String result = wm.toString();
        assertNotNull(result);
        assertTrue(result.contains("Bosch"));
        assertTrue(result.contains("7"));
    }

    // Appliance базові методи

    @Test
    void testSetOn() {
        Fridge fridge = new Fridge("Test", 100, 4);
        fridge.setOn(true);
        assertTrue(fridge.isOn());
        fridge.setOn(false);
        assertFalse(fridge.isOn());
    }

    @Test
    void testSetType() {
        Fridge fridge = new Fridge("Test", 100, 4);
        fridge.setType("Новий тип");
        assertEquals("Новий тип", fridge.getType());
    }
}