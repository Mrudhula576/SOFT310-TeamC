package test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import src.SmartDevice;

/**
 * JUnit 5 tests for src.SmartDevice.
 * Test cases TC1–TC7 follow Documentation/TestAnalysis/SmartDevice Test Analysis.docx.
 */
class SmartDeviceTest {

    // ---------- Statement / path / data-flow coverage ----------

    @Test
    @DisplayName("TC1: constructor stores all fields and getters return them (nodes 1-8)")
    void tc1_constructorAndGettersReturnStoredValues() {
        SmartDevice device = new SmartDevice("D01", "Kitchen", SmartDevice.DeviceType.LIGHTING, true);

        assertEquals("D01", device.getDeviceId());
        assertEquals("Kitchen", device.getRoomName());
        assertEquals(SmartDevice.DeviceType.LIGHTING, device.getType());
        assertTrue(device.isStatus());
    }

    @Test
    @DisplayName("TC2: setStatus(false) turns an ON device OFF (nodes 1-4, 9, 8)")
    void tc2_setStatusFalseTurnsDeviceOff() {
        SmartDevice device = new SmartDevice("D01", "Kitchen", SmartDevice.DeviceType.LIGHTING, true);

        device.setStatus(false);

        assertFalse(device.isStatus());
    }

    @Test
    @DisplayName("TC3: setStatus(true) turns an OFF device ON (nodes 1-4, 9, 8)")
    void tc3_setStatusTrueTurnsDeviceOn() {
        SmartDevice device = new SmartDevice("D01", "Kitchen", SmartDevice.DeviceType.LIGHTING, false);
        assertFalse(device.isStatus());

        device.setStatus(true);

        assertTrue(device.isStatus());
    }

    // ---------- Equivalence class partitioning (weak normal) ----------

    @Test
    @DisplayName("TC4: getType() returns each DeviceType it was created with")
    void tc4_everyDeviceTypeIsStored() {
        for (SmartDevice.DeviceType type : SmartDevice.DeviceType.values()) {
            SmartDevice device = new SmartDevice("D-" + type, "Room", type, true);
            assertEquals(type, device.getType(), "Wrong type stored for " + type);
        }
        assertEquals(4, SmartDevice.DeviceType.values().length,
                "Expected exactly HVAC, LIGHTING, SECURITY, APPLIANCE");
    }

    @Test
    @DisplayName("TC5: empty deviceId and null roomName are accepted unchanged")
    void tc5_emptyDeviceIdAndNullRoomName() {
        SmartDevice device = new SmartDevice("", null, SmartDevice.DeviceType.HVAC, false);

        assertEquals("", device.getDeviceId());
        assertNull(device.getRoomName());
        assertEquals(SmartDevice.DeviceType.HVAC, device.getType());
        assertFalse(device.isStatus());
    }

    @Test
    @DisplayName("TC6: null deviceId and empty roomName are accepted unchanged")
    void tc6_nullDeviceIdAndEmptyRoomName() {
        SmartDevice device = new SmartDevice(null, "", SmartDevice.DeviceType.APPLIANCE, true);

        assertNull(device.getDeviceId());
        assertEquals("", device.getRoomName());
        assertEquals(SmartDevice.DeviceType.APPLIANCE, device.getType());
        assertTrue(device.isStatus());
    }

    @Test
    @DisplayName("TC7: null type is accepted unchanged")
    void tc7_nullTypeIsAccepted() {
        SmartDevice device = new SmartDevice("D02", "Hall", null, true);

        assertNull(device.getType());
        assertEquals("D02", device.getDeviceId());
        assertEquals("Hall", device.getRoomName());
        assertTrue(device.isStatus());
    }
}
