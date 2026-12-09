# SOFT310 Team C: Smart Home System Testing

Unit and integration tests for a small Java smart home program (eight classes: devices, an HVAC unit, schedules, energy billing and an emergency cooling rule). SOFT 310 Software Testing, Gannon University, Fall 2026.

## Running the tests

The project builds with the Gradle wrapper (Gradle 9.6.0). You need a JDK installed.

```sh
cd HVAC-System
sh ./gradlew test
```

The HTML test report is written to `HVAC-System/build/reports/tests/test/index.html`. All 243 tests pass. The IntelliJ coverage report for the whole suite is committed in `HVAC-System/coverageReport/` (open `index.html`).

Jenkins runs the same build from the `Jenkinsfile` at the repository root, in four stages: Checkout, Build, Test and Publish. The Publish stage records the JUnit results and archives the HTML report.

## Layout

| Path | Contents |
|---|---|
| `HVAC-System/src/src` | The eight classes under test (package `src`) |
| `HVAC-System/test/test` | JUnit 5 and Mockito tests (package `test`) |
| `HVAC-System/coverageReport` | IntelliJ coverage report for all 243 tests |
| `HVAC-System/build.gradle` | Gradle build: JUnit 5, Mockito |
| `Jenkinsfile` | Jenkins pipeline |
| `Documentation` | Test plans and analyses, and coverage results for each class |
| `Documentation/CFGs` | Control flow graphs for all eight classes |

## Classes, tests and documents

| Class | Owner | Test file | Tests | Analysis and CFG | Coverage results |
|---|---|---|---|---|---|
| `AutomationRule` | Parth | `AutomationRuleTest.java` | 110 | `AutomationRule Test Analysis.docx`, `CFGs/AutomationRule_CFG.pdf` | `AutomationRule Coverage Results.md` |
| `DeviceSchedule` | Michael | `TestDeviceSchedule.java` | 59 | `DeviceSchedule Testing Plan.docx`, `CFGs/DeviceSchedule CFD.pdf` | `DeviceSchedule Coverage Results.md` |
| `SmartHomeHub` | Mrudhula | `SmartHomeHubTest.java` | 18 | `SmartHomeHub Test Analysis.docx`, `CFGs/SmartHomeHub_CFGs.drawio.pdf` | `SmartHomeHub Coverage Results.md` |
| `HvacSystem` | Marcus | `HvacSystemTest.java` | 17 | `HVAC-testingAnalysis.pdf`, `CFGs/HvacSystem_CFG.pdf` | `HVAC-Results.md` |
| `EnergyTariff` | Michael | `TestEnergyTariff.java` | 16 | `EnergyTariff Testing Plan.docx`, `CFGs/EnergyTariff CFD.pdf` | `EnergyTariff Coverage Results.md` |
| `Main` (integration) | Usha (tests), Parth (CFG and analysis) | `MainIntegrationTest.java` | 13 | `Main Test Analysis.docx`, `CFGs/Main_CFG.pdf` | `Main Integration Coverage Results.md` |
| `SmartDevice` | Mrudhula | `SmartDeviceTest.java` | 7 | `SmartDevice Test Analysis.docx`, `CFGs/SmartDevice_CFGs-SmartDevice CFGs.drawio.pdf` | `SmartDevice Coverage Results.md` |
| `SensorReading` | Marcus | `SensorReadingTest.java` | 3 | `SensorReading-testingAnalysis.pdf`, `CFGs/SensorReading_CFG.pdf` | `SensorReading-Results.md` |

Every class except `Main` reaches 100% line and branch coverage, and all planned paths and DU pairs are covered. `Main` reaches every reachable line and branch; its one unreachable branch and the default constructor are explained in its coverage results.
