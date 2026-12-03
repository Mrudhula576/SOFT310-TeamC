package test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import src.DeviceSchedule;
import src.HvacSystem;
import src.Main;
import src.SensorReading;
import src.SmartDevice;
import src.SmartHomeHub;

/**
 * JUnit 5 integration tests for src.Main.
 *
 * Main has no logic of its own: it wires SmartDevice, HvacSystem, SmartHomeHub,
 * EnergyTariff, DeviceSchedule, SensorReading and AutomationRule together and
 * prints the results. These tests therefore check
 *   (a) the whole demo end to end, by running main() and checking its output (IT1-IT3, IT13), and
 *   (b) each interface Main relies on, using the same objects and values Main uses,
 *       plus the neighbouring values around each decision (IT4-IT12).
 * Unit-level behaviour of each class is covered by that class's own test file and
 * is not repeated here.
 */
class MainIntegrationTest {

    private final PrintStream originalOut = System.out;
    private final Locale originalLocale = Locale.getDefault();
    private ByteArrayOutputStream captured;

    @BeforeEach
    void captureOutput() {
        // printf("%.2f") follows the default locale; pin it so "$47.50" is not printed as "$47,50".
        Locale.setDefault(Locale.US);
        captured = new ByteArrayOutputStream();
        System.setOut(new PrintStream(captured, true, StandardCharsets.UTF_8));
    }

    @AfterEach
    void restoreOutput() {
        System.setOut(originalOut);
        Locale.setDefault(originalLocale);
    }

    private String runMain() {
        Main.main(new String[0]);
        // Normalise Windows line endings so the checks work on every OS.
        return captured.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }

    /** The same three devices Main builds: light ON, appliance OFF, HVAC ON. */
    private static List<SmartDevice> mainDevices(HvacSystem hvac) {
        List<SmartDevice> list = new ArrayList<>();
        list.add(new SmartDevice("DEV-101", "Living Room", SmartDevice.DeviceType.LIGHTING, true));
        list.add(new SmartDevice("DEV-102", "Kitchen", SmartDevice.DeviceType.APPLIANCE, false));
        list.add(hvac);
        return list;
    }

    private static HvacSystem mainHvac() {
        return new HvacSystem("DEV-103", "Master Bedroom", true, 22.5, 3);
    }

    // ---------- End to end: run Main.main ----------

    @Test
    @DisplayName("IT1: main() runs to completion without throwing")
    void it1_mainRunsToCompletion() {
        String out = runMain();
        assertAll(
                () -> assertTrue(out.startsWith("=== Smart Home & Energy Management System Demo ===")),
                () -> assertTrue(out.trim().endsWith("=== Smart Home Demo Complete ===")));
    }

    @Test
    @DisplayName("IT2: main() prints the expected result of every integrated component")
    void it2_mainPrintsExpectedResults() {
        String out = runMain();
        assertAll(
                // SmartDevice / HvacSystem (subclass) construction and getters
                () -> assertTrue(out.contains("Device Initialized: DEV-103 in Master Bedroom (Status: ON, SetPoint: 22.5"), out),
                () -> assertTrue(out.contains(", Fan Level: 3)"), out),
                // SmartHomeHub counts the ON light and the ON HvacSystem, not the OFF appliance
                () -> assertTrue(out.contains("Smart Home Hub active with 2 running devices."), out),
                // SmartHomeHub -> EnergyTariff: 350 kWh is tier 2 -> 10.00 + 250 * 0.15 = 47.50
                () -> assertTrue(out.contains("Monthly Consumption: 350.0 kWh"), out),
                () -> assertTrue(out.contains("Calculated Utility Bill: $47.50"), out),
                // DeviceSchedule overnight span 22 -> 6, checked at 23
                () -> assertTrue(out.contains("Checking schedule at hour 23: Is within operating window? true"), out),
                () -> assertTrue(out.contains("Scheduled Target Temperature: 19"), out),
                // SensorReading -> SmartHomeHub -> AutomationRule: 32.5 C and 85 % humidity triggers
                () -> assertTrue(out.contains("Temp: 32.5"), out),
                () -> assertTrue(out.contains("Humidity: 85.0%, Power: 3400.0W"), out),
                () -> assertTrue(out.contains("Emergency Cooling Trigger Activated? true"), out),
                // HvacSystem.adjustFanSpeed: 3 + 2 = 5 (upper limit, no clamping needed)
                () -> assertTrue(out.contains("Current Fan Speed: 3"), out),
                () -> assertTrue(out.contains("Adjusted Fan Speed (Boost +2): 5"), out));
    }

    @Test
    @DisplayName("IT3: main() prints the six demo sections in order")
    void it3_sectionsInOrder() {
        String out = runMain();
        int init = out.indexOf("Device Initialized:");
        int hub = out.indexOf("Smart Home Hub active");
        int billing = out.indexOf("--- Energy Consumption & Billing ---");
        int schedule = out.indexOf("--- Device Scheduling ---");
        int sensors = out.indexOf("--- Automation & Environmental Sensors ---");
        int hvac = out.indexOf("--- HVAC Dynamic Controls ---");
        assertAll(
                () -> assertTrue(init >= 0 && init < hub),
                () -> assertTrue(hub < billing),
                () -> assertTrue(billing < schedule),
                () -> assertTrue(schedule < sensors),
                () -> assertTrue(sensors < hvac));
    }

    // ---------- SmartHomeHub <-> SmartDevice / HvacSystem ----------

    @Test
    @DisplayName("IT4: hub treats an HvacSystem as a SmartDevice when counting active devices")
    void it4_hubCountsHvacSubclass() {
        HvacSystem hvac = mainHvac();
        SmartHomeHub hub = new SmartHomeHub(mainDevices(hvac));
        assertEquals(2, hub.getActiveDeviceCount());

        hvac.setStatus(false);              // turning the HVAC off is seen through the hub
        assertEquals(1, hub.getActiveDeviceCount());
    }

    @Test
    @DisplayName("IT5: adjusting the HVAC fan does not change its ON status or the hub's count")
    void it5_fanAdjustDoesNotAffectHub() {
        HvacSystem hvac = mainHvac();
        SmartHomeHub hub = new SmartHomeHub(mainDevices(hvac));
        hvac.adjustFanSpeed(2);
        assertAll(
                () -> assertEquals(5, hvac.getFanSpeedLevel()),
                () -> assertTrue(hvac.isStatus()),
                () -> assertEquals(SmartDevice.DeviceType.HVAC, hvac.getType()),
                () -> assertEquals(2, hub.getActiveDeviceCount()));
    }

    // ---------- SmartHomeHub -> EnergyTariff ----------

    @Test
    @DisplayName("IT6: hub returns the tariff's bill for one value in each tier (incl. Main's 350 kWh)")
    void it6_hubBillAcrossTiers() {
        SmartHomeHub hub = new SmartHomeHub(mainDevices(mainHvac()));
        assertAll(
                () -> assertEquals(5.00, hub.computeTotalSystemBill(50.0), 1e-9),    // tier 1
                () -> assertEquals(47.50, hub.computeTotalSystemBill(350.0), 1e-9),  // tier 2 (Main)
                () -> assertEquals(95.00, hub.computeTotalSystemBill(600.0), 1e-9)); // tier 3
    }

    @Test
    @DisplayName("IT7: an invalid reading rejected by EnergyTariff is passed up through the hub")
    void it7_hubPropagatesTariffException() {
        SmartHomeHub hub = new SmartHomeHub(mainDevices(mainHvac()));
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> hub.computeTotalSystemBill(-1.0)),
                () -> assertThrows(IllegalArgumentException.class, () -> hub.computeTotalSystemBill(10000.1)));
    }

    // ---------- SensorReading -> SmartHomeHub -> AutomationRule ----------

    @Test
    @DisplayName("IT8: Main's critical reading (32.5 C, 85 %) triggers emergency cooling through the hub")
    void it8_mainReadingTriggers() {
        SmartHomeHub hub = new SmartHomeHub(mainDevices(mainHvac()));
        assertTrue(hub.checkSystemEmergencyStatus(new SensorReading(32.5, 85.0, 3400.0)));
    }

    @Test
    @DisplayName("IT9: hub returns each AutomationRule outcome for readings near Main's values")
    void it9_hubEmergencyOutcomes() {
        SmartHomeHub hub = new SmartHomeHub(mainDevices(mainHvac()));
        assertAll(
                () -> assertFalse(hub.checkSystemEmergencyStatus(new SensorReading(32.5, 79.9, 3400.0))), // humidity too low
                () -> assertFalse(hub.checkSystemEmergencyStatus(new SensorReading(29.9, 85.0, 3400.0))), // temp too low
                () -> assertTrue(hub.checkSystemEmergencyStatus(new SensorReading(35.1, 0.0, 3400.0))));  // temp alone
    }

    @Test
    @DisplayName("IT10: an out-of-range reading rejected by AutomationRule is passed up through the hub")
    void it10_hubPropagatesRuleException() {
        SmartHomeHub hub = new SmartHomeHub(mainDevices(mainHvac()));
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> hub.checkSystemEmergencyStatus(new SensorReading(60.1, 50.0, 3400.0))),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> hub.checkSystemEmergencyStatus(new SensorReading(30.0, 100.1, 3400.0))));
    }

    // ---------- DeviceSchedule (as used by Main) ----------

    // Only Main's own values; the schedule's boundary hours are covered by TestDeviceSchedule.
    @Test
    @DisplayName("IT11: Main's overnight schedule 22 -> 6 includes hour 23 and targets 19")
    void it11_overnightSchedule() {
        DeviceSchedule night = new DeviceSchedule(22, 6, 19);
        assertAll(
                () -> assertTrue(night.isWithinSchedule(23)),
                () -> assertEquals(19, night.getTargetTemperature()));
    }

    // ---------- HvacSystem fan control (as used by Main) ----------

    // Only Main's own values; fan clamping at 1 and 5 is covered by HvacSystemTest.
    @Test
    @DisplayName("IT12: Main's +2 boost takes the fan from 3 to 5")
    void it12_mainFanBoost() {
        HvacSystem hvac = mainHvac();
        assertEquals(3, hvac.getFanSpeedLevel());
        hvac.adjustFanSpeed(2);
        assertEquals(5, hvac.getFanSpeedLevel());
    }

    // ---------- End to end: exact output ----------

    @Test
    @DisplayName("IT13: main() output matches the expected text exactly (format, blank lines, units)")
    void it13_outputMatchesExpectedText() {
        String expected = """
                === Smart Home & Energy Management System Demo ===

                Device Initialized: DEV-103 in Master Bedroom (Status: ON, SetPoint: 22.5°C, Fan Level: 3)
                Smart Home Hub active with 2 running devices.

                --- Energy Consumption & Billing ---
                Monthly Consumption: 350.0 kWh
                Calculated Utility Bill: $47.50

                --- Device Scheduling ---
                Checking schedule at hour 23: Is within operating window? true
                Scheduled Target Temperature: 19°C

                --- Automation & Environmental Sensors ---
                Sensor Telemetry -> Temp: 32.5°C, Humidity: 85.0%, Power: 3400.0W
                Emergency Cooling Trigger Activated? true

                --- HVAC Dynamic Controls ---
                Current Fan Speed: 3
                Adjusted Fan Speed (Boost +2): 5

                === Smart Home Demo Complete ===
                """;
        assertEquals(expected, runMain());
    }
}
