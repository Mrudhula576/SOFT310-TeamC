# EnergyTariff Coverage Results

**Tests:** `../../HVAC-System/test/test/TestEnergyTariff.java`
**Tools:** JUnit 5.8.1, Mockito 5.24.0, IntelliJ IDEA "Run with Coverage" (IntelliJ IDEA coverage runner) on the whole suite; the report is in `../../HVAC-System/coverageReport/index.html`

## Test Results

All 16 tests in `TestEnergyTariff.java` passed: 15 input tests and one partial-mocking test with a Mockito spy.

## Measured Coverage

| Metric | Result |
|---|---|
| Class | 100% (1 / 1) |
| Method | 100% (2 / 2, including the default constructor) |
| Line | 100% (8 / 8) |
| Branch | 100% (8 / 8) |

## Planned vs. Actual

| Criterion | Planned | Actual | Met |
|---|---|---|---|
| Statement | 100% | 100% | Yes |
| Branch | 100% (3 decisions) | 100% | Yes |
| Path | 4 feasible paths (cases P01–P05) | 4 / 4 | Yes |
| DU pairs (all-uses) | 6 pairs (cases D1–D5) | 6 / 6 | Yes |

IntelliJ's coverage runner doesn't measure paths or DU pairs, so those were checked against the test cases by hand, in the two tables below. Each test method's Javadoc comment names the plan's case IDs it covers (for example `P01` or `D3`), and those are the IDs used below. Node numbers follow `../TestAnalysis/EnergyTariff Testing Plan.docx` and `../CFGs/EnergyTariff CFD.pdf`: 1 the range check, 2 its `throw`, 3 `totalKWh <= 100`, 4 the tier 1 return, 5 `totalKWh <= 500`, 6 the tier 2 return and 7 the tier 3 return.

## Path Coverage (checked by hand)

| Path | Planned case | Input | Test | Covered |
|---|---|---|---|---|
| 1→2 (invalid reading) | P01 | −1.0 | `testCalculateBillBelowMinimum` | Yes |
| 1→2 (invalid reading) | P02 | 10001.0 | `testCalculateBillAboveMaximum` | Yes |
| 1→3→4 (tier 1) | P03 | 50.0 | `testCalculateBillTierOne` | Yes |
| 1→3→5→6 (tier 2) | P04 | 250.0 | `testCalculateBillTierTwo` | Yes |
| 1→3→5→7 (tier 3) | P05 | 600.0 | `testCalculateBillTierThree` | Yes |

**4 / 4 feasible paths covered (100%).**

## DU-Pair Coverage (checked by hand)

`totalKWh` is defined once, as the parameter, and never reassigned, so every route from entry to each use is definition-clear.

| Variable | DU pair (def, use) | Use type | Planned case | Test | Covered |
|---|---|---|---|---|---|
| `totalKWh` | (entry, 1) | p-use, both comparisons | D1, D2 | `testCalculateBillBelowMinimum` (`< 0.0` true), `testCalculateBillAboveMaximum` (`> 10000.0` true), `testCalculateBillTierOne` (false) | Yes |
| `totalKWh` | (entry, 3) | p-use | D3 | `testCalculateBillTierOne` (true), `testCalculateBillTierTwo` (false) | Yes |
| `totalKWh` | (entry, 4) | c-use | D3 | `testCalculateBillTierOne` | Yes |
| `totalKWh` | (entry, 5) | p-use | D4 | `testCalculateBillTierTwo` (true), `testCalculateBillTierThree` (false) | Yes |
| `totalKWh` | (entry, 6) | c-use | D4 | `testCalculateBillTierTwo` | Yes |
| `totalKWh` | (entry, 7) | c-use | D5 | `testCalculateBillTierThree` | Yes |

**6 / 6 DU pairs covered (100% all-uses).**

## Summary

The coverage matches the plan with no gaps. Each test checks the exact bill, so every use of `totalKWh` is checked by its result as well as executed. The boundary tests (0, 1, 99, 100, 101, 499, 500, 501, 9999 and 10000 kWh) run the same paths again at the tier edges. As the plan noted, `NaN` isn't rejected: both range comparisons are false for `NaN`, so it reaches a return and the bill comes out as `NaN`.
