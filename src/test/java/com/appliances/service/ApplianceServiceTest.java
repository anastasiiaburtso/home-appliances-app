package com.appliances.service;

import com.appliances.dao.ApplianceDao;
import com.appliances.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Тести бізнес-логіки ApplianceServiceImpl.
 * Використовує Mockito для ізоляції від бази даних.
 */
@ExtendWith(MockitoExtension.class)
class ApplianceServiceTest {

    @Mock
    private ApplianceDao mockDao;

    private ApplianceService service;

    @BeforeEach
    void setUp() {
        service = new ApplianceServiceImpl(mockDao);
    }

    // addAppliance

    @Test
    void testAddAppliance_success() {
        Appliance appliance = new Fridge("Samsung", 150, -5);
        service.addAppliance(appliance);
        verify(mockDao, times(1)).save(appliance);
    }

    @Test
    void testAddAppliance_null_doesNotSave() {
        service.addAppliance(null);
        verify(mockDao, never()).save(any());
    }

    // removeAppliance

    @Test
    void testRemoveAppliance_success() {
        service.removeAppliance(1L);
        verify(mockDao, times(1)).delete(1L);
    }

    @Test
    void testRemoveAppliance_nullId_doesNotDelete() {
        service.removeAppliance(null);
        verify(mockDao, never()).delete(any());
    }

    // updateAppliance

    @Test
    void testUpdateAppliance_success() {
        Appliance appliance = new Fridge("Samsung", 150, -5);
        appliance.setId(1L);
        service.updateAppliance(appliance);
        verify(mockDao, times(1)).update(appliance);
    }

    @Test
    void testUpdateAppliance_null_doesNotUpdate() {
        service.updateAppliance(null);
        verify(mockDao, never()).update(any());
    }

    @Test
    void testUpdateAppliance_noId_doesNotUpdate() {
        Appliance appliance = new Fridge("Samsung", 150, -5);
        // id не встановлено — null
        service.updateAppliance(appliance);
        verify(mockDao, never()).update(any());
    }

    // toggleState

    @Test
    void testToggleState_turnsOn() {
        Fridge fridge = new Fridge("Samsung", 150, -5);
        fridge.setId(1L);
        // Прилад вимкнений — після toggle має увімкнутись
        when(mockDao.findById(1L)).thenReturn(fridge);

        service.toggleState(1L);

        assertTrue(fridge.isOn());
        verify(mockDao, times(1)).update(fridge);
    }

    @Test
    void testToggleState_turnsOff() {
        Fridge fridge = new Fridge("Samsung", 150, -5);
        fridge.setId(1L);
        fridge.turnOn(); // Спочатку увімкнений
        when(mockDao.findById(1L)).thenReturn(fridge);

        service.toggleState(1L);

        assertFalse(fridge.isOn());
        verify(mockDao, times(1)).update(fridge);
    }

    @Test
    void testToggleState_notFound_doesNotUpdate() {
        when(mockDao.findById(99L)).thenReturn(null);
        service.toggleState(99L);
        verify(mockDao, never()).update(any());
    }

    // getAllAppliances

    @Test
    void testGetAllAppliances() {
        List<Appliance> list = Arrays.asList(
                new Fridge("Fridge1", 150, -5),
                new Lamp("Lamp1", 60, 80)
        );
        when(mockDao.findAll()).thenReturn(list);

        List<Appliance> result = service.getAllAppliances();

        assertEquals(2, result.size());
        verify(mockDao, times(1)).findAll();
    }

    @Test
    void testGetAllAppliances_empty() {
        when(mockDao.findAll()).thenReturn(Collections.emptyList());
        List<Appliance> result = service.getAllAppliances();
        assertTrue(result.isEmpty());
    }

    // sortByPower

    @Test
    void testSortByPower() {
        List<Appliance> list = Arrays.asList(
                new Fridge("Fridge", 300, -5),
                new Lamp("Lamp", 60, 80),
                new Kettle("Kettle", 2000, 1.5)
        );
        when(mockDao.findAll()).thenReturn(list);

        List<Appliance> sorted = service.sortByPower();

        assertEquals(60,   sorted.get(0).getPower());
        assertEquals(300,  sorted.get(1).getPower());
        assertEquals(2000, sorted.get(2).getPower());
    }

    @Test
    void testSortByPower_empty() {
        when(mockDao.findAll()).thenReturn(Collections.emptyList());
        List<Appliance> result = service.sortByPower();
        assertTrue(result.isEmpty());
    }

    // findByPowerRange

    @Test
    void testFindByPowerRange_findsCorrect() {
        List<Appliance> list = Arrays.asList(
                new Fridge("Fridge", 150, -5),
                new Lamp("Lamp", 60, 80),
                new Kettle("Kettle", 2000, 1.5)
        );
        when(mockDao.findAll()).thenReturn(list);

        List<Appliance> result = service.findByPowerRange(100, 500);

        assertEquals(1, result.size());
        assertEquals("Fridge", result.get(0).getName());
    }

    @Test
    void testFindByPowerRange_noneFound() {
        List<Appliance> list = Arrays.asList(
                new Fridge("Fridge", 150, -5),
                new Lamp("Lamp", 60, 80)
        );
        when(mockDao.findAll()).thenReturn(list);

        List<Appliance> result = service.findByPowerRange(500, 1000);

        assertTrue(result.isEmpty());
    }

    @Test
    void testFindByPowerRange_allFound() {
        List<Appliance> list = Arrays.asList(
                new Fridge("Fridge", 150, -5),
                new Lamp("Lamp", 60, 80)
        );
        when(mockDao.findAll()).thenReturn(list);

        List<Appliance> result = service.findByPowerRange(0, 10000);

        assertEquals(2, result.size());
    }

    // calculateTotalPower

    @Test
    void testCalculateTotalPower_onlyOnDevices() {
        Fridge fridge = new Fridge("Fridge", 150, -5);
        fridge.turnOn();
        Lamp lamp = new Lamp("Lamp", 60, 80);
        // lamp вимкнена

        when(mockDao.findAll()).thenReturn(Arrays.asList(fridge, lamp));

        int total = service.calculateTotalPower();

        assertEquals(150, total);
    }

    @Test
    void testCalculateTotalPower_allOff() {
        when(mockDao.findAll()).thenReturn(Arrays.asList(
                new Fridge("Fridge", 150, -5),
                new Lamp("Lamp", 60, 80)
        ));

        int total = service.calculateTotalPower();

        assertEquals(0, total);
    }

    @Test
    void testCalculateTotalPower_allOn() {
        Fridge fridge = new Fridge("Fridge", 150, -5);
        fridge.turnOn();
        Kettle kettle = new Kettle("Kettle", 2000, 1.5);
        kettle.turnOn();

        when(mockDao.findAll()).thenReturn(Arrays.asList(fridge, kettle));

        int total = service.calculateTotalPower();

        assertEquals(2150, total);
    }
}