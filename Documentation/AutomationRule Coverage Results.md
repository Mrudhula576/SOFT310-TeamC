# AutomationRule Coverage Results

**Tests:** `../HVAC-System/test/AutomationRuleTest.java`
**Tools:** JUnit 5.14.0, Mockito 5.20.0, JaCoCo 0.8.13, Java 21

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
| Lines | 10 / 10 (100%) |
| Branches | 14 / 14 (100%) |
| Instructions | 57 / 57 (100%) |
| Methods | 2 / 2 (100%) |

## Planned vs. Actual

| Criterion | Planned | Actual | Met |
|---|---|---|---|
| Statement | 100% | 100% | Yes |
| Branch | 100% (7 decisions) | 100% (14 / 14 edges) | Yes |
| Loop | Not applicable | Not applicable | — |
| Path | 8 basis paths | All 8 covered (TC1–TC8) | Yes |
| DU pairs (all-uses) | 100% | All 16 covered | Yes |
| MC/DC | 3 compound decisions | 3 / 3 (TC9–TC11, TC1–TC5) | Yes |
| ECP (strong robust) | 20 combinations | 20 / 20 | Yes |
| BVA (robust worst-case) | 49 combinations | 49 / 49 | Yes |
| BVA on thresholds 30 / 35 / 80 | All just below, at and above | All tested (BVA-05 to BVA-19) | Yes |

JaCoCo doesn't measure paths, DU pairs or MC/DC, so those were checked against the test cases by hand.

## Summary

The measured coverage matches the plan exactly, with no gaps, so no extra tests are needed. TC1–TC8 cover every basis path, TC9–TC11 show that each condition of the compound decisions changes the outcome on its own, and the ECP and BVA groups cover every input class and every boundary, including the decision thresholds at 30, 35 and 80 that worst-case BVA alone would miss. The Mockito tests (TC14–TC18) show that the rule reads temperature and humidity three times each, never reads power consumption, and stops before reading humidity when the temperature is invalid. No test failed. Findings that are not failures: a `null` reading throws `NullPointerException` instead of `IllegalArgumentException` (the spec doesn't say which), and when both inputs are invalid only the temperature error is reported, because temperature is checked first. NaN is not covered by the requirements, so it isn't tested.
