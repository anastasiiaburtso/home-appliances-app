package com.appliances.dao;

import com.appliances.model.*;
import org.junit.jupiter.api.*;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Інтеграційні тести для ApplianceDaoImpl з реальною тестовою БД.
 */
class ApplianceDaoImplTest {

    private ApplianceDaoImpl dao;

    @BeforeEach
    void setUp() {
        dao = new ApplianceDaoImpl();
        // Очищення таблиці перед кожним тестом
        List<Appliance> all = dao.findAll();
        all.forEach(a -> dao.delete(a.getId()));
    }

    @Test
    void testSaveAndFindAll() {
        Fridge fridge = new Fridge("TestFridge", 150, -5);
        dao.save(fridge);

        List<Appliance> result = dao.findAll();
        assertFalse(result.isEmpty());
        assertEquals("TestFridge", result.get(0).getName());
    }

    @Test
    void testFindById() {
        Lamp lamp = new Lamp("TestLamp", 60, 80);
        dao.save(lamp);

        List<Appliance> all = dao.findAll();
        Long id = all.get(0).getId();

        Appliance found = dao.findById(id);
        assertNotNull(found);
        assertEquals("TestLamp", found.getName());
    }

    @Test
    void testUpdate() {
        Kettle kettle = new Kettle("TestKettle", 2000, 1.5);
        dao.save(kettle);

        List<Appliance> all = dao.findAll();
        Appliance saved = all.get(0);
        saved.setName("UpdatedKettle");
        dao.update(saved);

        Appliance updated = dao.findById(saved.getId());
        assertEquals("UpdatedKettle", updated.getName());
    }

    @Test
    void testDelete() {
        WashingMachine wm = new WashingMachine("TestWM", 2200, 7);
        dao.save(wm);

        List<Appliance> all = dao.findAll();
        Long id = all.get(0).getId();
        dao.delete(id);

        assertNull(dao.findById(id));
    }

    @Test
    void testToggleState() {
        Fridge fridge = new Fridge("Fridge", 150, -5);
        dao.save(fridge);

        List<Appliance> all = dao.findAll();
        Appliance saved = all.get(0);
        saved.turnOn();
        dao.update(saved);

        Appliance updated = dao.findById(saved.getId());
        assertTrue(updated.isOn());
    }
}
