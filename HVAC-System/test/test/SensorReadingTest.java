package test;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import src.SensorReading;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SensorReadingTest {
    static SensorReading sensorReading;

    @BeforeAll
    static public void setup() {
        sensorReading = new SensorReading(20.0,45.0,650.0);
    }

    @Test
    @DisplayName("TC 1: getTemperatureCelsius returns the correct value.")
    public void getTemperatureCelsiusTest() {
        double actual = sensorReading.getTemperatureCelsius();
        assertEquals(20.0, actual);
    }

    @Test
    @DisplayName("TC 2: getHumidityPercentage returns the correct value.")
    public void getHumidityPercentageTest() {
        double actual = sensorReading.getHumidityPercentage();
        assertEquals(45.0, actual);
    }

    @Test
    @DisplayName("TC 3: getPowerConsumption returns the correct value.")
    public void getPowerConsumptionWats() {
        double actual = sensorReading.getPowerConsumptionWatts();
        assertEquals(650.0, actual);
    }
}