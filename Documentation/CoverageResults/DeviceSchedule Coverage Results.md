# DeviceSchedule Coverage Results

**Tests:** `../../HVAC-System/test/test/TestDeviceSchedule.java`
**Tools:** JUnit 5.8.1, Mockito 5.24.0, IntelliJ IDEA "Run with Coverage" (IntelliJ IDEA coverage runner) on the whole suite; the report is in `../../HVAC-System/coverageReport/index.html`

## Test Results

All 59 tests in `TestDeviceSchedule.java` passed, including one partial-mocking test with a Mockito spy.

## Measured Coverage

| Metric | Result |
|---|---|
| Class | 100% (1 / 1) |
| Method | 100% (3 / 3) |
| Line | 100% (14 / 14) |
| Branch | 100% (26 / 26) |

## Planned vs. Actual

| Criterion | Planned | Actual | Met |
|---|---|---|---|
| Statement | 100% | 100% | Yes |
| Branch | 100% (4 decisions) | 26 / 26 condition branches | Yes |
| Path | 7 feasible paths (cases C1–C3, S1–S7, G1) | 7 / 7 | Yes |
| DU pairs (all-uses) | 16 pairs (cases D1–D6) | 16 / 16 | Yes |

IntelliJ's coverage runner doesn't measure paths or DU pairs, so those were checked against the test cases by hand, in the two tables below. Node numbers follow `../TestAnalysis/DeviceSchedule Testing Plan.docx` and `../CFGs/DeviceSchedule CFD.pdf`, numbered per method:

- **Constructor:** 1 the hour check, 2 its `throw`, 3 the temperature check, 4 its `throw`, 5–7 the three assignments.
- **`isWithinSchedule()`:** 1 the `currentHour` check, 2 its `throw`, 3 `startHour <= endHour`, 4 the same-day return, 5 the overnight return.
- **`getTargetTemperature()`:** 1 the return.

Each test method's Javadoc comment names the plan's case IDs it covers (for example `statement/branch/path C1` or `data flow D3`), and those are the IDs used below.

## Path Coverage (checked by hand)

| Method | Path | Planned case | Inputs | Test | Covered |
|---|---|---|---|---|---|
| Constructor | 1→2 (invalid hour) | C1 | (−1, 18, 20) | `testConstructorStartMinus1End18Temp20` | Yes |
| Constructor | 1→3→4 (invalid temperature) | C2 | (8, 18, 15) | `testConstructorStart8End18Temp15` | Yes |
| Constructor | 1→3→5→6→7 (valid) | C3 | (8, 18, 20) | `testConstructorStart8End18Temp20` | Yes |
| `isWithinSchedule()` | 1→2 (invalid hour) | S1 | (8, 18), hour 24 | `testSchedule8To18At24` | Yes |
| `isWithinSchedule()` | 1→3→4 (same-day schedule) | S2, S3 | (8, 18), hours 10 and 20 | `testSchedule8To18At10`, `testSchedule8To18At20` | Yes |
| `isWithinSchedule()` | 1→3→4 (start equals end) | S6, S7 | (8, 8), hours 8 and 9 | `testSchedule8To8At8`, `testSchedule8To8At9` | Yes |
| `isWithinSchedule()` | 1→3→5 (overnight schedule) | S4, S5 | (22, 6), hours 23 and 12 | `testSchedule22To6At23`, `testSchedule22To6At12` | Yes |
| `getTargetTemperature()` | 1 | G1 | (8, 18, 20) | `testGetTargetTemperature` | Yes |

**7 / 7 distinct paths covered (100%).** S2–S7 run the two return paths with both a `true` and a `false` result.

## DU-Pair Coverage (checked by hand)

`isWithinSchedule()` uses short-circuit `&&` and `||`, so a later operand is only read when the earlier one doesn't decide the result. The tests below were chosen so the operand in each pair is actually read.

| Method | Variable | DU pair (def, use) | Use type | Test | Covered |
|---|---|---|---|---|---|
| Constructor | `startHour` (parameter) | (entry, 1) | p-use | `testConstructorStartMinus1End18Temp20` (true), `testConstructorStart8End18Temp20` (false) | Yes |
| Constructor | `startHour` (parameter) | (entry, 5) | c-use | `testConstructorStart8End18Temp20` | Yes |
| Constructor | `endHour` (parameter) | (entry, 1) | p-use | `testConstructorStart8EndMinus1Temp20` (true), `testConstructorStart8End18Temp20` (false) | Yes |
| Constructor | `endHour` (parameter) | (entry, 6) | c-use | `testConstructorStart8End18Temp20` | Yes |
| Constructor | `targetTemperature` (parameter) | (entry, 3) | p-use | `testConstructorStart8End18Temp15` (true), `testConstructorStart8End18Temp20` (false) | Yes |
| Constructor | `targetTemperature` (parameter) | (entry, 7) | c-use | `testConstructorStart8End18Temp20` | Yes |
| `isWithinSchedule()` | `currentHour` (parameter) | (entry, 1) | p-use | `testSchedule8To18At24` (true), `testSchedule8To18At10` (false) | Yes |
| `isWithinSchedule()` | `currentHour` (parameter) | (entry, 4) | c-use | `testSchedule8To18At10` | Yes |
| `isWithinSchedule()` | `currentHour` (parameter) | (entry, 5) | c-use | `testSchedule22To6At23` | Yes |
| `isWithinSchedule()` | `startHour` (field) | (constructor 5, 3) | p-use | `testSchedule8To18At10` (true), `testSchedule22To6At23` (false) | Yes |
| `isWithinSchedule()` | `startHour` (field) | (constructor 5, 4) | c-use | `testSchedule8To18At10` | Yes |
| `isWithinSchedule()` | `startHour` (field) | (constructor 5, 5) | c-use | `testSchedule22To6At23` | Yes |
| `isWithinSchedule()` | `endHour` (field) | (constructor 6, 3) | p-use | `testSchedule8To18At10` (true), `testSchedule22To6At23` (false) | Yes |
| `isWithinSchedule()` | `endHour` (field) | (constructor 6, 4) | c-use | `testSchedule8To18At10` (10 ≥ 8, so `endHour` is read) | Yes |
| `isWithinSchedule()` | `endHour` (field) | (constructor 6, 5) | c-use | `testSchedule22To6At2` (2 < 22, so `endHour` is read) | Yes |
| `getTargetTemperature()` | `targetTemperature` (field) | (constructor 7, 1) | c-use | `testGetTargetTemperature` | Yes |

**16 / 16 DU pairs covered (100% all-uses).** The plan's DU cases map to tests as follows: D1 `testConstructorStart8End18Temp20`, D2 `testSchedule8To18At10`, D3 `testSchedule22To6At23`, D4 `testGetTargetTemperature`, D5 `testSchedule22To6At2` and D6 `testSchedule8To18At24`.

## Summary

The coverage matches the plan with no gaps. Every planned path and DU pair has a test labelled with its case ID, and each test asserts the result, so values are checked where they're used as well as executed. The extra boundary tests (hours −1, 0, 1, 22, 23 and 24, temperatures 15, 16, 17, 29, 30 and 31) and the overnight cases run the same paths again at the edges.
