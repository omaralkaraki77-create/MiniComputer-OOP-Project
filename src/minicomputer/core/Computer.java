package minicomputer.core;

import minicomputer.hardware.CPU;
import minicomputer.hardware.RAM;
import minicomputer.hardware.Storage;

/**
 * Represents the complete computer system.
 * A Computer HAS-A CPU, a RAM module and a Storage device (composition),
 * and coordinates them through their public methods only.
 */
public class Computer {

    private final String name;
    private final CPU cpu;
    private final RAM ram;
    private final Storage storage;
    private boolean poweredOn;

    public Computer(String name, CPU cpu, RAM ram, Storage storage) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Computer name cannot be empty.");
        }
        if (cpu == null || ram == null || storage == null) {
            throw new IllegalArgumentException("A computer needs a CPU, RAM and storage.");
        }
        this.name = name.trim();
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.poweredOn = false;
    }

    // ---- Power control ----

    /** Powers on the computer and resets CPU registers. Returns false if it is already on. */
    public boolean powerOn() {
        if (poweredOn) {
            return false;
        }
        cpu.reset();
        poweredOn = true;
        return true;
    }

    /** Shuts down the computer, clears RAM and resets the CPU. Returns false if it is already off. */
    public boolean shutDown() {
        if (!poweredOn) {
            return false;
        }
        ram.releaseAll();
        cpu.reset();
        poweredOn = false;
        return true;
    }

    public boolean isPoweredOn() {
        return poweredOn;
    }

    public String getPowerStatus() {
        return poweredOn ? "ON" : "OFF";
    }

    // ---- Operations that go through the hardware objects ----

    /** RAM can only be allocated while the computer is on. */
    public boolean allocateMemory(int amountMB) {
        return poweredOn && ram.allocate(amountMB);
    }

    public boolean releaseMemory(int amountMB) {
        return poweredOn && ram.release(amountMB);
    }

    /** Data can only be written to storage while the computer is on. */
    public boolean storeData(int sizeGB) {
        return poweredOn && storage.storeData(sizeGB);
    }

    public boolean removeData(int sizeGB) {
        return poweredOn && storage.removeData(sizeGB);
    }

    // ---- Hardware information ----

    public String getName() {
        return name;
    }

    public CPU getCpu() {
        return cpu;
    }

    public RAM getRam() {
        return ram;
    }

    public Storage getStorage() {
        return storage;
    }

    public void displaySpecifications() {
        System.out.println("===== " + name + " =====");
        System.out.println(cpu.getSpecifications());
        System.out.println(ram.getSpecifications());
        System.out.println(storage.getSpecifications());
        System.out.println("Power: " + getPowerStatus());
    }

    public void displayPowerStatus() {
        System.out.println(name + " is " + getPowerStatus());
    }
}
