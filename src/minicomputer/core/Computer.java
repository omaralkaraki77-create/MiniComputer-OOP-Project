package minicomputer.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import minicomputer.hardware.CPU;
import minicomputer.hardware.RAM;
import minicomputer.hardware.Storage;
import minicomputer.peripherals.Connectable;

public class Computer {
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

    public boolean powerOn() {
        if (poweredOn) {
            return false;
        }
        cpu.reset();
        poweredOn = true;
        return true;
    }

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

    public boolean allocateMemory(int amountMB) {
        return poweredOn && ram.allocate(amountMB);
    }

    public boolean releaseMemory(int amountMB) {
        return poweredOn && ram.release(amountMB);
    }

    public boolean writeData(int sizeGB) {
        return poweredOn && storage.writeData(sizeGB);
    }

    public boolean readData(int sizeGB) {
        return poweredOn && storage.readData(sizeGB);
    }

    public boolean removeData(int sizeGB) {
        return poweredOn && storage.removeData(sizeGB);
    }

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

    public boolean replaceStorage(Storage newStorage) {
        if (poweredOn || newStorage == null || newStorage == storage) {
            return false;
        }
        storage = newStorage;
        return true;
    }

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

    public boolean useAllDevices() {
        if (!poweredOn || peripherals.isEmpty()) {
            return false;
        }
        for (Connectable device : peripherals) {
            device.operate();
        }
        return true;
    }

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
