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
    void testFridgeTemperatureClampedToMin() {
        // Значення нижче -20 має бути затиснуто до -20
        Fridge fridge = new Fridge("Samsung", 150, -30);
        assertEquals(-20, fridge.getTemperature());
    }

    @Test
    void testFridgeTemperatureClampedToMax() {
        // Значення вище 10 має бути затиснуто до 10
        Fridge fridge = new Fridge("Samsung", 150, 20);
        assertEquals(10, fridge.getTemperature());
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

    @Test
    void testFridgeGetDescription() {
        Fridge fridge = new Fridge("Samsung", 150, -5);
        String desc = fridge.getDescription();
        assertNotNull(desc);
        assertTrue(desc.contains("-5"));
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
    void testLampBrightnessValidation_tooHigh() {
        Lamp lamp = new Lamp("Philips", 60, 150);
        assertEquals(100, lamp.getBrightness());
    }

    @Test
    void testLampBrightnessValidation_zero() {
        Lamp lamp = new Lamp("Philips", 60, 0);
        assertEquals(100, lamp.getBrightness());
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
        assertTrue(result.contains("Philips"));
        assertTrue(result.contains("80"));
    }

    @Test
    void testLampGetDescription() {
        Lamp lamp = new Lamp("Philips", 60, 80);
        String desc = lamp.getDescription();
        assertNotNull(desc);
        assertTrue(desc.contains("80"));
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
    void testKettleVolumeClampedToMin() {
        // Значення нижче 0.5 має бути затиснуто до 0.5
        Kettle kettle = new Kettle("Tefal", 2000, 0.1);
        assertEquals(0.5, kettle.getVolume(), 0.01);
    }

    @Test
    void testKettleVolumeClampedToMax() {
        // Значення вище 5.0 має бути затиснуто до 5.0
        Kettle kettle = new Kettle("Tefal", 2000, 10.0);
        assertEquals(5.0, kettle.getVolume(), 0.01);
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
        assertTrue(result.contains("Tefal"));
        assertTrue(result.contains("2000"));
    }

    @Test
    void testKettleGetDescription() {
        Kettle kettle = new Kettle("Tefal", 2000, 1.7);
        String desc = kettle.getDescription();
        assertNotNull(desc);
        assertTrue(desc.contains("1"));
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
    void testWashingMachineLoadClampedToMin() {
        WashingMachine wm = new WashingMachine("Bosch", 2200, 0);
        assertEquals(1, wm.getMaxLoad());
    }

    @Test
    void testWashingMachineLoadClampedToMax() {
        WashingMachine wm = new WashingMachine("Bosch", 2200, 50);
        assertEquals(20, wm.getMaxLoad());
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
        assertTrue(result.contains("Bosch"));
        assertTrue(result.contains("7"));
    }

    @Test
    void testWashingMachineGetDescription() {
        WashingMachine wm = new WashingMachine("Bosch", 2200, 7);
        String desc = wm.getDescription();
        assertNotNull(desc);
        assertTrue(desc.contains("7"));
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
    void testEqualsById() {
        Fridge f1 = new Fridge("A", 100, -5);
        Fridge f2 = new Fridge("B", 200, 0);
        f1.setId(1L);
        f2.setId(1L);
        // Однаковий id — рівні об'єкти
        assertEquals(f1, f2);
    }

    @Test
    void testNotEqualsDifferentId() {
        Fridge f1 = new Fridge("A", 100, -5);
        Fridge f2 = new Fridge("A", 100, -5);
        f1.setId(1L);
        f2.setId(2L);
        assertNotEquals(f1, f2);
    }

    @Test
    void testHashCodeConsistentWithEquals() {
        Fridge f1 = new Fridge("A", 100, -5);
        Fridge f2 = new Fridge("B", 200, 0);
        f1.setId(5L);
        f2.setId(5L);
        assertEquals(f1.hashCode(), f2.hashCode());
    }

    @Test
    void testEqualsHiddenBranches() {
        Fridge fridge1 = new Fridge("Samsung", 150, -5);
        fridge1.setId(1L);

        // Гілка 1: Порівняння об'єкта з самим собою (this == obj) -> має бути true
        assertTrue(fridge1.equals(fridge1));

        // Гілка 2: Порівняння з null (obj == null) -> має бути false
        assertFalse(fridge1.equals(null));

        // Гілка 3: Порівняння з об'єктом зовсім іншого класу (не Appliance) -> має бути false
        assertFalse(fridge1.equals("Я просто рядок, а не прилад"));

        // Гілка 4: Порівняння з іншим приладом, у якого ІНШИЙ ID -> має бути false
        Lamp lampWithDifferentId = new Lamp("Philips", 60, 80);
        lampWithDifferentId.setId(2L); // Ставимо інший ID
        assertFalse(fridge1.equals(lampWithDifferentId));
    }

    @Test
    void testEqualsAndHashCodeWithNullIds() {
        Fridge f1 = new Fridge("A", 100, -5);
        Fridge f2 = new Fridge("B", 100, -5);

        // Гілка 5: Обидва ID дорівнюють null
        assertEquals(f1, f2);
        assertEquals(f1.hashCode(), f2.hashCode());

        // Гілка 6: Один ID null, інший — ні
        f1.setId(1L);
        assertNotEquals(f1, f2);
        assertNotEquals(f2, f1);
    }

    @Test
    void testSettersClampingBranches() {
        // Якщо у ваших сеттерах (а не тільки в конструкторах) є логіка обмеження значень,
        // її теж обов'язково треба прогнати через екстремальні значення.
        Fridge fridge = new Fridge("Samsung", 150, -5);

        fridge.setTemperature(-50); // Гілка "занизька температура"
        assertEquals(-20, fridge.getTemperature());

        fridge.setTemperature(50);  // Гілка "зависока температура"
        assertEquals(10, fridge.getTemperature());
    }

    @Test
    void testToStringBranches() {
        Fridge fridge = new Fridge("Тестовий", 200, 4);

        fridge.setOn(true);
        assertTrue(fridge.toString().contains("Увімкнено"));

        fridge.setOn(false);
        assertTrue(fridge.toString().contains("Вимкнено"));
    }
}