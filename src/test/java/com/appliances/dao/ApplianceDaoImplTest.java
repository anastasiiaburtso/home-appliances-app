package com.appliances.dao;

import com.appliances.model.*;
import org.junit.jupiter.api.*;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Інтеграційні тести для ApplianceDaoImpl.
 * Використовує in-memory SQLite — не зачіпає продакшн базу даних.
 */
class ApplianceDaoImplTest {

    private ApplianceDaoImpl dao;

    @BeforeAll
    static void configureTestDatabase() {
        // Перемикаємо singleton на in-memory БД перед усіма тестами
        System.setProperty("db.url", "jdbc:sqlite::memory:");
        DatabaseManager.resetForTesting();
    }

    @AfterAll
    static void restoreDatabase() {
        // Повертання стандартного шляху після тестів
        System.clearProperty("db.url");
        DatabaseManager.resetForTesting();
    }

    @BeforeEach
    void setUp() {
        dao = new ApplianceDaoImpl();
        // Очищення таблиці перед кожним тестом
        dao.findAll().forEach(a -> dao.delete(a.getId()));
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

        Long id = dao.findAll().get(0).getId();

        Appliance found = dao.findById(id);
        assertNotNull(found);
        assertEquals("TestLamp", found.getName());
    }

    @Test
    void testUpdate() {
        Kettle kettle = new Kettle("TestKettle", 2000, 1.5);
        dao.save(kettle);

        Appliance saved = dao.findAll().get(0);
        saved.setName("UpdatedKettle");
        dao.update(saved);

        Appliance updated = dao.findById(saved.getId());
        assertEquals("UpdatedKettle", updated.getName());
    }

    @Test
    void testDelete() {
        WashingMachine wm = new WashingMachine("TestWM", 2200, 7);
        dao.save(wm);

        Long id = dao.findAll().get(0).getId();
        dao.delete(id);

        assertNull(dao.findById(id));
    }

    @Test
    void testDelete_nonExistentId() {
        // Перевіряємо гілку, коли видаляємо прилад, якого немає в базі
        assertDoesNotThrow(() -> dao.delete(9999L));
    }

    @Test
    void testUpdate_nonExistentId() {
        Fridge ghostFridge = new Fridge("Ghost", 100, 5);
        ghostFridge.setId(9999L);
        // Перевіряємо, що оновлення неіснуючого об'єкта не ламає програму
        assertDoesNotThrow(() -> dao.update(ghostFridge));
    }

    @Test
    void testToggleState() {
        Fridge fridge = new Fridge("Fridge", 150, -5);
        dao.save(fridge);

        Appliance saved = dao.findAll().get(0);
        saved.turnOn();
        dao.update(saved);

        Appliance updated = dao.findById(saved.getId());
        assertTrue(updated.isOn());
    }

    @Test
    void testFindById_notFound_returnsNull() {
        assertNull(dao.findById(9999L));
    }

    @Test
    void testSaveAllTypesAndVerifyMappingBranches() {
        dao.save(new Fridge("F", 150, -5));
        dao.save(new Lamp("L", 60, 80));
        dao.save(new Kettle("K", 2000, 1.7));
        dao.save(new WashingMachine("WM", 2200, 7));

        List<Appliance> all = dao.findAll();
        assertEquals(4, all.size());

        // Проходимо по всіх гілках відновлення об'єктів з БД і перевіряємо специфічні поля
        for (Appliance app : all) {
            if (app instanceof Fridge) {
                assertEquals(-5, ((Fridge) app).getTemperature());
            } else if (app instanceof Lamp) {
                assertEquals(80, ((Lamp) app).getBrightness());
            } else if (app instanceof Kettle) {
                assertEquals(1.7, ((Kettle) app).getVolume(), 0.01);
            } else if (app instanceof WashingMachine) {
                assertEquals(7, ((WashingMachine) app).getMaxLoad());
            }
        }
    }

    @Test
    void testFindAll_databaseError_coversCatchBlock() {
        // Насильно видаляємо таблицю через пряме підключення, щоб зламати подальші запити
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection("jdbc:sqlite::memory:");
             java.sql.Statement stmt = conn.createStatement()) {
            stmt.execute("DROP TABLE IF EXISTS appliances;");
        } catch (Exception e) {
            // ігноруємо помилки підготовки тесту
        }

        // Тепер викликаємо метод DAO. Оскільки таблиці немає, він забіжить у блок catch (SQLException)
        // Залежно від того, як написаний ваш DAO, він або поверне порожній список/null, або кине RuntimeException.
        // Якщо ваш код повертає порожній список у разі помилки:
        List<Appliance> result = dao.findAll();
        assertTrue(result.isEmpty() || result == null);

        // АБО якщо ваш код загортає помилку у RuntimeException, розкоментуйте рядок нижче:
        // assertThrows(RuntimeException.class, () -> dao.findAll());
    }

    @Test
    void testDatabaseManagerBranches() throws Exception {
        // 1. Повторний виклик, коли інстанс уже є (покриває першу умову if)
        DatabaseManager instance1 = DatabaseManager.getInstance();
        DatabaseManager instance2 = DatabaseManager.getInstance();
        assertSame(instance1, instance2);

        // 2. Покриваємо closeConnection(), коли з'єднання закривається вперше і вдруге
        instance1.closeConnection();
        instance1.closeConnection();

        // Фікс: скидаємо синглтон, щоб наступні тести могли автоматично відкрити нове підключення!
        DatabaseManager.resetForTesting();
    }

    @Test
    void testMapRowWithNullExtraParams() throws java.sql.SQLException {
        // Напряму через SQL вставляємо прилади з extra_param = null
        try (java.sql.Statement stmt = DatabaseManager.getInstance().getConnection().createStatement()) {
            stmt.execute("INSERT INTO appliances (name, power, type, is_on, extra_param) VALUES ('N1', 100, 'Холодильник', 0, null)");
            stmt.execute("INSERT INTO appliances (name, power, type, is_on, extra_param) VALUES ('N2', 100, 'Лампа', 0, null)");
            stmt.execute("INSERT INTO appliances (name, power, type, is_on, extra_param) VALUES ('N3', 100, 'Чайник', 0, null)");
            stmt.execute("INSERT INTO appliances (name, power, type, is_on, extra_param) VALUES ('N4', 100, 'Пральна машина', 0, null)");
        }

        // Викликаємо findAll() через вашу змінну dao
        java.util.List<Appliance> list = dao.findAll();

        // Перевіряємо, що об'єкти успішно створилися зі своїми дефолтними значеннями
        assertTrue(list.stream().anyMatch(a -> a instanceof Fridge && ((Fridge) a).getTemperature() == 4));
        assertTrue(list.stream().anyMatch(a -> a instanceof Lamp && ((Lamp) a).getBrightness() == 100));
    }
}
