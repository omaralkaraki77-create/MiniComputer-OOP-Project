# MiniComputer – Object-Oriented Computer System Simulator

Object-Oriented Programming course project (Fall 2026), written in Java.

**Group members:** Omar Karaki, Ameer Khashan

| Phase | Topics | Status |
|---|---|---|
| Phase 1 | Classes, objects, constructors, encapsulation, composition | Done |
| Phase 2 | Inheritance, abstract classes, interfaces, polymorphism | Done |
| Phase 3 | CPU execution, programs, custom exceptions | Not started |

## Packages

| Package | Classes | Responsibility |
|---|---|---|
| `minicomputer.hardware` | `CPU`, `RAM`, `Storage` (abstract), `HDD`, `SSD` | Internal hardware components and their own validation |
| `minicomputer.peripherals` | `Connectable` (interface), `PeripheralDevice` (abstract), `Printer`, `Keyboard`, `Monitor` | Devices that plug into the computer |
| `minicomputer.core` | `Computer` | The whole system; owns the hardware and manages peripherals |
| `minicomputer.app` | `Main` | Console menu |

## UML Class Diagram (Phase 2)

```mermaid
classDiagram
    direction TB

    class Computer {
        +int MAX_PERIPHERALS$
        -String name
        -CPU cpu
        -RAM ram
        -Storage storage
        -boolean poweredOn
        -List~Connectable~ peripherals
        +Computer(String name, CPU cpu, RAM ram, Storage storage)
        +powerOn() boolean
        +shutDown() boolean
        +isPoweredOn() boolean
        +getPowerStatus() String
        +allocateMemory(int amountMB) boolean
        +releaseMemory(int amountMB) boolean
        +writeData(int sizeGB) boolean
        +readData(int sizeGB) boolean
        +removeData(int sizeGB) boolean
        +replaceCpu(CPU newCpu) boolean
        +replaceRam(RAM newRam) boolean
        +replaceStorage(Storage newStorage) boolean
        +connectDevice(Connectable device) boolean
        +disconnectDevice(String deviceName) boolean
        +findDevice(String deviceName) Connectable
        +getConnectedDevices() List~Connectable~
        +getFreePorts() int
        +displayConnectedDevices() void
        +useAllDevices() boolean
        +getName() String
        +getCpu() CPU
        +getRam() RAM
        +getStorage() Storage
        +displaySpecifications() void
        +displayPowerStatus() void
    }

    class CPU {
        -String model
        -int cores
        -double clockSpeedGHz
        -int accumulator
        -int programCounter
        +CPU(String model, int cores, double clockSpeedGHz)
        +getModel() String
        +getCores() int
        +getClockSpeedGHz() double
        +getAccumulator() int
        +setAccumulator(int value) void
        +getProgramCounter() int
        +setProgramCounter(int value) boolean
        +incrementProgramCounter() void
        +reset() void
        +getSpecifications() String
        +getRegisterState() String
        +displaySpecifications() void
    }

    class RAM {
        -int totalCapacityMB
        -int usedMemoryMB
        +RAM(int totalCapacityMB)
        +getTotalCapacityMB() int
        +getUsedMemoryMB() int
        +getAvailableMemoryMB() int
        +allocate(int amountMB) boolean
        +release(int amountMB) boolean
        +releaseAll() void
        +getSpecifications() String
        +displayMemoryStatus() void
    }

    class Storage {
        <<abstract>>
        -String deviceName
        -int totalCapacityGB
        -int usedCapacityGB
        #Storage(String deviceName, int totalCapacityGB)
        +getStorageType()* String
        +writeData(int sizeGB)* boolean
        +readData(int sizeGB)* boolean
        #reserveSpace(int sizeGB) boolean
        #canRead(int sizeGB) boolean
        #transferSeconds(int sizeGB, double speedMBps)$ double
        +getDeviceName() String
        +getTotalCapacityGB() int
        +getUsedCapacityGB() int
        +getAvailableCapacityGB() int
        +removeData(int sizeGB) boolean
        +getSpecifications() String
        +displayStorageStatus() void
    }

    class HDD {
        -int rpm
        +HDD(String deviceName, int totalCapacityGB, int rpm)
        +getRpm() int
        +getStorageType() String
        +writeData(int sizeGB) boolean
        +readData(int sizeGB) boolean
        +getSpecifications() String
    }

    class SSD {
        -long totalWrittenGB
        +SSD(String deviceName, int totalCapacityGB)
        +getTotalWrittenGB() long
        +getStorageType() String
        +writeData(int sizeGB) boolean
        +readData(int sizeGB) boolean
        +getSpecifications() String
    }

    class Connectable {
        <<interface>>
        +connect() boolean
        +disconnect() boolean
        +isConnected() boolean
        +getDeviceName() String
        +getDeviceType() String
        +getDeviceInfo() String
        +operate() void
    }

    class PeripheralDevice {
        <<abstract>>
        -String deviceName
        -boolean connected
        #PeripheralDevice(String deviceName)
        +connect() boolean
        +disconnect() boolean
        +isConnected() boolean
        +getDeviceName() String
        +getDeviceInfo() String
    }

    class Printer {
        -boolean color
        -int pagesPrinted
        +Printer(String deviceName, boolean color)
        +getDeviceType() String
        +operate() void
        +getDeviceInfo() String
    }

    class Keyboard {
        -String layout
        +Keyboard(String deviceName, String layout)
        +getDeviceType() String
        +operate() void
        +getDeviceInfo() String
    }

    class Monitor {
        -double sizeInches
        -int widthPx
        -int heightPx
        +Monitor(String deviceName, double sizeInches, int widthPx, int heightPx)
        +getResolution() String
        +getDeviceType() String
        +operate() void
        +getDeviceInfo() String
    }

    class Main {
        +main(String[] args)$ void
    }

    Computer *-- "1" CPU : has-a
    Computer *-- "1" RAM : has-a
    Computer *-- "1" Storage : has-a
    Computer o-- "0..4" Connectable : manages
    Storage <|-- HDD
    Storage <|-- SSD
    Connectable <|.. PeripheralDevice
    PeripheralDevice <|-- Printer
    PeripheralDevice <|-- Keyboard
    PeripheralDevice <|-- Monitor
    Main ..> Computer : uses
```

## OOP Design Explanation (Phase 2)

### Inheritance and abstract classes

- **`Storage` is now abstract.** It keeps what every storage device has in common: the name, the capacity, the used space, `removeData()` and the status display. It declares `writeData()`, `readData()` and `getStorageType()` as abstract, because each device does these differently.
- **`HDD` and `SSD` extend `Storage`.** Each implements reading and writing its own way:
  - The `HDD` has spinning platters, so every operation pays a seek time, and its speed depends on its RPM (about 160 MB/s at 7200 RPM).
  - The `SSD` uses flash memory with no seek time and is much faster (about 3000 to 3500 MB/s). It also tracks its lifetime writes, because flash cells wear out.
- **Shared logic lives in `Storage`.** Subclasses reuse the `protected` helpers `reserveSpace()`, `canRead()` and `transferSeconds()`, so the space-checking logic is written once.
- **`PeripheralDevice` is an abstract class that implements `Connectable`.** It contains the connect and disconnect logic once, so `Printer`, `Keyboard` and `Monitor` do not repeat it.

### Interfaces

- **`Connectable`** describes the capability "can be plugged into a computer": `connect()`, `disconnect()`, `isConnected()`, `getDeviceInfo()` and `operate()`.
- **`Computer` only knows `Connectable`.** It stores its peripherals in a `List<Connectable>`. A new device type (for example a webcam) only has to implement the interface; `Computer` does not change.

### Polymorphism (runtime / dynamic dispatch)

- **Storage:** `Computer` holds a `Storage` reference. When it calls `storage.writeData(50)`, Java runs the `HDD` or the `SSD` version depending on the real object. The output and the simulated time are different for each.
- **Peripherals:** `Computer.useAllDevices()` loops over `List<Connectable>` and calls `operate()` on each device. The printer prints a page, the keyboard sends keystrokes and the monitor displays the desktop.
- **Method overriding:** `getSpecifications()` (in `HDD` and `SSD`) and `getDeviceInfo()` (in each device) call the `super` version and add their own details.
- **Demo:** menu option **20** runs the same calls on a `List<Storage>` (an HDD and an SSD) and on a `List<Connectable>` (a printer, a keyboard and a monitor) to show the different responses side by side.

### Hardware upgrades

- **`replaceCpu()`, `replaceRam()` and `replaceStorage()`** only work while the computer is **OFF**, and refuse `null` or the same part.
- **`replaceStorage()` accepts any `Storage`**, so replacing an HDD with an SSD needs no special code.

### Encapsulation (kept from Phase 1)

- **All fields are `private`.**
- **`getConnectedDevices()` returns a read-only list**, so no other class can change the computer's peripherals without going through `connectDevice()` or `disconnectDevice()`.
- **Peripheral rules:** at most 4 devices can be connected, and two devices cannot have the same name.

## Phase 1 summary

- **Encapsulation and validation:** constructors reject empty names and zero or negative capacities. Operations return `boolean` so the caller knows if they worked.
- **Has-a (composition):** `Computer` holds a `CPU`, a `RAM` and a `Storage`.
- **Object interaction:**
  - `powerOn()` resets the CPU registers.
  - `shutDown()` frees all RAM and resets the CPU.
  - RAM and storage operations are refused while the computer is OFF.

## How to run

Requires a JDK (8 or newer). From the project folder:

```
javac -d out src/minicomputer/hardware/*.java src/minicomputer/peripherals/*.java src/minicomputer/core/*.java src/minicomputer/app/*.java
java -cp out minicomputer.app.Main
```

## Demo checklist (Phase 2)

1. Create a computer with an **HDD** (press Enter for all defaults).
2. Power on, then **write 50 GB** (option 10) and **read 20 GB** (option 11). Note the HDD time.
3. Try **Replace storage** (15) while ON → refused.
4. Shut down, **replace storage with an SSD**, power on, and write 50 GB again → much faster.
5. Shut down and **upgrade RAM** to 16384 MB (14).
6. Power on and **connect** a printer, a keyboard and a monitor (16). Try connecting a second device with the same name → refused.
7. **Show devices** (18), then **Use all devices** (19). The same `operate()` call does something different for each device.
8. **Disconnect** the keyboard (17) and show devices again.
9. Run the **polymorphism demo** (20).
