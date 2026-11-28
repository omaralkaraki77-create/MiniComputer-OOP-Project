# MiniComputer – Object-Oriented Computer System Simulator

Object-Oriented Programming course project (Fall 2026), written in Java.

**Group members:** Omar Karaki

Ameer Khashan

## Phase 1 – Basic Computer System and Hardware Components

Phase 1 covers classes, objects, constructors, encapsulation and Has-a relationships (composition).

### Packages

| Package | Classes | Responsibility |
|---|---|---|
| `minicomputer.hardware` | `CPU`, `RAM`, `Storage` | Individual hardware components and their own validation |
| `minicomputer.core` | `Computer` | The whole system; owns and coordinates the hardware |
| `minicomputer.app` | `Main` | Console menu |

### UML Class Diagram (Phase 1)

```mermaid
classDiagram
    direction LR

    class Computer {
        -String name
        -CPU cpu
        -RAM ram
        -Storage storage
        -boolean poweredOn
        +Computer(String name, CPU cpu, RAM ram, Storage storage)
        +powerOn() boolean
        +shutDown() boolean
        +isPoweredOn() boolean
        +getPowerStatus() String
        +allocateMemory(int amountMB) boolean
        +releaseMemory(int amountMB) boolean
        +storeData(int sizeGB) boolean
        +removeData(int sizeGB) boolean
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
        -String deviceName
        -int totalCapacityGB
        -int usedCapacityGB
        +Storage(String deviceName, int totalCapacityGB)
        +getDeviceName() String
        +getTotalCapacityGB() int
        +getUsedCapacityGB() int
        +getAvailableCapacityGB() int
        +storeData(int sizeGB) boolean
        +removeData(int sizeGB) boolean
        +getSpecifications() String
        +displayStorageStatus() void
    }

    class Main {
        +main(String[] args)$ void
    }

    Computer *-- "1" CPU : has-a
    Computer *-- "1" RAM : has-a
    Computer *-- "1" Storage : has-a
    Main ..> Computer : uses
```

### Design notes

- **Encapsulation:** every attribute is `private`. State changes only through methods that check their input (for example, `RAM.allocate` refuses negative amounts or more than what is free).
- **Validation:** constructors reject empty names and zero or negative capacities. Operations return `boolean` so the caller knows if they worked. Custom exceptions come in Phase 3.
- **Has-a (composition):** `Computer` holds one `CPU`, one `RAM` and one `Storage`, and works with them only through their public methods.
- **Object interaction:**
  - `powerOn()` resets the CPU registers.
  - `shutDown()` frees all RAM and resets the CPU.
  - RAM and storage operations are refused while the computer is OFF.

### How to run

Requires a JDK (8 or newer).

```
javac -d out src/minicomputer/hardware/*.java src/minicomputer/core/*.java src/minicomputer/app/*.java
java -cp out minicomputer.app.Main
```

### Demo checklist

1. Create a computer (press Enter to use the defaults, or type a negative capacity to see validation).
2. Try to allocate RAM while OFF → refused.
3. Power on → allocate 2048 MB → show RAM status.
4. Allocate more than available → refused.
5. Release memory, store and remove data, show specifications.
6. Shut down → RAM is cleared.
