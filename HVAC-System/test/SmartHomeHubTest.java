package test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
<<<<<<< HEAD:HVAC-System/SmartHomeHubTest.java
import org.mockito.Mockito;

/**
 * JUnit 5 tests for SmartHomeHub.
 * Test cases TC1–TC12 follow Documentation/SmartHomeHub Test Analysis.docx.
 * TC13–TC18 use Mockito mocks for SmartDevice, List and SensorReading.
=======
import src.EnergyTariff;
import src.SensorReading;
import src.SmartDevice;
import src.SmartHomeHub;

/**
 * JUnit 5 tests for src.SmartHomeHub.
 * Test cases TC1–TC12 follow Documentation/src.SmartHomeHub Test Analysis.docx.
>>>>>>> origin/main:HVAC-System/test/SmartHomeHubTest.java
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

    // ---------- Mockito mock tests ----------

    SmartDevice deviceOn = Mockito.mock(SmartDevice.class);
    SmartDevice deviceOff = Mockito.mock(SmartDevice.class);

    @Test
    @DisplayName("TC13: mocked devices (ON, OFF) - count = 1")
    void tc13_mockedDevicesCount() {
        Mockito.when(deviceOn.isStatus()).thenReturn(true);
        Mockito.when(deviceOff.isStatus()).thenReturn(false);

        SmartHomeHub hub = new SmartHomeHub(List.of(deviceOn, deviceOff));
        assertEquals(1, hub.getActiveDeviceCount());
    }

    @Test
    @DisplayName("TC14: verify isStatus() is called once per device")
    void tc14_verifyInteraction() {
        new SmartHomeHub(List.of(deviceOn, deviceOff)).getActiveDeviceCount();

        Mockito.verify(deviceOn, Mockito.times(1)).isStatus();
        Mockito.verify(deviceOff, Mockito.times(1)).isStatus();
    }

    @Test
    @DisplayName("TC15: verify no other device methods are called")
    void tc15_verifyNoUnexpectedInteraction() {
        new SmartHomeHub(List.of(deviceOn)).getActiveDeviceCount();

        Mockito.verify(deviceOn).isStatus();
        Mockito.verifyNoMoreInteractions(deviceOn);
    }

    @Test
    @DisplayName("TC16: mocked list with size 51 is rejected")
    void tc16_mockedListOverFifty() {
        List<SmartDevice> mockedList = Mockito.mock(List.class);
        Mockito.when(mockedList.size()).thenReturn(51);

        assertThrows(IllegalArgumentException.class, () -> new SmartHomeHub(mockedList));
    }

    @Test
    @DisplayName("TC17: device that throws is not handled by the hub")
    void tc17_throwException() {
        Mockito.when(deviceOn.isStatus()).thenThrow(NullPointerException.class);

        SmartHomeHub hub = new SmartHomeHub(List.of(deviceOn));
        assertThrows(NullPointerException.class, hub::getActiveDeviceCount);
    }

    @Test
    @DisplayName("TC18: mocked 32.5°C and 85% humidity reading triggers emergency cooling")
    void tc18_mockedSensorReading() {
        SensorReading reading = Mockito.mock(SensorReading.class);
        Mockito.when(reading.getTemperatureCelsius()).thenReturn(32.5);
        Mockito.when(reading.getHumidityPercentage()).thenReturn(85.0);

        SmartHomeHub hub = new SmartHomeHub(List.of(deviceOn));
        assertTrue(hub.checkSystemEmergencyStatus(reading));
    }
}
