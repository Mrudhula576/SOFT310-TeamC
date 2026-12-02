package test;

import org.junit.jupiter.api.Test;
import src.HvacSystem;

import static org.junit.jupiter.api.Assertions.*;

class HvacSystemTest {
    @Test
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
    public void constructorStatementTest3() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        double actualLevel = hvacSystem.getCurrentSetPoint();
        assertEquals(22.0, actualLevel);
    }

    @Test
    public void constructorStatementTest4() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        int actualLevel = hvacSystem.getFanSpeedLevel();
        assertEquals(3, actualLevel);
    }

    @Test
    public void adjustFanSpeedBranchTest1() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        hvacSystem.adjustFanSpeed(-5);
        int actualLevel = hvacSystem.getFanSpeedLevel();
        assertEquals(1, actualLevel);
    }

    @Test
    public void adjustFanSpeedBranchTest2() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        hvacSystem.adjustFanSpeed(5);
        int actualLevel = hvacSystem.getFanSpeedLevel();
        assertEquals(5, actualLevel);
    }

    @Test
    public void adjustFanSpeedBranchTest3() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        int preLevel = hvacSystem.getFanSpeedLevel();
        hvacSystem.adjustFanSpeed(0);
        int postLevel = hvacSystem.getFanSpeedLevel();
        assertEquals(preLevel, postLevel);
    }

    @Test
    public void robustWorstCaseTest1() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        hvacSystem.adjustFanSpeed(-3);
        int actualLevel = hvacSystem.getFanSpeedLevel();
        assertEquals(1, actualLevel);
    }

    @Test
    public void robustWorstCaseTest2() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        hvacSystem.adjustFanSpeed(-2);
        int actualLevel = hvacSystem.getFanSpeedLevel();
        assertEquals(1, actualLevel);
    }

    @Test
    public void robustWorstCaseTest3() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        hvacSystem.adjustFanSpeed(-1);
        int actualLevel = hvacSystem.getFanSpeedLevel();
        assertEquals(2, actualLevel);
    }

    @Test
    public void robustWorstCaseTest4() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        hvacSystem.adjustFanSpeed(0);
        int actualLevel = hvacSystem.getFanSpeedLevel();
        assertEquals(3, actualLevel);
    }

    @Test
    public void robustWorstCaseTest5() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        hvacSystem.adjustFanSpeed(1);
        int actualLevel = hvacSystem.getFanSpeedLevel();
        assertEquals(4, actualLevel);
    }

    @Test
    public void robustWorstCaseTest6() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        hvacSystem.adjustFanSpeed(2);
        int actualLevel = hvacSystem.getFanSpeedLevel();
        assertEquals(5, actualLevel);
    }

    @Test
    public void robustWorstCaseTest7() {
        HvacSystem hvacSystem = new HvacSystem("123", "bath", false, 22.0, 3);
        hvacSystem.adjustFanSpeed(3);
        int actualLevel = hvacSystem.getFanSpeedLevel();
        assertEquals(5, actualLevel);
    }
}