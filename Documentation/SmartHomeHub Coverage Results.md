# SmartHomeHub Coverage Results

**Tests:** `../HVAC-System/src/SmartHomeHubTest.java`
**Tools:** JUnit 5.11.3, JaCoCo 0.8.14, Java 25

## Test Results

All 12 test cases (TC1–TC12) from the analysis doc were implemented, and all 12 passed.

## Measured Coverage

| Metric | Result |
|---|---|
| Lines | 15 / 15 (100%) |
| Branches | 10 / 10 (100%) |
| Instructions | 60 / 60 (100%) |
| Methods | 4 / 4 (100%) |

## Planned vs. Actual

| Criterion | Planned | Actual | Met |
|---|---|---|---|
| Statement | 100% | 100% | Yes |
| Branch | 100% (5 decisions) | 100% (10 / 10 edges) | Yes |
| Loop | 0, 1, 2, 25, 49, 50 iterations | All six run | Yes |
| Path | 4 constructor paths + 3 basis paths | All covered | Yes |
| DU pairs | 100% | 100% | Yes |
| ECP classes | All | All | Yes |
| BVA (list size) | 0, 1, 2, 25, 49, 50, 51 | All tested | Yes |

JaCoCo doesn't measure paths or DU pairs, so those were checked against the test cases by hand. The 51-iteration loop case can't be reached because the constructor rejects 51 devices, which TC3 confirms.

## Summary

The measured coverage matches the plan exactly, with no gaps, so no extra tests are needed. TC1–TC3 cover each way the constructor can reject a list, TC4–TC9 cover the active-device loop from 0 to 50 devices, and TC10–TC12 confirm that the hub passes bills and sensor readings through to `EnergyTariff` and `AutomationRule` correctly. The tests also showed that the hub doesn't copy the device list it's given. It keeps the caller's list, so changing that list later gets around the 1–50 limit, as TC9 shows when clearing the list drops the count to 0. A `null` device inside the list isn't caught either: the constructor accepts it, but `getActiveDeviceCount()` then crashes with a `NullPointerException`. Finally, the hub creates its own `EnergyTariff` and `AutomationRule` and they can't be swapped out, so the tests use the real classes instead of test doubles.
