# SmartHomeHub Coverage Results

**Tests:** `../../HVAC-System/test/test/SmartHomeHubTest.java`
**Tools:** JUnit 5.11.3, Mockito 5, IntelliJ IDEA 2026.2 "Run with Coverage" (IntelliJ IDEA coverage runner, branch coverage on), Java 25

## Test Results

All 12 test cases (TC1–TC12) from the analysis doc were implemented, plus six Mockito tests (TC13–TC18). All 18 passed.

## Measured Coverage

| Metric | Result |
|---|---|
| Class | 100% |
| Method | 100% |
| Line | 100% |
| Branch | 100% |

## Planned vs. Actual

| Criterion | Planned | Actual | Met |
|---|---|---|---|
| Statement | 100% | 100% | Yes |
| Branch | 100% (5 decisions) | 100% | Yes |
| Loop | 0, 1, 2, 25, 49, 50 iterations | All six run | Yes |
| Path | 4 constructor paths + 3 basis paths | All covered | Yes |
| DU pairs | 100% | 100% | Yes |
| ECP classes | All | All | Yes |
| BVA (list size) | 0, 1, 2, 25, 49, 50, 51 | All tested | Yes |

IntelliJ's coverage runner doesn't measure paths or DU pairs, so those were checked against the test cases by hand, in the two tables below. The 51-iteration loop case can't be reached because the constructor rejects 51 devices, which TC3 confirms.

## Path Coverage (checked by hand)

Node numbers follow `../TestAnalysis/SmartHomeHub Test Analysis.docx`: 1–3 are the three checks in the constructor's `if`, 4 the `throw`, 5–7 the assignments, 8 `computeTotalSystemBill()`, 9 `checkSystemEmergencyStatus()`, and 10–14 `getActiveDeviceCount()` (10 `count = 0`, 11 the loop, 12 `isStatus()`, 13 `count++`, 14 `return`).

| Method | Path | Test | Covered |
|---|---|---|---|
| Constructor | 1→4 (null list) | TC1 | Yes |
| Constructor | 1→2→4 (empty list) | TC2 | Yes |
| Constructor | 1→2→3→4 (51 devices) | TC3, TC16 | Yes |
| Constructor | 1→2→3→5→6→7 (valid list) | TC4 | Yes |
| `computeTotalSystemBill()` | 8 | TC10 | Yes |
| `checkSystemEmergencyStatus()` | 9 | TC11, TC12, TC18 | Yes |
| `getActiveDeviceCount()` | 10→11→14 (loop skipped) | TC9 | Yes |
| `getActiveDeviceCount()` | 10→11→12→13→11→14 (device ON) | TC4, TC13 | Yes |
| `getActiveDeviceCount()` | 10→11→12→11→…→14 (device OFF) | TC5, TC7, TC13 | Yes |

**9 / 9 planned paths covered (100%).** The loop has too many paths to test every one, because each list size and ON/OFF mix is a different path. These are its 3 basis paths (cyclomatic complexity 3), and TC4–TC9 also run it 0, 1, 2, 25, 49 and 50 times.

## DU-Pair Coverage (checked by hand)

| Variable | DU pair (def, use) | Use type | Test | Covered |
|---|---|---|---|---|
| `connectedDevices` (parameter) | (entry, 1) | p-use | TC1 | Yes |
| `connectedDevices` (parameter) | (entry, 2) | p-use | TC2 | Yes |
| `connectedDevices` (parameter) | (entry, 3) | p-use | TC3 | Yes |
| `connectedDevices` (parameter) | (entry, 5) | c-use | TC4 | Yes |
| `this.connectedDevices` | (5, 11) | c-use | TC4 | Yes |
| `energyTariff` | (6, 8) | c-use | TC10 | Yes |
| `automationRule` | (7, 9) | c-use | TC11 | Yes |
| `count` | (10, 13) | c-use | TC4 | Yes |
| `count` | (10, 14) | c-use | TC7, TC9 | Yes |
| `count` | (13, 13) | c-use | TC6, TC8 | Yes |
| `count` | (13, 14) | c-use | TC4 | Yes |
| `device` | (11, 12) | p-use, both edges | TC4 (true), TC5 (false) | Yes |
| `totalKWh` (parameter) | (entry, 8) | c-use | TC10 | Yes |
| `reading` (parameter) | (entry, 9) | c-use | TC11 | Yes |

**14 / 14 DU pairs covered (100% all-uses).**

## Summary

The measured coverage matches the plan exactly, with no gaps, so no extra tests are needed. TC1–TC3 cover each way the constructor can reject a list, TC4–TC9 cover the active-device loop from 0 to 50 devices, and TC10–TC12 confirm that the hub passes bills and sensor readings through to `EnergyTariff` and `AutomationRule` correctly. The tests also showed that the hub doesn't copy the device list it's given. It keeps the caller's list, so changing that list later gets around the 1–50 limit, as TC9 shows when clearing the list drops the count to 0. A `null` device inside the list isn't caught either: the constructor accepts it, but `getActiveDeviceCount()` then crashes with a `NullPointerException`. Finally, the hub creates its own `EnergyTariff` and `AutomationRule` and they can't be swapped out, so the tests use the real classes instead of test doubles.
