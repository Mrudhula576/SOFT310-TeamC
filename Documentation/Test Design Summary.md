# Test Design Summary

A short guide to how each class was tested: **path analysis**, **boundary value analysis (BVA)**, **equivalence partitioning (EP)** and **test case design**. Every case listed here is a JUnit test in `HVAC-System/test/test`, so you can click through from a technique to the test that runs it. The full tables are in each class's analysis document in this folder.

**243 tests, all passing.** Coverage (IntelliJ, whole suite): 99.1% of lines, 98.5% of branches. The only gaps are in Main and can't be reached without changing the program.

## Tests per file

Each test is counted once, under its main purpose, so every row adds up to the file's total.

| Test file | Owner | Path | MC/DC | EP | BVA | Worst-case BVA | DU pairs | Mockito | Integration | Other | **Total** |
|---|---|---|---|---|---|---|---|---|---|---|---|
| [AutomationRuleTest](../HVAC-System/test/test/AutomationRuleTest.java) | Parth | 8 | 3 | 20 | 23 | 49 | — | 5 | — | 2 ¹ | **110** |
| [TestDeviceSchedule](../HVAC-System/test/test/TestDeviceSchedule.java) | Michael | — ² | — | 15 | 42 | — | — | 1 | — | 1 ³ | **59** |
| [TestEnergyTariff](../HVAC-System/test/test/TestEnergyTariff.java) | Michael | 5 ⁴ | — | — ⁴ | 10 | — | — | 1 | — | — | **16** |
| [HvacSystemTest](../HVAC-System/test/test/HvacSystemTest.java) | Marcus | 7 | — | — | — | 7 | 3 | — | — | — | **17** |
| [SmartHomeHubTest](../HVAC-System/test/test/SmartHomeHubTest.java) | Mrudhula | 3 | — | — | 6 ⁵ | — | — | 6 | — | 3 ⁶ | **18** |
| [SmartDeviceTest](../HVAC-System/test/test/SmartDeviceTest.java) | Mrudhula | 3 | — | 4 | — | — | — | — | — | — | **7** |
| [SensorReadingTest](../HVAC-System/test/test/SensorReadingTest.java) | Marcus | 3 | — | — | — | — | — | — | — | — | **3** |
| [MainIntegrationTest](../HVAC-System/test/test/MainIntegrationTest.java) | Usha (IT13: Parth) | — | — | — | — | — | — | — | 13 | — | **13** |
| **Total** | | **29** | **3** | **39** | **81** | **56** | **3** | **13** | **13** | **6** | **243** |

1. Special values: infinity and a null reading (TC12–TC13).
2. DeviceSchedule's 11 path cases are covered by its BVA and EP tests, so it has no path-only tests.
3. One branch test (22–6 at hour 3).
4. The 5 path tests are also the 5 EP classes (below 0, tier 1, tier 2, tier 3, above 10,000).
5. List sizes 1, 2, 25, 49 and 50, plus the loop-runs-0-times test (TC4–TC9). The other BVA sizes, 0 and 51, are counted under Path as TC2–TC3.
6. Delegation to EnergyTariff and AutomationRule (TC10–TC12).

Many tests serve two techniques at once, but this table counts each test only once. Counting every technique a test serves gives **141 BVA cases** and **49 EP cases** in total.

## Techniques per class

| Class | Owner | Paths | DU pairs | EP | BVA | Tests |
|---|---|---|---|---|---|---|
| AutomationRule | Parth | 8 / 8 | 16 / 16 | Strong robust, 20 cases | Robust worst-case (49) + robust (23) | 110 |
| DeviceSchedule | Michael | 7 / 7 | 16 / 16 | Weak robust, 20 cases | Robust + targeted schedule edges (42) | 59 |
| EnergyTariff | Michael | 4 / 4 | 6 / 6 | Weak robust, 5 classes | Robust + tier boundaries (13) | 16 |
| HvacSystem | Marcus | 7 / 7 | 19 / 19 | Weak robust | Robust worst-case on boost (7) | 17 |
| SmartHomeHub | Mrudhula | 9 / 9 | 14 / 14 | Weak robust | Robust on list size (7) | 18 |
| SmartDevice | Mrudhula | 6 / 6 | 10 / 10 | Weak normal | None (no numeric inputs) | 7 |
| SensorReading | Marcus | 4 / 4 | 6 / 6 | Weak robust | None (no validation) | 3 |
| Main | Usha (IT13: Parth) | 1 / 1 feasible | on the feasible path | None | None | 13 (integration) |
| **Total** | | **46** | **87** | | **141 BVA tests** | **243** |

---

## 1. Test case design: how we worked

Every class went through the same six steps:

1. **Draw the CFG.** Number every statement and condition. The CFGs are the `*_CFG.pdf`, `* CFD.pdf` and `*.drawio.pdf` files in this folder.
2. **Design the test cases.** List the paths and DU pairs (white-box), then the equivalence classes and boundaries (black-box).
3. **Write the analysis.** Give each case an ID, its inputs, the expected output and the path it follows.
4. **Implement in JUnit 5.** Put the case ID in `@DisplayName` or in the method name, so each case can be traced to its test.
5. **Run with coverage** in IntelliJ, on the whole suite.
6. **Compare with the plan.** If there is a gap, add tests. This happened once: HvacSystem needed TC15–TC17 to cover its last three DU pairs.

**Case ID scheme (AutomationRule example):**

| Prefix | Technique | Example |
|---|---|---|
| `TC1–TC8` | Basis paths | [TC1: temperature below −40 throws](../HVAC-System/test/test/AutomationRuleTest.java#L628) |
| `TC9–TC11` | MC/DC | [TC9: T ≥ 30 decides alone](../HVAC-System/test/test/AutomationRuleTest.java#L678) |
| `EC-01–EC-20` | Equivalence classes | [EC-01: T=20, H=50](../HVAC-System/test/test/AutomationRuleTest.java#L32) |
| `BVA-01–BVA-23` | Robust BVA | [BVA-01: T=−40.00, H=50](../HVAC-System/test/test/AutomationRuleTest.java#L168) |
| `WC-01–WC-49` | Robust worst-case BVA | [WC-01: T=−40.01, H=−0.01](../HVAC-System/test/test/AutomationRuleTest.java#L308) |
| `TC14–TC18` | Mockito | [TC14: mocked reading triggers cooling](../HVAC-System/test/test/AutomationRuleTest.java#L719) |

---

## 2. Path analysis

**What it is:** we use the CFG to find every independent route through a method (its basis paths), then write one test that runs each route. The number of basis paths equals the cyclomatic complexity, V(G) = decisions + 1.

**Paths and DU pairs are checked by hand.** IntelliJ measures only lines and branches, so for each class every path and DU pair in the analysis doc was matched to the test that runs it. A predicate use (p-use) only counts as covered when tests take both its true and its false edge.

### Example: AutomationRule (V(G) = 8, so 8 paths)

`evaluateEmergencyCoolingTrigger()` has seven decisions once `||` and `&&` are split into separate conditions. It has no loops, so its 8 basis paths are all of its paths.

| Path | What happens | Test |
|---|---|---|
| 1 → 3 | Temperature below −40 throws | TC1 |
| 1 → 2 → 3 | Temperature above 60 throws | TC2 |
| 1 → 2 → 4 → 6 | Humidity below 0 throws | TC3 |
| 1 → 2 → 4 → 5 → 6 | Humidity above 100 throws | TC4 |
| … → 9 → 10 | Above 35 °C, so it triggers | TC5 |
| … → 9 → 11 → 12 → 13 | 30–35 °C and humidity ≥ 80, so it triggers | TC6 |
| … → 9 → 11 → 12 → 14 | 30–35 °C and humidity < 80, so it doesn't trigger | TC7 |
| … → 9 → 11 → 14 | Below 30 °C, so it doesn't trigger | TC8 |

### Paths in the other classes

| Class | Paths | Notes |
|---|---|---|
| DeviceSchedule | 7 | Constructor: invalid hour, invalid temperature, valid. `isWithinSchedule()`: invalid hour, same-day (8–18), overnight (22–6). Plus the getter. |
| EnergyTariff | 4 | Invalid reading, tier 1, tier 2, tier 3 (−1 / 10001, 50, 250, 600 kWh). |
| HvacSystem | 7 | Constructor throws or is valid, 2 getters, and the fan clamps low, clamps high or stays in range. |
| SmartHomeHub | 9 | Null, empty or 51-device list throws, valid list, 2 delegations, and 3 loop paths (skipped, device ON, device OFF). The loop also runs 0, 1, 2, 25, 49 and 50 times. |
| SmartDevice / SensorReading | 6 / 4 | No decisions, so each method has one path. |
| Main | 1 of 2 | The "OFF" path can't run, because the HVAC is always created ON. |

The full path and DU-pair tables are in each class's analysis document and in the final report.

---

## 3. Equivalence partitioning (EP)

**What it is:** we split each input into classes whose values should all behave the same way, then test one value from each class. **Weak** tests each class once. **Strong** tests every combination of classes. **Robust** adds the invalid classes.

We picked one EP variant per class, because the stronger variants already include the cases of the weaker ones.

### Example: AutomationRule (strong robust, 5 × 4 = 20 cases)

The classes are split at the decision thresholds, not only at the range limits:

| Temperature (°C) | Humidity (%) |
|---|---|
| below −40 (invalid) | below 0 (invalid) |
| −40 to under 30 | 0 to under 80 |
| 30 to 35 | 80 to 100 |
| over 35 to 60 | above 100 (invalid) |
| above 60 (invalid) | |

Every temperature class combined with every humidity class gives EC-01 to EC-20. These include every way one or both inputs can be invalid.

### EP in the other classes

| Class | Variant | Classes |
|---|---|---|
| DeviceSchedule | Weak robust | 9 for the constructor (valid, below and above for each of the 3 inputs), 10 for `isWithinSchedule()` (before, inside and after a daytime window; late, early and outside an overnight window; equal-hour match and non-match) and 1 for the getter, 20 cases in all |
| EnergyTariff | Weak robust | Below 0, tier 1, tier 2, tier 3, above 10,000 |
| HvacSystem | Weak robust | `boost` has one valid class (any integer), and the result falls into one of 5 fan levels; the same 7 boost values used for BVA cover these |
| SmartHomeHub | Weak robust | Device list: null, empty, 1–50, over 50. Statuses: all ON, all OFF, mixed |
| SmartDevice | Weak normal | One device of each type, plus empty and null values (nothing is validated, so there are no invalid classes) |
| SensorReading | Weak robust | One valid reading (the class validates nothing) |

---

## 4. Boundary value analysis (BVA)

**What it is:** bugs tend to sit at the edges of a range, so we test at the boundary and next to it. **Robust BVA** uses 7 values per input (min−1, min, min+1, nominal, max−1, max, max+1) and varies one input at a time. **Robust worst-case BVA** tests every combination of those values, which is 7ⁿ cases for n inputs.

### Example: AutomationRule (robust worst-case, 7 × 7 = 49 cases)

| Input | The 7 values |
|---|---|
| Temperature | −40.01, −40, −39.99, 10, 59.99, 60, 60.01 |
| Humidity | −0.01, 0, 0.01, 50, 99.99, 100, 100.01 |

Every combination gives WC-01 to WC-49. **But those values sit at the range limits, where the logic doesn't change.** The decisions happen at 30 °C, 35 °C and 80 %, so we added robust BVA cases there too (BVA-01 to BVA-23): for example 29.99 / 30 / 30.01, 34.99 / 35 / 35.01 and 79.99 / 80 / 80.01. These are the values that would catch a wrong comparison operator, such as `>` instead of `>=`.

### BVA in the other classes

| Class | BVA | Cases | Example test |
|---|---|---|---|
| DeviceSchedule | Robust BVA on the constructor (−1, 0, 1, 22, 23, 24 for each hour; 15, 16, 17, 29, 30, 31 for the temperature) and on the current hour, plus 16 targeted schedule-edge cases (daytime, overnight, start = end) | 42 | [22–6 at 23 h](../HVAC-System/test/test/TestDeviceSchedule.java#L525) |
| EnergyTariff | The 7 robust values (−1, 0, 1, 250, 9999, 10000, 10001) plus 99 / 100 / 101 and 499 / 500 / 501 at the tier boundaries | 13 | [100 kWh](../HVAC-System/test/test/TestEnergyTariff.java#L142) |
| HvacSystem | Boost from −3 to +3 starting at fan speed 3, which crosses both limits (1 and 5) | 7 | [robustWorstCaseTest1](../HVAC-System/test/test/HvacSystemTest.java#L80) |
| SmartHomeHub | List size 0, 1, 2, 25, 49, 50, 51 | 7 | [TC8: 50 devices](../HVAC-System/test/test/SmartHomeHubTest.java#L87) |
| SmartDevice, SensorReading, Main | None: no numeric limits to test | — | |

**Why DeviceSchedule doesn't use robust worst-case BVA:** for the constructor's three inputs it would need 7³ = 343 cases. Most of them repeat the same exception, and all of them run through the same 3 constructor paths. The behaviour that can actually go wrong (same-day, overnight and equal-hour schedules) is tested directly by the 16 targeted cases instead.

---

## Where to find more

| What | Where |
|---|---|
| CFGs | `*_CFG.pdf`, `* CFD.pdf`, `*.drawio.pdf` in this folder |
| Full analysis per class (paths, DU pairs, EP, BVA, every test case) | `* Test Analysis.docx`, `* Testing Plan.docx`, `*-testingAnalysis.pdf` in this folder |
| Coverage results per class | `* Coverage Results.md`, `*-Results.md` in this folder |
| JUnit tests | [`HVAC-System/test/test/`](../HVAC-System/test/test/) |
| IntelliJ coverage report | `HVAC-System/coverageReport/index.html` |
