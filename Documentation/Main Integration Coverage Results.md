# Main Integration Test Coverage Results

**Tests:** `../HVAC-System/test/test/MainIntegrationTest.java`
**Tools:** JUnit 5.8.1, IntelliJ IDEA "Run with Coverage" (IntelliJ IDEA coverage runner) on the whole suite; the report is in `../HVAC-System/coverageReport/index.html`. Only `MainIntegrationTest` runs `Main`, so its numbers are the integration tests' alone.

## Approach

`Main` has no logic of its own. It builds the devices, the hub, a schedule and a sensor reading, then prints the result of each call. So the tests check the class in two ways:

- **End to end (IT1–IT3, IT13):** run `Main.main()`, capture what it prints, and check each printed result, the order of the six demo sections, and (IT13) the exact text.
- **Interfaces (IT4–IT12):** check each connection `Main` relies on, using the same objects and values `Main` uses, plus the values on either side of each decision where the decision is made through the hub. `DeviceSchedule` and `HvacSystem` are checked with `Main`'s values only, because their boundaries are covered by their own unit tests.

Each class's own unit tests are not repeated here.

| Interface | Tests | What is checked |
|---|---|---|
| `SmartHomeHub` ↔ `SmartDevice` / `HvacSystem` | IT4, IT5 | The hub counts an `HvacSystem` as a device, sees status changes, and fan changes don't affect the count |
| `SmartHomeHub` → `EnergyTariff` | IT6, IT7 | One bill per tier (50, 350, 600 kWh) and invalid readings (-1, 10000.1) throw through the hub |
| `SensorReading` → `SmartHomeHub` → `AutomationRule` | IT8–IT10 | Main's reading (32.5 °C, 85 %) triggers, nearby readings give each outcome, and out-of-range readings throw through the hub |
| `DeviceSchedule` (overnight 22 → 6) | IT11 | Main's hour 23 is inside the window and the target temperature is 19 |
| `HvacSystem.adjustFanSpeed` | IT12 | Main's +2 boost takes the fan from 3 to 5 |

## Test Results

All 13 integration tests (IT1–IT13) passed.

## Measured Coverage of `Main`

| Metric | Result |
|---|---|
| Class | 100% |
| Method | 1 / 2 (`main` covered; the default constructor is not) |
| Line | 40 / 41 (97.6%) |
| Branch | 1 / 2 (50%) |

The two gaps can't be reached by running `main()`:

1. **The `"OFF"` branch on line 19** (`isStatus() ? "ON" : "OFF"`). `Main` always creates the bedroom HVAC as ON, so only the `"ON"` branch can run. Covering `"OFF"` would mean changing `Main`.
2. **The default constructor on line 6.** Java adds it automatically and `Main` never creates an instance of itself. Calling `new Main()` in a test would raise the number but test nothing.

## Coverage of the Other Classes from the Integration Tests Alone

IntelliJ's report runs the whole suite, so it can't show this. These numbers come from JaCoCo 0.8.13, running `MainIntegrationTest` on its own through Gradle.

| Class | Lines | Branches |
|---|---|---|
| `EnergyTariff` | 8 / 8 | 8 / 8 |
| `SmartDevice` | 11 / 11 | no branches |
| `SensorReading` | 8 / 8 | no branches |
| `AutomationRule` | 10 / 10 | 12 / 14 |
| `SmartHomeHub` | 14 / 15 | 7 / 10 |
| `HvacSystem` | 12 / 13 | 4 / 8 |
| `DeviceSchedule` | 11 / 15 | 10 / 26 |

Full branch coverage of these classes isn't a goal of the integration tests: their own unit tests cover that. The gaps that remain are input checks that `Main`'s values never reach, such as invalid hours in `DeviceSchedule` or an empty device list in `SmartHomeHub`.

## Planned vs. Actual

| Criterion | Planned | Actual | Met |
|---|---|---|---|
| `main()` runs end to end | Completes and prints all six sections in order | Yes (IT1, IT3) | Yes |
| Printed results | Every computed value Main prints is correct | All 12 checked (IT2) | Yes |
| Exact output | The printed text matches exactly, including format and blank lines | Yes (IT13) | Yes |
| Interfaces | Each of the 5 connections Main uses | All 5 tested (IT4–IT12) | Yes |
| Error passing | Errors from `EnergyTariff` and `AutomationRule` reach the caller through the hub | Yes (IT7, IT10) | Yes |
| Statement coverage of `Main` | 100% of reachable lines | 40 / 40 reachable (97.6% overall) | Yes |
| Branch coverage of `Main` | 100% of reachable branches | 1 / 1 reachable (50% overall) | Yes |

## Summary

All 13 integration tests pass and every reachable line and branch in `Main` is covered. The remaining line and branch can't be reached without changing `Main`. The tests showed that the classes work together as `Main` expects: the hub treats `HvacSystem` as a `SmartDevice`, and it passes bills, sensor readings and their errors through to `EnergyTariff` and `AutomationRule` without changing them. No new defects were found. The two `SmartHomeHub` issues already reported in Mrudhula576/SOFT310-TeamC#4 (the device list is not copied, and a `null` device in the list isn't caught) don't affect `Main`, because it never changes its device list and never adds a `null` device.

### Running the tests

The tests pin the default locale to `Locale.US` while they run, so `printf("%.2f")` prints `$47.50` and not `$47,50` on machines set to another locale. They also convert Windows line endings, so they pass on every OS.
