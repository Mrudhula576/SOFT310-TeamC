# SensorReading Coverage Results

**Tests:** `../../HVAC-System/test/test/SensorReadingTest.java`  
**Tools:** JUnit 5.11.3, IntelliJ IDEA 2026.2 "Run with Coverage" (IntelliJ IDEA coverage runner, branch coverage on), Java 25

## Test Results

All 3 test methods passed. The setup creates one `SensorReading` containing temperature `20.0`, humidity `45.0`, and power consumption `650.0`; each test checks that its corresponding getter returns the supplied value.

## Measured Coverage

| Metric | Result |
|---|---|
| Class | 100% |
| Method | 100% |
| Line | 100% |
| Branch | None in the class |

IntelliJ does not report path or DU-pair coverage, so these criteria were checked manually against `SensorReading.java` and the tests.

## Planned vs. Actual

| Criterion | Planned | Actual | Met |
|---|---|---|---|
| Statement | 100% | 100% | Yes |
| Path | 100% (4 paths) | 100% | Yes |
| DU pairs | 100% (6 pairs) | 100% | Yes |
| Branch, loop, BVA | Not applicable | Not applicable | Yes |
| Valid-range testing | Not implemented in this class | Not applicable | N/A |

## Path Coverage (checked by hand)

The constructor and getters contain no decisions or loops. Each method has one straight-line path, and the setup plus three getter tests execute all four paths.

| Method | Path | Test | Covered |
|---|---|---|---|
| Constructor | Assign all three parameters to their fields | `setup` | Yes |
| `getTemperatureCelsius()` | Return `temperatureCelsius` | `getTemperatureCelsiusTest` | Yes |
| `getHumidityPercentage()` | Return `humidityPercentage` | `getHumidityPercentageTest` | Yes |
| `getPowerConsumptionWatts()` | Return `powerConsumptionWatts` | `getPowerConsumptionWats` | Yes |

**4 / 4 paths covered (100%).**

## DU-Pair Coverage (checked by hand)

Each constructor parameter defines one field, and each getter reads that field. The three tests exercise all six definition-use pairs.

| Variable | DU pair (definition → use) | Test | Covered |
|---|---|---|---|
| `temperatureCelsius` (parameter) | Constructor entry → field assignment | `setup` | Yes |
| `humidityPercentage` (parameter) | Constructor entry → field assignment | `setup` | Yes |
| `powerConsumptionWatts` (parameter) | Constructor entry → field assignment | `setup` | Yes |
| `temperatureCelsius` (field) | Constructor assignment → getter return | `getTemperatureCelsiusTest` | Yes |
| `humidityPercentage` (field) | Constructor assignment → getter return | `getHumidityPercentageTest` | Yes |
| `powerConsumptionWatts` (field) | Constructor assignment → getter return | `getPowerConsumptionWats` | Yes |

**6 / 6 DU pairs covered (100%).**

## Summary

The measured results match the analysis: the constructor and all three getters are fully covered, with no branches or loops in this class. The tests verify that supplied values are stored and returned unchanged.

Although the fields document expected temperature, humidity, and power ranges, `SensorReading` does not validate those ranges. The tests therefore demonstrate correct storage and retrieval for representative values, not range validation. As noted in the original analysis, validation would need to be added here (or enforced by a caller) before boundary-value tests could verify it.