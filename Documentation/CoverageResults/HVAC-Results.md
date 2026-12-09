# HVAC Coverage Results

**Tests:** `../../HVAC-System/test/test/HvacSystemTest.java`  
**Tools:** JUnit 5.11.3, IntelliJ IDEA 2026.2 "Run with Coverage" (IntelliJ IDEA coverage runner, branch coverage on), Java 25

## Test Results

All 17 JUnit test methods passed. They cover invalid and valid constructor inputs, both fan-speed limits, the unchanged-speed case, and the seven robust worst-case boundary-analysis inputs.

## Measured Coverage

| Metric | Result |
|---|---|
| Class | 100% |
| Method | 100% |
| Line | 100% |
| Branch | 100% |

These are the coverage values reported for the HVAC test run. IntelliJ does not measure paths or DU pairs, so those criteria were checked manually against `HvacSystem.java` and the tests.

## Planned vs. Actual

| Criterion | Planned | Actual | Met |
|---|---|---|---|
| Statement | 100% | 100% | Yes |
| Branch | 100% | 100% | Yes |
| Path | 100% (7 paths) | 100% | Yes |
| DU pairs | 100% (19 pairs) | 100% | Yes |
| Robust worst-case BVA | All 7 points | All 7 points | Yes |
| Loop coverage | Not applicable | Not applicable | Yes |

## Path Coverage (checked by hand)

The paths below use the node numbering in the Path and DU-Pair Check. Its constructor path model groups both invalid fan-speed outcomes into one path to the throw; TC1 and TC2 separately test values below and above the allowed range.

| Method | Path/outcome | Test | Covered |
|---|---|---|---|
| Constructor | 8→9→10: invalid fan speed; throws | TC1, TC2 (`constructorBranchTest1`, `constructorBranchTest2`) | Yes |
| Constructor | 8→9→12→13: valid fan speed; fields initialized | TC3, TC4 and adjustment tests | Yes |
| `getCurrentSetPoint()` | 16: return `currentSetPoint` | TC3 (`getCurrentSetPointTest`) | Yes |
| `getFanSpeedLevel()` | 17: return fan-speed level | TC4 (`getFanSpeedLevelTest`) and adjustment tests | Yes |
| `adjustFanSpeed()` | 20→21: `newSpeed < 1`; clamp to 1 | TC5, TC8, TC15 | Yes |
| `adjustFanSpeed()` | 20→21→22: `newSpeed > 5`; clamp to 5 | TC6, TC14, TC16 | Yes |
| `adjustFanSpeed()` | 20→21→22→23: `newSpeed` is in range; assign it | TC7, TC9–TC13, TC17 | Yes |

**7 / 7 paths covered (100%).**

## DU-Pair Coverage (checked by hand)

This table tracks definitions and their reachable uses in `HvacSystem`. The constructor's `fanSpeedLevel` parameter feeds both validation checks and, on valid input, the field assignment. Each field assignment in `adjustFanSpeed` is read by the getter in the corresponding tests.

| Variable | DU pair (definition, use) | Use | Test | Covered |
|---|---|---|---|---|
| `deviceId`, `roomName`, `status` (parameters) | (entry, 8) | c-use: passed to `SmartDevice` | TC3 (3 pairs) | Yes |
| `fanSpeedLevel` (parameter) | (entry, 9) | p-use: constructor validation | TC1 (true), TC3 (false) | Yes |
| `fanSpeedLevel` (parameter) | (entry, 13) | c-use: field assignment | TC4 | Yes |
| `currentSetPoint` (parameter) | (entry, 12) | c-use: field assignment | TC3 | Yes |
| `currentSetPoint` (field) | (12, 16) | c-use: getter return | TC3 | Yes |
| `fanSpeedLevel` (field) | (13, 17) | c-use: getter return | TC4 | Yes |
| `fanSpeedLevel` (field) | (13, 20) | c-use: `adjustFanSpeed` calculation | TC5 | Yes |
| `fanSpeedLevel` (field) | (21, 17) | c-use: getter return after lower clamp | TC5 | Yes |
| `fanSpeedLevel` (field) | (22, 17) | c-use: getter return after upper clamp | TC6 | Yes |
| `fanSpeedLevel` (field) | (23, 17) | c-use: getter return after in-range assignment | TC7 | Yes |
| `fanSpeedLevel` (field) | (21, 20) | c-use: next `adjustFanSpeed` call | TC15 | Yes |
| `fanSpeedLevel` (field) | (22, 20) | c-use: next `adjustFanSpeed` call | TC16 | Yes |
| `fanSpeedLevel` (field) | (23, 20) | c-use: next `adjustFanSpeed` call | TC17 | Yes |
| `boost` (parameter) | (entry, 20) | c-use: `newSpeed` calculation | TC5 | Yes |
| `newSpeed` | (20, 21) | p-use: first condition | TC5 (true), TC6 (false) | Yes |
| `newSpeed` | (20, 22) | p-use: second condition | TC6 (true), TC7 (false) | Yes |
| `newSpeed` | (20, 23) | c-use: in-range assignment | TC7 | Yes |

**19 / 19 DU pairs covered (100%).** The three sequential tests cover the pairs that were previously missing: each assignment on lines 21, 22, and 23 is read at line 20 by a subsequent call.

## Robust Worst-Case BVA

The analysis varies `boost` from -3 through 3 with an initial fan-speed level of 3. Each of the seven data points is present in the test suite:

| Initial level | `boost` | Expected final level | Test | Covered |
|---:|---:|---:|---|---|
| 3 | -3 | 1 | `robustWorstCaseTest1` | Yes |
| 3 | -2 | 1 | `robustWorstCaseTest2` | Yes |
| 3 | -1 | 2 | `robustWorstCaseTest3` | Yes |
| 3 | 0 | 3 | `robustWorstCaseTest4` | Yes |
| 3 | 1 | 4 | `robustWorstCaseTest5` | Yes |
| 3 | 2 | 5 | `robustWorstCaseTest6` | Yes |
| 3 | 3 | 5 | `robustWorstCaseTest7` | Yes |

**7 / 7 BVA points covered (100%).**

## Summary

The measured coverage meets the analysis goals: all statements, branches, and methods execute; all seven paths in the supplied path model are covered; and all 19 DU pairs are exercised. TC15–TC17 close the three DU-pair gaps by using the lower-clamp, upper-clamp, and in-range result in a later `adjustFanSpeed` call. The seven BVA inputs verify behavior below, at, between, and above the effective fan-speed limits. This matches the companion SensorReading analysis, which reports all paths and 6 / 6 DU pairs covered.

The constructor calls `SmartDevice`'s constructor before validating the fan speed. This report's coverage figures and manual path/data-flow analysis concern `HvacSystem`; they do not establish coverage of every method in the superclass.