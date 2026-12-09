package test;

import src.AutomationRule;
import src.SensorReading;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 tests for AutomationRule.evaluateEmergencyCoolingTrigger.
 * Test cases follow Documentation/TestAnalysis/AutomationRule Test Analysis.docx.
 * Spec: valid T in [-40, 60], H in [0, 100]; trigger if T > 35 OR (T >= 30 AND H >= 80).
 *
 * Equivalence classes:
 *   Temp: T1 < -40 (invalid) | T2 [-40,30) | T3 [30,35] | T4 (35,60] | T5 > 60 (invalid)
 *   Hum : H1 < 0 (invalid)   | H2 [0,80)   | H3 [80,100] | H4 > 100 (invalid)
 */
class AutomationRuleTest {

    private final AutomationRule rule = new AutomationRule();

    /** Builds a reading with the given temperature and humidity and evaluates the rule. */
    private boolean eval(double t, double h) {
        return rule.evaluateEmergencyCoolingTrigger(new SensorReading(t, h, 0.0));
    }

    // ---------- Strong Robust ECP: 5 temperature classes x 4 humidity classes = 20 cases ----------

    @Test
    @DisplayName("EC-01: T=20, H=50 - does not trigger")
    void ec01_temp20Hum50() {
        assertFalse(eval(20, 50));
    }

    @Test
    @DisplayName("EC-02: T=20, H=90 - does not trigger")
    void ec02_temp20Hum90() {
        assertFalse(eval(20, 90));
    }

    @Test
    @DisplayName("EC-03: T=32, H=50 - does not trigger")
    void ec03_temp32Hum50() {
        assertFalse(eval(32, 50));
    }

    @Test
    @DisplayName("EC-04: T=32, H=90 - triggers")
    void ec04_temp32Hum90() {
        assertTrue(eval(32, 90));
    }

    @Test
    @DisplayName("EC-05: T=45, H=50 - triggers")
    void ec05_temp45Hum50() {
        assertTrue(eval(45, 50));
    }

    @Test
    @DisplayName("EC-06: T=45, H=90 - triggers")
    void ec06_temp45Hum90() {
        assertTrue(eval(45, 90));
    }

    @Test
    @DisplayName("EC-07: T=-50, H=-10 - temperature error")
    void ec07_tempMinus50HumMinus10() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(-50, -10));
        assertTrue(e.getMessage().startsWith("Temperature"));
    }

    @Test
    @DisplayName("EC-08: T=-50, H=50 - temperature error")
    void ec08_tempMinus50Hum50() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(-50, 50));
        assertTrue(e.getMessage().startsWith("Temperature"));
    }

    @Test
    @DisplayName("EC-09: T=-50, H=90 - temperature error")
    void ec09_tempMinus50Hum90() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(-50, 90));
        assertTrue(e.getMessage().startsWith("Temperature"));
    }

    @Test
    @DisplayName("EC-10: T=-50, H=110 - temperature error")
    void ec10_tempMinus50Hum110() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(-50, 110));
        assertTrue(e.getMessage().startsWith("Temperature"));
    }

    @Test
    @DisplayName("EC-11: T=70, H=-10 - temperature error")
    void ec11_temp70HumMinus10() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(70, -10));
        assertTrue(e.getMessage().startsWith("Temperature"));
    }

    @Test
    @DisplayName("EC-12: T=70, H=50 - temperature error")
    void ec12_temp70Hum50() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(70, 50));
        assertTrue(e.getMessage().startsWith("Temperature"));
    }

    @Test
    @DisplayName("EC-13: T=70, H=90 - temperature error")
    void ec13_temp70Hum90() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(70, 90));
        assertTrue(e.getMessage().startsWith("Temperature"));
    }

    @Test
    @DisplayName("EC-14: T=70, H=110 - temperature error")
    void ec14_temp70Hum110() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(70, 110));
        assertTrue(e.getMessage().startsWith("Temperature"));
    }

    @Test
    @DisplayName("EC-15: T=20, H=-10 - humidity error")
    void ec15_temp20HumMinus10() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(20, -10));
        assertTrue(e.getMessage().startsWith("Humidity"));
    }

    @Test
    @DisplayName("EC-16: T=32, H=-10 - humidity error")
    void ec16_temp32HumMinus10() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(32, -10));
        assertTrue(e.getMessage().startsWith("Humidity"));
    }

    @Test
    @DisplayName("EC-17: T=45, H=-10 - humidity error")
    void ec17_temp45HumMinus10() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(45, -10));
        assertTrue(e.getMessage().startsWith("Humidity"));
    }

    @Test
    @DisplayName("EC-18: T=20, H=110 - humidity error")
    void ec18_temp20Hum110() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(20, 110));
        assertTrue(e.getMessage().startsWith("Humidity"));
    }

    @Test
    @DisplayName("EC-19: T=32, H=110 - humidity error")
    void ec19_temp32Hum110() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(32, 110));
        assertTrue(e.getMessage().startsWith("Humidity"));
    }

    @Test
    @DisplayName("EC-20: T=45, H=110 - humidity error")
    void ec20_temp45Hum110() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(45, 110));
        assertTrue(e.getMessage().startsWith("Humidity"));
    }

    // ---------- Robust BVA: domain edges and internal thresholds 30, 35, 80 (step 0.01) ----------

    @Test
    @DisplayName("BVA-01: T=-40.00, H=50 - does not trigger")
    void bva01_tempMinus40_00Hum50() {
        assertFalse(eval(-40.00, 50));
    }

    @Test
    @DisplayName("BVA-02: T=-39.99, H=50 - does not trigger")
    void bva02_tempMinus39_99Hum50() {
        assertFalse(eval(-39.99, 50));
    }

    @Test
    @DisplayName("BVA-03: T=59.99, H=50 - triggers")
    void bva03_temp59_99Hum50() {
        assertTrue(eval(59.99, 50));
    }

    @Test
    @DisplayName("BVA-04: T=60.00, H=50 - triggers")
    void bva04_temp60_00Hum50() {
        assertTrue(eval(60.00, 50));
    }

    @Test
    @DisplayName("BVA-05: T=29.99, H=90 - does not trigger")
    void bva05_temp29_99Hum90() {
        assertFalse(eval(29.99, 90));
    }

    @Test
    @DisplayName("BVA-06: T=30.00, H=90 - triggers")
    void bva06_temp30_00Hum90() {
        assertTrue(eval(30.00, 90));
    }

    @Test
    @DisplayName("BVA-07: T=30.01, H=90 - triggers")
    void bva07_temp30_01Hum90() {
        assertTrue(eval(30.01, 90));
    }

    @Test
    @DisplayName("BVA-08: T=34.99, H=50 - does not trigger")
    void bva08_temp34_99Hum50() {
        assertFalse(eval(34.99, 50));
    }

    @Test
    @DisplayName("BVA-09: T=35.00, H=50 - does not trigger")
    void bva09_temp35_00Hum50() {
        assertFalse(eval(35.00, 50));
    }

    @Test
    @DisplayName("BVA-10: T=35.01, H=50 - triggers")
    void bva10_temp35_01Hum50() {
        assertTrue(eval(35.01, 50));
    }

    @Test
    @DisplayName("BVA-11: T=32, H=0.00 - does not trigger")
    void bva11_temp32Hum0_00() {
        assertFalse(eval(32, 0.00));
    }

    @Test
    @DisplayName("BVA-12: T=32, H=0.01 - does not trigger")
    void bva12_temp32Hum0_01() {
        assertFalse(eval(32, 0.01));
    }

    @Test
    @DisplayName("BVA-13: T=32, H=99.99 - triggers")
    void bva13_temp32Hum99_99() {
        assertTrue(eval(32, 99.99));
    }

    @Test
    @DisplayName("BVA-14: T=32, H=100.00 - triggers")
    void bva14_temp32Hum100_00() {
        assertTrue(eval(32, 100.00));
    }

    @Test
    @DisplayName("BVA-15: T=32, H=79.99 - does not trigger")
    void bva15_temp32Hum79_99() {
        assertFalse(eval(32, 79.99));
    }

    @Test
    @DisplayName("BVA-16: T=32, H=80.00 - triggers")
    void bva16_temp32Hum80_00() {
        assertTrue(eval(32, 80.00));
    }

    @Test
    @DisplayName("BVA-17: T=32, H=80.01 - triggers")
    void bva17_temp32Hum80_01() {
        assertTrue(eval(32, 80.01));
    }

    @Test
    @DisplayName("BVA-18: T=30.00, H=80.00 - triggers")
    void bva18_temp30_00Hum80_00() {
        assertTrue(eval(30.00, 80.00));
    }

    @Test
    @DisplayName("BVA-19: T=35.00, H=79.99 - does not trigger")
    void bva19_temp35_00Hum79_99() {
        assertFalse(eval(35.00, 79.99));
    }

    @Test
    @DisplayName("BVA-20: T=-40.01, H=50 - throws")
    void bva20_tempMinus40_01Hum50() {
        assertThrows(IllegalArgumentException.class, () -> eval(-40.01, 50));
    }

    @Test
    @DisplayName("BVA-21: T=60.01, H=50 - throws")
    void bva21_temp60_01Hum50() {
        assertThrows(IllegalArgumentException.class, () -> eval(60.01, 50));
    }

    @Test
    @DisplayName("BVA-22: T=32, H=-0.01 - throws")
    void bva22_temp32HumMinus0_01() {
        assertThrows(IllegalArgumentException.class, () -> eval(32, -0.01));
    }

    @Test
    @DisplayName("BVA-23: T=32, H=100.01 - throws")
    void bva23_temp32Hum100_01() {
        assertThrows(IllegalArgumentException.class, () -> eval(32, 100.01));
    }

    // ---------- Robust worst-case BVA: 7 x 7 = 49 cases ----------

    @Test
    @DisplayName("WC-01: T=-40.01, H=-0.01 - temperature error")
    void wc01_tempMinus40_01HumMinus0_01() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(-40.01, -0.01));
        assertTrue(e.getMessage().startsWith("Temperature"));
    }

    @Test
    @DisplayName("WC-02: T=-40.01, H=0 - temperature error")
    void wc02_tempMinus40_01Hum0() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(-40.01, 0));
        assertTrue(e.getMessage().startsWith("Temperature"));
    }

    @Test
    @DisplayName("WC-03: T=-40.01, H=0.01 - temperature error")
    void wc03_tempMinus40_01Hum0_01() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(-40.01, 0.01));
        assertTrue(e.getMessage().startsWith("Temperature"));
    }

    @Test
    @DisplayName("WC-04: T=-40.01, H=50 - temperature error")
    void wc04_tempMinus40_01Hum50() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(-40.01, 50));
        assertTrue(e.getMessage().startsWith("Temperature"));
    }

    @Test
    @DisplayName("WC-05: T=-40.01, H=99.99 - temperature error")
    void wc05_tempMinus40_01Hum99_99() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(-40.01, 99.99));
        assertTrue(e.getMessage().startsWith("Temperature"));
    }

    @Test
    @DisplayName("WC-06: T=-40.01, H=100 - temperature error")
    void wc06_tempMinus40_01Hum100() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(-40.01, 100));
        assertTrue(e.getMessage().startsWith("Temperature"));
    }

    @Test
    @DisplayName("WC-07: T=-40.01, H=100.01 - temperature error")
    void wc07_tempMinus40_01Hum100_01() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(-40.01, 100.01));
        assertTrue(e.getMessage().startsWith("Temperature"));
    }

    @Test
    @DisplayName("WC-08: T=-40, H=-0.01 - humidity error")
    void wc08_tempMinus40HumMinus0_01() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(-40, -0.01));
        assertTrue(e.getMessage().startsWith("Humidity"));
    }

    @Test
    @DisplayName("WC-09: T=-40, H=0 - does not trigger")
    void wc09_tempMinus40Hum0() {
        assertFalse(eval(-40, 0));
    }

    @Test
    @DisplayName("WC-10: T=-40, H=0.01 - does not trigger")
    void wc10_tempMinus40Hum0_01() {
        assertFalse(eval(-40, 0.01));
    }

    @Test
    @DisplayName("WC-11: T=-40, H=50 - does not trigger")
    void wc11_tempMinus40Hum50() {
        assertFalse(eval(-40, 50));
    }

    @Test
    @DisplayName("WC-12: T=-40, H=99.99 - does not trigger")
    void wc12_tempMinus40Hum99_99() {
        assertFalse(eval(-40, 99.99));
    }

    @Test
    @DisplayName("WC-13: T=-40, H=100 - does not trigger")
    void wc13_tempMinus40Hum100() {
        assertFalse(eval(-40, 100));
    }

    @Test
    @DisplayName("WC-14: T=-40, H=100.01 - humidity error")
    void wc14_tempMinus40Hum100_01() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(-40, 100.01));
        assertTrue(e.getMessage().startsWith("Humidity"));
    }

    @Test
    @DisplayName("WC-15: T=-39.99, H=-0.01 - humidity error")
    void wc15_tempMinus39_99HumMinus0_01() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(-39.99, -0.01));
        assertTrue(e.getMessage().startsWith("Humidity"));
    }

    @Test
    @DisplayName("WC-16: T=-39.99, H=0 - does not trigger")
    void wc16_tempMinus39_99Hum0() {
        assertFalse(eval(-39.99, 0));
    }

    @Test
    @DisplayName("WC-17: T=-39.99, H=0.01 - does not trigger")
    void wc17_tempMinus39_99Hum0_01() {
        assertFalse(eval(-39.99, 0.01));
    }

    @Test
    @DisplayName("WC-18: T=-39.99, H=50 - does not trigger")
    void wc18_tempMinus39_99Hum50() {
        assertFalse(eval(-39.99, 50));
    }

    @Test
    @DisplayName("WC-19: T=-39.99, H=99.99 - does not trigger")
    void wc19_tempMinus39_99Hum99_99() {
        assertFalse(eval(-39.99, 99.99));
    }

    @Test
    @DisplayName("WC-20: T=-39.99, H=100 - does not trigger")
    void wc20_tempMinus39_99Hum100() {
        assertFalse(eval(-39.99, 100));
    }

    @Test
    @DisplayName("WC-21: T=-39.99, H=100.01 - humidity error")
    void wc21_tempMinus39_99Hum100_01() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(-39.99, 100.01));
        assertTrue(e.getMessage().startsWith("Humidity"));
    }

    @Test
    @DisplayName("WC-22: T=10, H=-0.01 - humidity error")
    void wc22_temp10HumMinus0_01() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(10, -0.01));
        assertTrue(e.getMessage().startsWith("Humidity"));
    }

    @Test
    @DisplayName("WC-23: T=10, H=0 - does not trigger")
    void wc23_temp10Hum0() {
        assertFalse(eval(10, 0));
    }

    @Test
    @DisplayName("WC-24: T=10, H=0.01 - does not trigger")
    void wc24_temp10Hum0_01() {
        assertFalse(eval(10, 0.01));
    }

    @Test
    @DisplayName("WC-25: T=10, H=50 - does not trigger")
    void wc25_temp10Hum50() {
        assertFalse(eval(10, 50));
    }

    @Test
    @DisplayName("WC-26: T=10, H=99.99 - does not trigger")
    void wc26_temp10Hum99_99() {
        assertFalse(eval(10, 99.99));
    }

    @Test
    @DisplayName("WC-27: T=10, H=100 - does not trigger")
    void wc27_temp10Hum100() {
        assertFalse(eval(10, 100));
    }

    @Test
    @DisplayName("WC-28: T=10, H=100.01 - humidity error")
    void wc28_temp10Hum100_01() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(10, 100.01));
        assertTrue(e.getMessage().startsWith("Humidity"));
    }

    @Test
    @DisplayName("WC-29: T=59.99, H=-0.01 - humidity error")
    void wc29_temp59_99HumMinus0_01() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(59.99, -0.01));
        assertTrue(e.getMessage().startsWith("Humidity"));
    }

    @Test
    @DisplayName("WC-30: T=59.99, H=0 - triggers")
    void wc30_temp59_99Hum0() {
        assertTrue(eval(59.99, 0));
    }

    @Test
    @DisplayName("WC-31: T=59.99, H=0.01 - triggers")
    void wc31_temp59_99Hum0_01() {
        assertTrue(eval(59.99, 0.01));
    }

    @Test
    @DisplayName("WC-32: T=59.99, H=50 - triggers")
    void wc32_temp59_99Hum50() {
        assertTrue(eval(59.99, 50));
    }

    @Test
    @DisplayName("WC-33: T=59.99, H=99.99 - triggers")
    void wc33_temp59_99Hum99_99() {
        assertTrue(eval(59.99, 99.99));
    }

    @Test
    @DisplayName("WC-34: T=59.99, H=100 - triggers")
    void wc34_temp59_99Hum100() {
        assertTrue(eval(59.99, 100));
    }

    @Test
    @DisplayName("WC-35: T=59.99, H=100.01 - humidity error")
    void wc35_temp59_99Hum100_01() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(59.99, 100.01));
        assertTrue(e.getMessage().startsWith("Humidity"));
    }

    @Test
    @DisplayName("WC-36: T=60, H=-0.01 - humidity error")
    void wc36_temp60HumMinus0_01() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(60, -0.01));
        assertTrue(e.getMessage().startsWith("Humidity"));
    }

    @Test
    @DisplayName("WC-37: T=60, H=0 - triggers")
    void wc37_temp60Hum0() {
        assertTrue(eval(60, 0));
    }

    @Test
    @DisplayName("WC-38: T=60, H=0.01 - triggers")
    void wc38_temp60Hum0_01() {
        assertTrue(eval(60, 0.01));
    }

    @Test
    @DisplayName("WC-39: T=60, H=50 - triggers")
    void wc39_temp60Hum50() {
        assertTrue(eval(60, 50));
    }

    @Test
    @DisplayName("WC-40: T=60, H=99.99 - triggers")
    void wc40_temp60Hum99_99() {
        assertTrue(eval(60, 99.99));
    }

    @Test
    @DisplayName("WC-41: T=60, H=100 - triggers")
    void wc41_temp60Hum100() {
        assertTrue(eval(60, 100));
    }

    @Test
    @DisplayName("WC-42: T=60, H=100.01 - humidity error")
    void wc42_temp60Hum100_01() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(60, 100.01));
        assertTrue(e.getMessage().startsWith("Humidity"));
    }

    @Test
    @DisplayName("WC-43: T=60.01, H=-0.01 - temperature error")
    void wc43_temp60_01HumMinus0_01() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(60.01, -0.01));
        assertTrue(e.getMessage().startsWith("Temperature"));
    }

    @Test
    @DisplayName("WC-44: T=60.01, H=0 - temperature error")
    void wc44_temp60_01Hum0() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(60.01, 0));
        assertTrue(e.getMessage().startsWith("Temperature"));
    }

    @Test
    @DisplayName("WC-45: T=60.01, H=0.01 - temperature error")
    void wc45_temp60_01Hum0_01() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(60.01, 0.01));
        assertTrue(e.getMessage().startsWith("Temperature"));
    }

    @Test
    @DisplayName("WC-46: T=60.01, H=50 - temperature error")
    void wc46_temp60_01Hum50() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(60.01, 50));
        assertTrue(e.getMessage().startsWith("Temperature"));
    }

    @Test
    @DisplayName("WC-47: T=60.01, H=99.99 - temperature error")
    void wc47_temp60_01Hum99_99() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(60.01, 99.99));
        assertTrue(e.getMessage().startsWith("Temperature"));
    }

    @Test
    @DisplayName("WC-48: T=60.01, H=100 - temperature error")
    void wc48_temp60_01Hum100() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(60.01, 100));
        assertTrue(e.getMessage().startsWith("Temperature"));
    }

    @Test
    @DisplayName("WC-49: T=60.01, H=100.01 - temperature error")
    void wc49_temp60_01Hum100_01() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> eval(60.01, 100.01));
        assertTrue(e.getMessage().startsWith("Temperature"));
    }

    // ---------- Basis paths TC1–TC8 (cyclomatic complexity 8) ----------

    @Test
    @DisplayName("TC1: temperature below -40 throws")
    void p1_tempBelowMin() {
        assertThrows(IllegalArgumentException.class, () -> eval(-50, 50));
    }

    @Test
    @DisplayName("TC2: temperature above 60 throws")
    void p2_tempAboveMax() {
        assertThrows(IllegalArgumentException.class, () -> eval(70, 50));
    }

    @Test
    @DisplayName("TC3: humidity below 0 throws")
    void p3_humBelowMin() {
        assertThrows(IllegalArgumentException.class, () -> eval(20, -10));
    }

    @Test
    @DisplayName("TC4: humidity above 100 throws")
    void p4_humAboveMax() {
        assertThrows(IllegalArgumentException.class, () -> eval(20, 110));
    }

    @Test
    @DisplayName("TC5: T > 35 triggers (T=40, H=10)")
    void p5_tempAbove35() {
        assertTrue(eval(40, 10));
    }

    @Test
    @DisplayName("TC6: T >= 30 and H >= 80 triggers (T=32, H=90)")
    void p6_hotAndHumid() {
        assertTrue(eval(32, 90));
    }

    @Test
    @DisplayName("TC7: T >= 30 and H < 80 does not trigger (T=32, H=50)")
    void p7_hotNotHumid() {
        assertFalse(eval(32, 50));
    }

    @Test
    @DisplayName("TC8: T < 30 does not trigger (T=25, H=90)")
    void p8_notHot() {
        assertFalse(eval(25, 90));
    }

    // ---------- MC/DC TC9–TC11: each condition changes the outcome on its own ----------

    @Test
    @DisplayName("TC9: T >= 30 decides alone (32, 90 -> true; 29, 90 -> false)")
    void mcdc_tempIndependent() {
        assertTrue(eval(32, 90));
        assertFalse(eval(29, 90));
    }

    @Test
    @DisplayName("TC10: H >= 80 decides alone (32, 90 -> true; 32, 79 -> false)")
    void mcdc_humidityIndependent() {
        assertTrue(eval(32, 90));
        assertFalse(eval(32, 79));
    }

    @Test
    @DisplayName("TC11: T > 35 decides alone (36, 50 -> true; 35, 50 -> false)")
    void mcdc_over35Independent() {
        assertTrue(eval(36, 50));
        assertFalse(eval(35, 50));
    }

    // ---------- Special values (TC12, TC13). NaN is not covered by the requirements, so it is not tested. ----------

    @Test
    @DisplayName("TC12: positive and negative infinity are rejected")
    void tc12_infinitiesRejected() {
        assertThrows(IllegalArgumentException.class, () -> eval(Double.POSITIVE_INFINITY, 50));
        assertThrows(IllegalArgumentException.class, () -> eval(Double.NEGATIVE_INFINITY, 50));
    }

    @Test
    @DisplayName("TC13: null reading is rejected")
    void tc13_nullReadingRejected() {
        // Spec is silent; we only require it does not silently return a result.
        assertThrows(RuntimeException.class, () -> rule.evaluateEmergencyCoolingTrigger(null));
    }

    // ---------- Mockito mock tests ----------

    SensorReading reading = Mockito.mock(SensorReading.class);

    @Test
    @DisplayName("TC14: mocked 32.5°C and 85% humidity reading triggers emergency cooling")
    void tc14_mockedHotHumidTriggers() {
        Mockito.when(reading.getTemperatureCelsius()).thenReturn(32.5);
        Mockito.when(reading.getHumidityPercentage()).thenReturn(85.0);

        assertTrue(rule.evaluateEmergencyCoolingTrigger(reading));
    }

    @Test
    @DisplayName("TC15: mocked 25°C and 90% humidity reading does not trigger")
    void tc15_mockedNotHotDoesNotTrigger() {
        Mockito.when(reading.getTemperatureCelsius()).thenReturn(25.0);
        Mockito.when(reading.getHumidityPercentage()).thenReturn(90.0);

        assertFalse(rule.evaluateEmergencyCoolingTrigger(reading));
    }

    @Test
    @DisplayName("TC16: verify temperature and humidity are each read 3 times (2 range checks + 1 assignment)")
    void tc16_verifyInteraction() {
        Mockito.when(reading.getTemperatureCelsius()).thenReturn(32.5);
        Mockito.when(reading.getHumidityPercentage()).thenReturn(85.0);

        rule.evaluateEmergencyCoolingTrigger(reading);

        Mockito.verify(reading, Mockito.times(3)).getTemperatureCelsius();
        Mockito.verify(reading, Mockito.times(3)).getHumidityPercentage();
    }

    @Test
    @DisplayName("TC17: verify power consumption is never read")
    void tc17_verifyNoUnexpectedInteraction() {
        Mockito.when(reading.getTemperatureCelsius()).thenReturn(32.5);
        Mockito.when(reading.getHumidityPercentage()).thenReturn(85.0);

        rule.evaluateEmergencyCoolingTrigger(reading);

        Mockito.verify(reading, Mockito.never()).getPowerConsumptionWatts();
    }

    @Test
    @DisplayName("TC18: invalid temperature throws before humidity is read")
    void tc18_invalidTemperatureStopsEarly() {
        Mockito.when(reading.getTemperatureCelsius()).thenReturn(70.0);

        assertThrows(IllegalArgumentException.class, () -> rule.evaluateEmergencyCoolingTrigger(reading));
        Mockito.verify(reading, Mockito.never()).getHumidityPercentage();
    }
}
