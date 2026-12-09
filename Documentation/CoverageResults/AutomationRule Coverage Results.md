# AutomationRule Coverage Results

**Tests:** `../../HVAC-System/test/test/AutomationRuleTest.java`
**Tools:** JUnit 5.14.0, Mockito 5.20.0, IntelliJ IDEA "Run with Coverage" (IntelliJ IDEA coverage runner, branch coverage on), Java 21

## Test Results

All 110 test cases from the analysis doc were implemented, one `@Test` method each, and all 110 passed.

| Test group | Tests | Pass | Fail |
|---|---|---|---|
| Strong robust ECP (EC-01 to EC-20) | 20 | 20 | 0 |
| Robust BVA, edges and thresholds (BVA-01 to BVA-23) | 23 | 23 | 0 |
| Robust worst-case BVA (WC-01 to WC-49) | 49 | 49 | 0 |
| Basis paths (TC1–TC8) | 8 | 8 | 0 |
| MC/DC (TC9–TC11) | 3 | 3 | 0 |
| Special values (TC12–TC13) | 2 | 2 | 0 |
| Mockito mock tests (TC14–TC18) | 5 | 5 | 0 |
| **Total** | **110** | **110** | **0** |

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
| Branch | 100% (7 decisions) | 100% | Yes |
| Loop | Not applicable | Not applicable | — |
| Path | 8 basis paths | All 8 covered (TC1–TC8) | Yes |
| DU pairs (all-uses) | 100% | All 16 covered | Yes |
| MC/DC | 3 compound decisions | 3 / 3 (TC9–TC11, TC1–TC5) | Yes |
| ECP (strong robust) | 20 combinations | 20 / 20 | Yes |
| BVA (robust worst-case) | 49 combinations | 49 / 49 | Yes |
| BVA on thresholds 30 / 35 / 80 | All just below, at and above | All tested (BVA-05 to BVA-19) | Yes |

IntelliJ's coverage runner doesn't measure paths, DU pairs or MC/DC, so those were checked against the test cases by hand. The path and DU-pair checks are in the two tables below.

## Path Coverage (checked by hand)

Node numbers follow `../TestAnalysis/AutomationRule Test Analysis.docx`: 1–2 are the temperature range checks and 3 their `throw`, 4–5 the humidity range checks and 6 their `throw`, 7–8 the `temp` and `humidity` assignments, 9 `temp > 35`, 10 `return true`, 11 `temp >= 30`, 12 `humidity >= 80`, 13 return `true` and 14 return `false`. The method has no loops, so its 8 paths are also its basis paths (cyclomatic complexity 8).

| Path | Test | Covered |
|---|---|---|
| 1→3 (temperature below −40) | TC1 | Yes |
| 1→2→3 (temperature above 60) | TC2 | Yes |
| 1→2→4→6 (humidity below 0) | TC3 | Yes |
| 1→2→4→5→6 (humidity above 100) | TC4 | Yes |
| 1→2→4→5→7→8→9→10 (above 35 °C) | TC5 | Yes |
| 1→2→4→5→7→8→9→11→12→13 (30–35 °C, humidity ≥ 80) | TC6 | Yes |
| 1→2→4→5→7→8→9→11→12→14 (30–35 °C, humidity < 80) | TC7 | Yes |
| 1→2→4→5→7→8→9→11→14 (below 30 °C) | TC8 | Yes |

**8 / 8 paths covered (100%).**

## DU-Pair Coverage (checked by hand)

Each p-use counts as covered only when a test takes both its true and its false edge.

| Variable | DU pair (def, use) | Use type | Test | Covered |
|---|---|---|---|---|
| `reading` (parameter) | (entry, 1) | p-use | TC1 (true), TC2 (false) | Yes |
| `reading` (parameter) | (entry, 2) | p-use | TC2 (true), TC3 (false) | Yes |
| `reading` (parameter) | (entry, 4) | p-use | TC3 (true), TC4 (false) | Yes |
| `reading` (parameter) | (entry, 5) | p-use | TC4 (true), TC5 (false) | Yes |
| `reading` (parameter) | (entry, 7) | c-use | TC5 | Yes |
| `reading` (parameter) | (entry, 8) | c-use | TC5 | Yes |
| `temp` | (7, 9) | p-use | TC5 (true), TC6 (false) | Yes |
| `temp` | (7, 11) | p-use | TC6 (true), TC8 (false) | Yes |
| `humidity` | (8, 12) | p-use | TC6 (true), TC7 (false) | Yes |

**All 16 DU pairs covered (100% all-uses)**, counting each p-use edge separately: 7 p-uses × 2 edges + 2 c-uses.

## Summary

The measured coverage matches the plan exactly, with no gaps, so no extra tests are needed. TC1–TC8 cover every basis path, TC9–TC11 show that each condition of the compound decisions changes the outcome on its own, and the ECP and BVA groups cover every input class and every boundary, including the decision thresholds at 30, 35 and 80 that worst-case BVA alone would miss. The Mockito tests (TC14–TC18) show that the rule reads temperature and humidity three times each, never reads power consumption, and stops before reading humidity when the temperature is invalid. No test failed. Findings that are not failures: a `null` reading throws `NullPointerException` instead of `IllegalArgumentException` (the spec doesn't say which), and when both inputs are invalid only the temperature error is reported, because temperature is checked first. NaN is not covered by the requirements, so it isn't tested.
