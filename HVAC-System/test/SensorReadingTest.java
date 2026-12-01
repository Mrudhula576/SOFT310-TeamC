package test;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;
import src.SensorReading;

import static org.junit.jupiter.api.Assertions.assertEquals;

@RunWith(JUnit4.class)
class SensorReadingTest {
    static SensorReading sensorReading;

    @BeforeAll
    static public void setup() {
        sensorReading = new SensorReading(20.0,45.0,650.0);
    }

    @Test
    public void getTemperatureCelsiusTest() {
        double actual = sensorReading.getTemperatureCelsius();
        assertEquals(20.0, actual);
    }

    @Test
    public void getHumidityPercentageTest() {
        double actual = sensorReading.getHumidityPercentage();
        assertEquals(45.0, actual);
    }

    @Test
    public void getPowerConsumptionWats() {
        double actual = sensorReading.getPowerConsumptionWatts();
        assertEquals(650.0, actual);
    }

}