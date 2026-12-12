package minicomputer.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import minicomputer.hardware.CPU;
import minicomputer.hardware.RAM;
import minicomputer.hardware.Storage;
import minicomputer.peripherals.Connectable;

/**
 * Represents the complete computer system.
 * A Computer HAS-A CPU, a RAM module and a Storage device (composition),
 * and a list of peripheral devices. It works with storage only through the
 * abstract Storage type and with peripherals only through the Connectable
 * interface, so any HDD/SSD or any new device type plugs in without changes here.
 */
public class Computer {

    /** Number of ports available for peripherals. */
    public static final int MAX_PERIPHERALS = 4;

    private final String name;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean poweredOn;
    private final List<Connectable> peripherals;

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
        this.peripherals = new ArrayList<Connectable>();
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

    // ---- RAM operations ----

    /** RAM can only be allocated while the computer is on. */
    public boolean allocateMemory(int amountMB) {
        return poweredOn && ram.allocate(amountMB);
    }

    public boolean releaseMemory(int amountMB) {
        return poweredOn && ram.release(amountMB);
    }

    // ---- Storage operations (polymorphic: HDD and SSD respond differently) ----

    /** Writes data to the installed storage device. Only while the computer is on. */
    public boolean writeData(int sizeGB) {
        return poweredOn && storage.writeData(sizeGB);
    }

    /** Reads data from the installed storage device. Only while the computer is on. */
    public boolean readData(int sizeGB) {
        return poweredOn && storage.readData(sizeGB);
    }

    public boolean removeData(int sizeGB) {
        return poweredOn && storage.removeData(sizeGB);
    }

    // ---- Hardware upgrades: internal parts can only be changed while powered off ----

    public boolean replaceCpu(CPU newCpu) {
        if (poweredOn || newCpu == null || newCpu == cpu) {
            return false;
        }
        cpu = newCpu;
        return true;
    }

    public boolean replaceRam(RAM newRam) {
        if (poweredOn || newRam == null || newRam == ram) {
            return false;
        }
        ram = newRam;
        return true;
    }

    /** Accepts any Storage subclass, for example replacing an HDD with an SSD. */
    public boolean replaceStorage(Storage newStorage) {
        if (poweredOn || newStorage == null || newStorage == storage) {
            return false;
        }
        storage = newStorage;
        return true;
    }

    // ---- Peripheral management through the Connectable interface ----

    /**
     * Connects a peripheral device.
     * @return false if the device is null, a device with the same name is already
     *         connected, or all ports are in use.
     */
    public boolean connectDevice(Connectable device) {
        if (device == null || peripherals.size() >= MAX_PERIPHERALS
                || findDevice(device.getDeviceName()) != null) {
            return false;
        }
        if (!device.connect()) {
            return false;
        }
        peripherals.add(device);
        return true;
    }

    /** Disconnects the device with the given name. Returns false if no such device is connected. */
    public boolean disconnectDevice(String deviceName) {
        Connectable device = findDevice(deviceName);
        if (device == null) {
            return false;
        }
        device.disconnect();
        peripherals.remove(device);
        return true;
    }

    public Connectable findDevice(String deviceName) {
        if (deviceName == null) {
            return null;
        }
        for (Connectable device : peripherals) {
            if (device.getDeviceName().equalsIgnoreCase(deviceName.trim())) {
                return device;
            }
        }
        return null;
    }

    /** Read-only view, so other classes cannot change the list directly. */
    public List<Connectable> getConnectedDevices() {
        return Collections.unmodifiableList(peripherals);
    }

    public int getFreePorts() {
        return MAX_PERIPHERALS - peripherals.size();
    }

    public void displayConnectedDevices() {
        if (peripherals.isEmpty()) {
            System.out.println("No peripheral devices connected.");
            return;
        }
        System.out.println("Connected devices (" + peripherals.size() + "/" + MAX_PERIPHERALS + "):");
        for (int i = 0; i < peripherals.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + peripherals.get(i).getDeviceInfo());
        }
    }

    /**
     * Calls operate() on every connected device. The same call does something
     * different for each device type (runtime polymorphism).
     * @return false if the computer is off or no devices are connected.
     */
    public boolean useAllDevices() {
        if (!poweredOn || peripherals.isEmpty()) {
            return false;
        }
        for (Connectable device : peripherals) {
            device.operate();
        }
        return true;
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
        System.out.println("Peripherals: " + peripherals.size() + " connected, " + getFreePorts() + " free ports");
        System.out.println("Power: " + getPowerStatus());
    }

    public void displayPowerStatus() {
        System.out.println(name + " is " + getPowerStatus());
    }
}
