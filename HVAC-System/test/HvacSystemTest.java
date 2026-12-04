package test;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import src.HvacSystem;

import static org.junit.jupiter.api.Assertions.*;

class HvacSystemTest {
    @Test
    @DisplayName("TC 1: constructor Branch (condition true), ensuring an exception gets thrown when fanSpeedLevel is below 1.")
    public void constructorBranchTest1() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> {
                    HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 0);
                }
        );
        assertTrue(exception.getMessage().contains("Fan speed level must be between 1 and 5."));
    }

    @Test
    @DisplayName("TC 2: constructor Branch (condition true), ensuring an exception gets thrown when fanSpeedLevel is above 5.")
    public void constructorBranchTest2() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> {
                    HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 6);
                }
        );
        assertTrue(exception.getMessage().contains("Fan speed level must be between 1 and 5."));
    }

    @Test
    @DisplayName("TC 3: constructor Branch (condition false), ensuring the currentSetPoint gets saved correctly on valid input, ensure getCurrentSetPoint returns correct value")
    public void getCurrentSetPointTest() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        double actualLevel = hvacSystem.getCurrentSetPoint();
        assertEquals(22.0, actualLevel);
    }

    @Test
    @DisplayName("TC 4: ensuring the fanSpeedLevel gets saved correctly on valid input, ensure getFanSpeedLevel returns correct value")
    public void getFanSpeedLevelTest() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        int actualLevel = hvacSystem.getFanSpeedLevel();
        assertEquals(3, actualLevel);
    }

    @Test
    @DisplayName("TC 5: adjustFanSpeed Branch test, if condition true")
    public void adjustFanSpeedBranchTest1() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        hvacSystem.adjustFanSpeed(-5);
        int actualLevel = hvacSystem.getFanSpeedLevel();
        assertEquals(1, actualLevel);
    }

    @Test
    @DisplayName("TC 6: adjustFanSpeed Branch test, else if condition true")
    public void adjustFanSpeedBranchTest2() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        hvacSystem.adjustFanSpeed(5);
        int actualLevel = hvacSystem.getFanSpeedLevel();
        assertEquals(5, actualLevel);
    }

    @Test
    @DisplayName("TC 7: adjustFanSpeed Branch test, default case")
    public void adjustFanSpeedBranchTest3() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        int preLevel = hvacSystem.getFanSpeedLevel();
        hvacSystem.adjustFanSpeed(0);
        int postLevel = hvacSystem.getFanSpeedLevel();
        assertEquals(preLevel, postLevel);
    }

    @Test
    @DisplayName("TC 8: adjustFanSpeed robust worst case, under lower boundary")
    public void robustWorstCaseTest1() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        hvacSystem.adjustFanSpeed(-3);
        int actualLevel = hvacSystem.getFanSpeedLevel();
        assertEquals(1, actualLevel);
    }

    @Test
    @DisplayName("TC 9: adjustFanSpeed robust worst case, lower boundary")
    public void robustWorstCaseTest2() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        hvacSystem.adjustFanSpeed(-2);
        int actualLevel = hvacSystem.getFanSpeedLevel();
        assertEquals(1, actualLevel);
    }

    @Test
    @DisplayName("TC 10: adjustFanSpeed robust worst case, over lower boundary")
    public void robustWorstCaseTest3() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        hvacSystem.adjustFanSpeed(-1);
        int actualLevel = hvacSystem.getFanSpeedLevel();
        assertEquals(2, actualLevel);
    }

    @Test
    @DisplayName("TC 11: adjustFanSpeed robust worst case, between boundaries")
    public void robustWorstCaseTest4() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        hvacSystem.adjustFanSpeed(0);
        int actualLevel = hvacSystem.getFanSpeedLevel();
        assertEquals(3, actualLevel);
    }

    @Test
    @DisplayName("TC 12: adjustFanSpeed robust worst case, under upper boundary")
    public void robustWorstCaseTest5() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        hvacSystem.adjustFanSpeed(1);
        int actualLevel = hvacSystem.getFanSpeedLevel();
        assertEquals(4, actualLevel);
    }

    @Test
    @DisplayName("TC 13: adjustFanSpeed robust worst case, upper boundary")
    public void robustWorstCaseTest6() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        hvacSystem.adjustFanSpeed(2);
        int actualLevel = hvacSystem.getFanSpeedLevel();
        assertEquals(5, actualLevel);
    }

    @Test
    @DisplayName("TC 14: adjustFanSpeed robust worst case, over upper boundary")
    public void robustWorstCaseTest7() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        hvacSystem.adjustFanSpeed(3);
        int actualLevel = hvacSystem.getFanSpeedLevel();
        assertEquals(5, actualLevel);
    }

    @Test
    @DisplayName("TC 15: fanSpeedLevel DU-Testing, 21-20")
    public void fanSpeedLevelTest1() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        hvacSystem.adjustFanSpeed(-5);
        assertEquals(1, hvacSystem.getFanSpeedLevel());
        hvacSystem.adjustFanSpeed(1);
        assertEquals(2, hvacSystem.getFanSpeedLevel());
    }

    @Test
    @DisplayName("TC 16: fanSpeedLevel DU-Testing, 22-20")
    public void fanSpeedLevelTest2() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        hvacSystem.adjustFanSpeed(5);
        assertEquals(5, hvacSystem.getFanSpeedLevel());
        hvacSystem.adjustFanSpeed(-1);
        assertEquals(4, hvacSystem.getFanSpeedLevel());
    }

    @Test
    @DisplayName("TC 17: fanSpeedLevel DU-Testing, 23-20")
    public void fanSpeedLevelTest3() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        hvacSystem.adjustFanSpeed(1);
        assertEquals(4, hvacSystem.getFanSpeedLevel());
        hvacSystem.adjustFanSpeed(-1);
        assertEquals(3, hvacSystem.getFanSpeedLevel());
    }
}