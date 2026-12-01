package test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import src.EnergyTariff;
import src.SensorReading;
import src.SmartDevice;
import src.SmartHomeHub;

/**
 * JUnit 5 tests for src.SmartHomeHub.
 * Test cases TC1–TC12 follow Documentation/src.SmartHomeHub Test Analysis.docx.
 */
class SmartHomeHubTest {

    /** Builds a mutable list of {@code total} devices; the first {@code on} are ON, the rest OFF. */
    private static List<SmartDevice> devices(int total, int on) {
        List<SmartDevice> list = new ArrayList<>();
        for (int i = 0; i < total; i++) {
            list.add(new SmartDevice("D" + i, "Room" + i, SmartDevice.DeviceType.LIGHTING, i < on));
        }
        return list;
    }

    // ---------- Constructor: invalid device lists ----------

    @Test
    @DisplayName("TC1: null device list is rejected (nodes 1-4)")
    void tc1_nullListThrows() {
        assertThrows(IllegalArgumentException.class, () -> new SmartHomeHub(null));
    }

    @Test
    @DisplayName("TC2: empty device list is rejected - BVA min-1 (nodes 1-2-4)")
    void tc2_emptyListThrows() {
        assertThrows(IllegalArgumentException.class, () -> new SmartHomeHub(new ArrayList<>()));
    }

    @Test
    @DisplayName("TC3: 51 devices is rejected - BVA max+1 (nodes 1-2-3-4)")
    void tc3_fiftyOneDevicesThrows() {
        List<SmartDevice> list = devices(51, 0);
        assertThrows(IllegalArgumentException.class, () -> new SmartHomeHub(list));
    }

    // ---------- Constructor (valid) + getActiveDeviceCount ----------

    @Test
    @DisplayName("TC4: 1 device ON - BVA min, loop once, count = 1")
    void tc4_oneDeviceOn() {
        SmartHomeHub hub = new SmartHomeHub(devices(1, 1));
        assertEquals(1, hub.getActiveDeviceCount());
    }

    @Test
    @DisplayName("TC5: 2 devices (ON, OFF) - BVA min+1, loop twice, count = 1")
    void tc5_twoDevicesOneOn() {
        SmartHomeHub hub = new SmartHomeHub(devices(2, 1));
        assertEquals(1, hub.getActiveDeviceCount());
    }

    @Test
    @DisplayName("TC6: 25 devices (10 ON, 15 OFF) - BVA nominal, count = 10")
    void tc6_twentyFiveDevicesTenOn() {
        SmartHomeHub hub = new SmartHomeHub(devices(25, 10));
        assertEquals(10, hub.getActiveDeviceCount());
    }

    @Test
    @DisplayName("TC7: 49 devices all OFF - BVA max-1, count = 0")
    void tc7_fortyNineDevicesAllOff() {
        SmartHomeHub hub = new SmartHomeHub(devices(49, 0));
        assertEquals(0, hub.getActiveDeviceCount());
    }

    @Test
    @DisplayName("TC8: 50 devices all ON - BVA max, count = 50")
    void tc8_fiftyDevicesAllOn() {
        SmartHomeHub hub = new SmartHomeHub(devices(50, 50));
        assertEquals(50, hub.getActiveDeviceCount());
    }

    @Test
    @DisplayName("TC9: clearing the original list after construction - loop runs 0 times, count = 0")
    void tc9_listClearedAfterConstruction() {
        List<SmartDevice> list = devices(1, 1);
        SmartHomeHub hub = new SmartHomeHub(list);

        list.clear(); // the hub keeps the caller's list, not a copy

        assertEquals(0, hub.getActiveDeviceCount());
    }

    // ---------- Integration with EnergyTariff and src.AutomationRule ----------

    @Test
    @DisplayName("TC10: computeTotalSystemBill(250) = 32.50, same as EnergyTariff")
    void tc10_billForTwoHundredFiftyKWh() {
        SmartHomeHub hub = new SmartHomeHub(devices(1, 1));

        double bill = hub.computeTotalSystemBill(250.0);

        assertEquals(32.50, bill, 1e-9);
        assertEquals(new EnergyTariff().calculateBill(250.0), bill, 1e-9);
    }

    @Test
    @DisplayName("TC11: 32.5°C and 85% humidity triggers emergency cooling")
    void tc11_emergencyTriggered() {
        SmartHomeHub hub = new SmartHomeHub(devices(1, 1));
        assertTrue(hub.checkSystemEmergencyStatus(new SensorReading(32.5, 85.0, 3400.0)));
    }

    @Test
    @DisplayName("TC12: 25°C and 50% humidity does not trigger emergency cooling")
    void tc12_emergencyNotTriggered() {
        SmartHomeHub hub = new SmartHomeHub(devices(1, 1));
        assertFalse(hub.checkSystemEmergencyStatus(new SensorReading(25.0, 50.0, 1000.0)));
    }
}
