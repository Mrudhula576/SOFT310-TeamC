# HVAC Coverage Results

**Tests:** `../HVAC-System/test/HvacSystemTest.java`  
**Tools:** JUnit 5.11.3, IntelliJ IDEA 2026.2 "Run with Coverage" (IntelliJ IDEA coverage runner, branch coverage on), Java 25

## Test Results

All 14 JUnit test methods passed. They cover invalid and valid constructor inputs, both fan-speed limits, the unchanged-speed case, and the seven robust worst-case boundary-analysis inputs. The test display names label two separate adjustment tests as TC6; the results below identify those tests by behavior to avoid ambiguity.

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
| Path | 100% (8 paths) | 100% | Yes |
| DU pairs | 100% (14 pairs) | 100% | Yes |
| Robust worst-case BVA | All 7 points | All 7 points | Yes |
| Loop coverage | Not applicable | Not applicable | Yes |

## Path Coverage (checked by hand)

The paths below cover the constructor validation outcomes, both getters, and the three outcomes of `adjustFanSpeed`. The constructor's two validation checks are short-circuited by `||`; the lower invalid input, upper invalid input, and valid input exercise all three evaluation paths.

| Method | Path/outcome | Test | Covered |
|---|---|---|---|
| Constructor | `fanSpeedLevel < 1` is true; throws | `constructorBranchTest1` | Yes |
| Constructor | First condition false, `fanSpeedLevel > 5` true; throws | `constructorBranchTest2` | Yes |
| Constructor | Both conditions false; fields initialized | `getCurrentSetPointTest`, `getFanSpeedLevelTest`, and adjustment tests | Yes |
| `getCurrentSetPoint()` | Return `currentSetPoint` | `getCurrentSetPointTest` | Yes |
| `getFanSpeedLevel()` | Return `fanSpeedLevel` | `getFanSpeedLevelTest` and adjustment tests | Yes |
| `adjustFanSpeed()` | `newSpeed < 1`; clamp to 1 | `adjustFanSpeedBranchTest1`, `robustWorstCaseTest1`–`robustWorstCaseTest3` | Yes |
| `adjustFanSpeed()` | `newSpeed >= 1` and `newSpeed > 5`; clamp to 5 | `adjustFanSpeedBranchTest2`, `robustWorstCaseTest6`–`robustWorstCaseTest7` | Yes |
| `adjustFanSpeed()` | Neither comparison is true; assign `newSpeed` | `adjustFanSpeedBranchTest3`, `robustWorstCaseTest4`–`robustWorstCaseTest5` | Yes |

**8 / 8 paths covered (100%).**

## DU-Pair Coverage (checked by hand)

This table tracks definitions and their reachable uses in `HvacSystem`. The constructor's `fanSpeedLevel` parameter feeds both validation checks and, on valid input, the field assignment. Each field assignment in `adjustFanSpeed` is read by the getter in the corresponding tests.

| Variable | DU pair (definition → use) | Test | Covered |
|---|---|---|---|
| `currentSetPoint` (parameter) | Constructor entry → field assignment | `getCurrentSetPointTest` | Yes |
| `fanSpeedLevel` (parameter) | Constructor entry → `< 1` validation check | `constructorBranchTest1`, `constructorBranchTest2`, valid-constructor tests | Yes |
| `fanSpeedLevel` (parameter) | Constructor entry → `> 5` validation check | `constructorBranchTest2`, valid-constructor tests | Yes |
| `fanSpeedLevel` (parameter) | Constructor entry → field assignment on valid input | `getFanSpeedLevelTest`, adjustment tests | Yes |
| `currentSetPoint` (field) | Constructor assignment → getter return | `getCurrentSetPointTest` | Yes |
| `fanSpeedLevel` (field) | Constructor assignment → getter return | `getFanSpeedLevelTest`, adjustment tests | Yes |
| `fanSpeedLevel` (field) | Constructor assignment → `adjustFanSpeed` addition | All adjustment tests | Yes |
| `boost` (parameter) | Method entry → `newSpeed` calculation | All adjustment tests | Yes |
| `newSpeed` | Calculation → `< 1` predicate | All adjustment tests | Yes |
| `newSpeed` | Calculation → `> 5` predicate | All adjustment tests | Yes |
| `newSpeed` | Calculation → assignment to `fanSpeedLevel` in the final `else` | `adjustFanSpeedBranchTest3`, `robustWorstCaseTest4`–`robustWorstCaseTest5` | Yes |
| `fanSpeedLevel` (field) | Lower-clamp assignment → getter return | `adjustFanSpeedBranchTest1`, `robustWorstCaseTest1`–`robustWorstCaseTest3` | Yes |
| `fanSpeedLevel` (field) | Upper-clamp assignment → getter return | `adjustFanSpeedBranchTest2`, `robustWorstCaseTest6`–`robustWorstCaseTest7` | Yes |
| `fanSpeedLevel` (field) | `newSpeed` assignment → getter return | `adjustFanSpeedBranchTest3`, `robustWorstCaseTest4`–`robustWorstCaseTest5` | Yes |

**14 / 14 listed DU pairs covered (100%).**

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

The measured coverage meets the analysis goals: all statements, branches, and methods execute, and the tests cover each constructor and fan-adjustment outcome. The seven BVA inputs also verify behavior below, at, between, and above the effective fan-speed limits.

The constructor calls `SmartDevice`'s constructor before validating the fan speed. This report's coverage figures and manual path/data-flow analysis concern `HvacSystem`; they do not establish coverage of every method in the superclass.