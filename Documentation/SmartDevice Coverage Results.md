# SmartDevice Coverage Results

**Tests:** `HVAC-System/SmartDeviceTest.java` · **Run on:** 28 Nov 2026
**Tools:** JUnit 5.11.3, JaCoCo 0.8.14, Java 25

## Test Results

All 7 test cases (TC1–TC7) from the analysis doc were implemented, and all 7 passed.

## Measured Coverage

| Metric | Result |
|---|---|
| Lines | 11 / 11 (100%) |
| Instructions | 31 / 31 (100%) |
| Methods | 6 / 6 (100%) |
| Branches | None in the class |

## Planned vs. Actual

| Criterion | Planned | Actual | Met |
|---|---|---|---|
| Statement | 100% | 100% | Yes |
| Path | 100% | 100% | Yes |
| DU pairs | 100% (10 pairs) | 100% | Yes |
| ECP classes | All | All | Yes |
| Branch, loop, BVA | Not applicable | Not applicable | Yes |

JaCoCo doesn't measure paths or DU pairs, so I checked those by hand. Each method in `SmartDevice` has only one path, so full line coverage means every path ran. Every DU pair has a test assertion on the getter that reads the value.

## Summary

The coverage we measured matches what we planned, with no gaps, so no extra tests are needed. TC1 alone covers almost the whole class, and TC2 and TC3 add `setStatus()`. TC4–TC7 don't reach any new lines, but they check that every type of input is stored and returned correctly.

One thing worth raising with the team: `SmartDevice` accepts null or empty values for the id, room name and type without any checks. The tests confirm that this is how the code behaves now, but it could cause problems in classes like `SmartHomeHub` that use these devices.
