package minicomputer.app;

import java.util.Scanner;

import minicomputer.core.Computer;
import minicomputer.hardware.CPU;
import minicomputer.hardware.RAM;
import minicomputer.hardware.Storage;

/**
 * Console application for the MiniComputer simulator (Phase 1).
 */
public class Main {

    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== MiniComputer Simulator - Phase 1 ===");
        Computer computer = createComputer();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");
            System.out.println();
            switch (choice) {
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
                case 6:
                    computer.getRam().displayMemoryStatus();
                    break;
                case 7: {
                    int mb = readInt("Amount of RAM to allocate (MB): ");
                    if (!computer.isPoweredOn()) {
                        System.out.println("Error: power on the computer first.");
                    } else if (computer.allocateMemory(mb)) {
                        System.out.println("Allocated " + mb + " MB.");
                    } else {
                        System.out.println("Error: invalid amount or not enough RAM (available: "
                                + computer.getRam().getAvailableMemoryMB() + " MB).");
                    }
                    break;
                }
                case 8: {
                    int mb = readInt("Amount of RAM to release (MB): ");
                    if (!computer.isPoweredOn()) {
                        System.out.println("Error: power on the computer first.");
                    } else if (computer.releaseMemory(mb)) {
                        System.out.println("Released " + mb + " MB.");
                    } else {
                        System.out.println("Error: invalid amount (in use: "
                                + computer.getRam().getUsedMemoryMB() + " MB).");
                    }
                    break;
                }
                case 9:
                    computer.getStorage().displayStorageStatus();
                    break;
                case 10: {
                    int gb = readInt("Size of data to store (GB): ");
                    if (!computer.isPoweredOn()) {
                        System.out.println("Error: power on the computer first.");
                    } else if (computer.storeData(gb)) {
                        System.out.println("Stored " + gb + " GB.");
                    } else {
                        System.out.println("Error: invalid size or not enough space (available: "
                                + computer.getStorage().getAvailableCapacityGB() + " GB).");
                    }
                    break;
                }
                case 11: {
                    int gb = readInt("Size of data to remove (GB): ");
                    if (!computer.isPoweredOn()) {
                        System.out.println("Error: power on the computer first.");
                    } else if (computer.removeData(gb)) {
                        System.out.println("Removed " + gb + " GB.");
                    } else {
                        System.out.println("Error: invalid size (stored: "
                                + computer.getStorage().getUsedCapacityGB() + " GB).");
                    }
                    break;
                }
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
        System.out.println("----------- MENU -----------");
        System.out.println(" 1. Power on");
        System.out.println(" 2. Shut down");
        System.out.println(" 3. Show computer specifications");
        System.out.println(" 4. Show power status");
        System.out.println(" 5. Show CPU info");
        System.out.println(" 6. Show RAM status");
        System.out.println(" 7. Allocate RAM");
        System.out.println(" 8. Release RAM");
        System.out.println(" 9. Show storage status");
        System.out.println("10. Store data");
        System.out.println("11. Remove data");
        System.out.println(" 0. Exit");
    }

    /** Lets the user build a computer; invalid values are rejected and asked again. */
    private static Computer createComputer() {
        while (true) {
            try {
                System.out.println("Configure your computer (press Enter for the default value).");
                String name = readText("Computer name [MiniPC]: ", "MiniPC");
                String cpuModel = readText("CPU model [Intel i5]: ", "Intel i5");
                int cores = readIntDefault("CPU cores [4]: ", 4);
                double clock = readDoubleDefault("Clock speed GHz [3.2]: ", 3.2);
                int ramMB = readIntDefault("RAM capacity MB [8192]: ", 8192);
                String storageName = readText("Storage name [Disk 1]: ", "Disk 1");
                int storageGB = readIntDefault("Storage capacity GB [512]: ", 512);

                CPU cpu = new CPU(cpuModel, cores, clock);
                RAM ram = new RAM(ramMB);
                Storage storage = new Storage(storageName, storageGB);
                Computer computer = new Computer(name, cpu, ram, storage);
                System.out.println("\nComputer created:");
                computer.displaySpecifications();
                return computer;
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid configuration: " + e.getMessage() + " Please try again.\n");
            }
        }
    }

    // ---- Input helpers ----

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
