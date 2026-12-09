# Control Flow Graphs

One control flow graph (CFG) file for each of the eight classes. The node numbers in these graphs are the ones used in each class's analysis document and coverage results.

| Class | Owner | CFG | Methods shown |
|---|---|---|---|
| AutomationRule | Parth | [AutomationRule_CFG.pdf](AutomationRule_CFG.pdf) | `evaluateEmergencyCoolingTrigger()` (14 nodes, 8 paths) |
| DeviceSchedule | Michael | [DeviceSchedule CFD.pdf](<DeviceSchedule CFD.pdf>) | Constructor, `isWithinSchedule()`, `getTargetTemperature()` |
| EnergyTariff | Michael | [EnergyTariff CFD.pdf](<EnergyTariff CFD.pdf>) | `calculateBill()` (7 nodes, 4 paths) |
| HvacSystem | Marcus | [HvacSystem_CFG.pdf](HvacSystem_CFG.pdf) | Constructor, `adjustFanSpeed()` |
| SensorReading | Marcus | [SensorReading_CFG.pdf](SensorReading_CFG.pdf) | The three getters |
| SmartDevice | Mrudhula | [SmartDevice_CFGs-SmartDevice CFGs.drawio.pdf](<SmartDevice_CFGs-SmartDevice CFGs.drawio.pdf>) | Constructor, getters, `setStatus()` |
| SmartHomeHub | Mrudhula | [SmartHomeHub_CFGs.drawio.pdf](SmartHomeHub_CFGs.drawio.pdf) | Constructor, the two delegating methods, `getActiveDeviceCount()` loop |
| Main | Parth | [Main_CFG.pdf](Main_CFG.pdf) | `main()` (36 nodes, 1 feasible path) |

The HvacSystem and SensorReading graphs are the first page of [HVAC-testingAnalysis.pdf](../TestAnalysis/HVAC-testingAnalysis.pdf) and [SensorReading-testingAnalysis.pdf](../TestAnalysis/SensorReading-testingAnalysis.pdf) in the TestAnalysis folder, which also contain the rest of their analysis.

How the graphs were used for path and DU-pair analysis is explained in [Test Design Summary](<../Test Design Summary.md>).
