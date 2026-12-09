# SmartDevice Coverage Results

**Tests:** `../../HVAC-System/test/test/SmartDeviceTest.java`
**Tools:** JUnit 5.11.3, IntelliJ IDEA 2026.2 "Run with Coverage" (IntelliJ IDEA coverage runner, branch coverage on), Java 25

## Test Results

All 7 test cases (TC1–TC7) from the analysis doc were implemented, and all 7 passed.

## Measured Coverage

| Metric | Result |
|---|---|
| Class | 100% |
| Method | 100% |
| Line | 100% |
| Branch | None in the class |

## Planned vs. Actual

| Criterion | Planned | Actual | Met |
|---|---|---|---|
| Statement | 100% | 100% | Yes |
| Path | 100% | 100% | Yes |
| DU pairs | 100% (10 pairs) | 100% | Yes |
| ECP classes | All | All | Yes |
| Branch, loop, BVA | Not applicable | Not applicable | Yes |

IntelliJ's coverage runner doesn't measure paths or DU pairs, so I checked those by hand. The two tables below list each one from the analysis doc and the test that runs it. Each method in `SmartDevice` has only one path, so full line coverage means every path ran. Every DU pair has a test assertion on the getter that reads the value.

## Path Coverage (checked by hand)

Node numbers follow `../TestAnalysis/SmartDevice Test Analysis.docx`: 1–4 are the constructor's assignments, 5–8 the four getters and 9 `setStatus()`.

| Method | Path | Test | Covered |
|---|---|---|---|
| Constructor | 1→2→3→4 | TC1 | Yes |
| `getDeviceId()` | 5 | TC1 | Yes |
| `getRoomName()` | 6 | TC1 | Yes |
| `getType()` | 7 | TC1 | Yes |
| `isStatus()` | 8 | TC1 | Yes |
| `setStatus()` | 9 | TC2, TC3 | Yes |

**6 / 6 paths covered (100%).**

## DU-Pair Coverage (checked by hand)

The class has no decisions, so every use is a c-use.

| Variable | DU pair (def, use) | Test | Covered |
|---|---|---|---|
| `deviceId` (parameter) | (entry, 1) | TC1 | Yes |
| `roomName` (parameter) | (entry, 2) | TC1 | Yes |
| `type` (parameter) | (entry, 3) | TC1 | Yes |
| `status` (parameter) | (entry, 4) | TC1 | Yes |
| `status` (`setStatus` parameter) | (entry, 9) | TC2, TC3 | Yes |
| `deviceId` (field) | (1, 5) | TC1 | Yes |
| `roomName` (field) | (2, 6) | TC1 | Yes |
| `type` (field) | (3, 7) | TC1 | Yes |
| `status` (field) | (4, 8) | TC1 | Yes |
| `status` (field) | (9, 8) | TC2, TC3 | Yes |

**10 / 10 DU pairs covered (100% all-uses).**

## Summary

The coverage we measured matches what we planned, with no gaps, so no extra tests are needed. TC1 alone covers almost the whole class, and TC2 and TC3 add `setStatus()`. TC4–TC7 don't reach any new lines, but they check that every type of input is stored and returned correctly.

The analysis identified that SmartDevice currently allows null or empty values for its id, room name, and type without validation. Although the tests confirm this existing behavior, the lack of validation could lead to potential issues in classes such as SmartHomeHub that depend on these device attributes.
