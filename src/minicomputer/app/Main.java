package minicomputer.app;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import minicomputer.core.Computer;
import minicomputer.hardware.CPU;
import minicomputer.hardware.HDD;
import minicomputer.hardware.RAM;
import minicomputer.hardware.SSD;
import minicomputer.hardware.Storage;
import minicomputer.peripherals.Connectable;
import minicomputer.peripherals.Keyboard;
import minicomputer.peripherals.Monitor;
import minicomputer.peripherals.Printer;

/**
 * Console application for the MiniComputer simulator (Phases 1 and 2).
 */
public class Main {

    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== MiniComputer Simulator - Phase 2 ===");
        Computer computer = createComputer();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");
            System.out.println();
            switch (choice) {
                // ---- Power and information ----
                case 1:
                    System.out.println(computer.powerOn()
                            ? "Computer powered ON."
                            : "The computer is already ON.");
                    break;
                case 2:
                    System.out.println(computer.shutDown()
                            ? "Computer shut down. RAM cleared."
                            : "The computer is already OFF.");
                    break;
                case 3:
                    computer.displaySpecifications();
                    break;
                case 4:
                    computer.displayPowerStatus();
                    break;
                case 5:
                    computer.getCpu().displaySpecifications();
                    break;
                // ---- RAM ----
                case 6:
                    computer.getRam().displayMemoryStatus();
                    break;
                case 7:
                    allocateRam(computer);
                    break;
                case 8:
                    releaseRam(computer);
                    break;
                // ---- Storage ----
                case 9:
                    computer.getStorage().displayStorageStatus();
                    break;
                case 10:
                    writeData(computer);
                    break;
                case 11:
                    readData(computer);
                    break;
                case 12:
                    removeData(computer);
                    break;
                // ---- Upgrades ----
                case 13:
                    replaceCpu(computer);
                    break;
                case 14:
                    replaceRam(computer);
                    break;
                case 15:
                    replaceStorage(computer);
                    break;
                // ---- Peripherals ----
                case 16:
                    connectDevice(computer);
                    break;
                case 17:
                    disconnectDevice(computer);
                    break;
                case 18:
                    computer.displayConnectedDevices();
                    break;
                case 19:
                    if (!computer.useAllDevices()) {
                        System.out.println(computer.isPoweredOn()
                                ? "No devices connected."
                                : "Error: power on the computer first.");
                    }
                    break;
                // ---- Polymorphism demo ----
                case 20:
                    polymorphismDemo();
                    break;
                case 0:
                    running = false;
                    System.out.println("Goodbye.");
                    break;
                default:
                    System.out.println("Invalid option, try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("------------------ MENU ------------------");
        System.out.println(" Power & info:  1. Power on      2. Shut down");
        System.out.println("                3. Specs         4. Power status   5. CPU info");
        System.out.println(" RAM:           6. RAM status    7. Allocate RAM   8. Release RAM");
        System.out.println(" Storage:       9. Status       10. Write data    11. Read data    12. Remove data");
        System.out.println(" Upgrades:     13. Replace CPU  14. Replace RAM   15. Replace storage");
        System.out.println(" Peripherals:  16. Connect      17. Disconnect    18. Show devices 19. Use all devices");
        System.out.println(" Demo:         20. Polymorphism demo (HDD vs SSD, all device types)");
        System.out.println("                0. Exit");
    }

    // ================= Setup =================

    /** Lets the user build a computer; invalid values are rejected and asked again. */
    private static Computer createComputer() {
        while (true) {
            try {
                System.out.println("Configure your computer (press Enter for the default value).");
                String name = readText("Computer name [MiniPC]: ", "MiniPC");
                CPU cpu = readCpu();
                RAM ram = readRam();
                Storage storage = readStorage();
                Computer computer = new Computer(name, cpu, ram, storage);
                System.out.println("\nComputer created:");
                computer.displaySpecifications();
                return computer;
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid configuration: " + e.getMessage() + " Please try again.\n");
            }
        }
    }

    private static CPU readCpu() {
        String model = readText("CPU model [Intel i5]: ", "Intel i5");
        int cores = readIntDefault("CPU cores [4]: ", 4);
        double clock = readDoubleDefault("Clock speed GHz [3.2]: ", 3.2);
        return new CPU(model, cores, clock);
    }

    private static RAM readRam() {
        return new RAM(readIntDefault("RAM capacity MB [8192]: ", 8192));
    }

    /** Asks for HDD or SSD and returns it as the abstract Storage type. */
    private static Storage readStorage() {
        int type = readIntDefault("Storage type (1 = HDD, 2 = SSD) [1]: ", 1);
        String name = readText("Storage name [Disk 1]: ", "Disk 1");
        int capacity = readIntDefault("Storage capacity GB [512]: ", 512);
        if (type == 1) {
            int rpm = readIntDefault("HDD speed RPM [7200]: ", 7200);
            return new HDD(name, capacity, rpm);
        } else if (type == 2) {
            return new SSD(name, capacity);
        }
        throw new IllegalArgumentException("Storage type must be 1 (HDD) or 2 (SSD).");
    }

    // ================= RAM =================

    private static void allocateRam(Computer computer) {
        int mb = readInt("Amount of RAM to allocate (MB): ");
        if (!computer.isPoweredOn()) {
            System.out.println("Error: power on the computer first.");
        } else if (computer.allocateMemory(mb)) {
            System.out.println("Allocated " + mb + " MB.");
        } else {
            System.out.println("Error: invalid amount or not enough RAM (available: "
                    + computer.getRam().getAvailableMemoryMB() + " MB).");
        }
    }

    private static void releaseRam(Computer computer) {
        int mb = readInt("Amount of RAM to release (MB): ");
        if (!computer.isPoweredOn()) {
            System.out.println("Error: power on the computer first.");
        } else if (computer.releaseMemory(mb)) {
            System.out.println("Released " + mb + " MB.");
        } else {
            System.out.println("Error: invalid amount (in use: "
                    + computer.getRam().getUsedMemoryMB() + " MB).");
        }
    }

    // ================= Storage =================

    private static void writeData(Computer computer) {
        int gb = readInt("Size of data to write (GB): ");
        if (!computer.isPoweredOn()) {
            System.out.println("Error: power on the computer first.");
        } else if (!computer.writeData(gb)) {
            System.out.println("Error: invalid size or not enough space (available: "
                    + computer.getStorage().getAvailableCapacityGB() + " GB).");
        }
    }

    private static void readData(Computer computer) {
        int gb = readInt("Size of data to read (GB): ");
        if (!computer.isPoweredOn()) {
            System.out.println("Error: power on the computer first.");
        } else if (!computer.readData(gb)) {
            System.out.println("Error: invalid size (stored: "
                    + computer.getStorage().getUsedCapacityGB() + " GB).");
        }
    }

    private static void removeData(Computer computer) {
        int gb = readInt("Size of data to remove (GB): ");
        if (!computer.isPoweredOn()) {
            System.out.println("Error: power on the computer first.");
        } else if (computer.removeData(gb)) {
            System.out.println("Removed " + gb + " GB.");
        } else {
            System.out.println("Error: invalid size (stored: "
                    + computer.getStorage().getUsedCapacityGB() + " GB).");
        }
    }

    // ================= Upgrades =================

    private static boolean checkPoweredOffForUpgrade(Computer computer) {
        if (computer.isPoweredOn()) {
            System.out.println("Error: shut down the computer before replacing internal hardware.");
            return false;
        }
        return true;
    }

    private static void replaceCpu(Computer computer) {
        if (!checkPoweredOffForUpgrade(computer)) {
            return;
        }
        try {
            String oldCpu = computer.getCpu().getSpecifications();
            CPU newCpu = readCpu();
            if (computer.replaceCpu(newCpu)) {
                System.out.println("CPU replaced.\n  Old: " + oldCpu + "\n  New: " + newCpu.getSpecifications());
            } else {
                System.out.println("Error: CPU could not be replaced.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid CPU: " + e.getMessage());
        }
    }

    private static void replaceRam(Computer computer) {
        if (!checkPoweredOffForUpgrade(computer)) {
            return;
        }
        try {
            int oldCapacity = computer.getRam().getTotalCapacityMB();
            RAM newRam = readRam();
            if (computer.replaceRam(newRam)) {
                System.out.println("RAM replaced: " + oldCapacity + " MB -> " + newRam.getTotalCapacityMB() + " MB.");
            } else {
                System.out.println("Error: RAM could not be replaced.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid RAM: " + e.getMessage());
        }
    }

    private static void replaceStorage(Computer computer) {
        if (!checkPoweredOffForUpgrade(computer)) {
            return;
        }
        try {
            String oldStorage = computer.getStorage().getSpecifications();
            Storage newStorage = readStorage();
            if (computer.replaceStorage(newStorage)) {
                System.out.println("Storage replaced.\n  Old: " + oldStorage + "\n  New: " + newStorage.getSpecifications());
            } else {
                System.out.println("Error: storage could not be replaced.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid storage: " + e.getMessage());
        }
    }

    // ================= Peripherals =================

    private static void connectDevice(Computer computer) {
        if (computer.getFreePorts() == 0) {
            System.out.println("Error: all " + Computer.MAX_PERIPHERALS + " ports are in use.");
            return;
        }
        try {
            int type = readInt("Device type (1 = Printer, 2 = Keyboard, 3 = Monitor): ");
            Connectable device;
            if (type == 1) {
                String name = readText("Printer name [Office Printer]: ", "Office Printer");
                boolean color = readText("Color printer? (y/n) [y]: ", "y").equalsIgnoreCase("y");
                device = new Printer(name, color);
            } else if (type == 2) {
                String name = readText("Keyboard name [USB Keyboard]: ", "USB Keyboard");
                String layout = readText("Layout [US]: ", "US");
                device = new Keyboard(name, layout);
            } else if (type == 3) {
                String name = readText("Monitor name [Main Monitor]: ", "Main Monitor");
                double size = readDoubleDefault("Screen size inches [24]: ", 24);
                int width = readIntDefault("Width px [1920]: ", 1920);
                int height = readIntDefault("Height px [1080]: ", 1080);
                device = new Monitor(name, size, width, height);
            } else {
                System.out.println("Invalid device type.");
                return;
            }
            if (computer.connectDevice(device)) {
                System.out.println("Connected: " + device.getDeviceInfo());
            } else {
                System.out.println("Error: a device named \"" + device.getDeviceName() + "\" is already connected.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid device: " + e.getMessage());
        }
    }

    private static void disconnectDevice(Computer computer) {
        computer.displayConnectedDevices();
        if (computer.getConnectedDevices().isEmpty()) {
            return;
        }
        String name = readText("Name of the device to disconnect: ", "");
        System.out.println(computer.disconnectDevice(name)
                ? "Disconnected \"" + name + "\"."
                : "Error: no connected device named \"" + name + "\".");
    }

    // ================= Polymorphism demo =================

    /**
     * Shows that the same method call gives different behaviour depending on
     * the real object type, while the code only knows the parent type.
     */
    private static void polymorphismDemo() {
        System.out.println("--- Storage: same calls on a List<Storage> ---");
        List<Storage> drives = new ArrayList<Storage>();
        drives.add(new HDD("Demo HDD", 1000, 7200));
        drives.add(new SSD("Demo SSD", 1000));
        for (Storage drive : drives) {
            System.out.println(drive.getSpecifications());
            drive.writeData(20);
            drive.readData(20);
        }

        System.out.println("\n--- Peripherals: same calls on a List<Connectable> ---");
        List<Connectable> devices = new ArrayList<Connectable>();
        devices.add(new Printer("Demo Printer", true));
        devices.add(new Keyboard("Demo Keyboard", "AR"));
        devices.add(new Monitor("Demo Monitor", 27, 2560, 1440));
        for (Connectable device : devices) {
            device.connect();
            System.out.println(device.getDeviceInfo());
            device.operate();
        }
    }

    // ================= Input helpers =================

    private static String readText(String prompt, String defaultValue) {
        System.out.print(prompt);
        String line = input.nextLine().trim();
        return line.isEmpty() ? defaultValue : line;
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static int readIntDefault(String prompt, int defaultValue) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            if (line.isEmpty()) {
                return defaultValue;
            }
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDoubleDefault(String prompt, double defaultValue) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            if (line.isEmpty()) {
                return defaultValue;
            }
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}
