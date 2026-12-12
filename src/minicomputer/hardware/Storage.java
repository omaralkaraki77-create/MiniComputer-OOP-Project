package minicomputer.hardware;

/**
 * Abstract storage device (capacity measured in GB).
 * Holds what every storage device has in common: a name, a capacity and the used space.
 * Each concrete device (HDD, SSD) decides HOW data is read and written,
 * so readData and writeData are abstract.
 */
public abstract class Storage {

    private final String deviceName;
    private final int totalCapacityGB;
    private int usedCapacityGB;

    protected Storage(String deviceName, int totalCapacityGB) {
        if (deviceName == null || deviceName.trim().isEmpty()) {
            throw new IllegalArgumentException("Storage device name cannot be empty.");
        }
        if (totalCapacityGB <= 0) {
            throw new IllegalArgumentException("Storage capacity must be positive.");
        }
        this.deviceName = deviceName.trim();
        this.totalCapacityGB = totalCapacityGB;
        this.usedCapacityGB = 0;
    }

    // ---- Abstract operations: every device type implements its own ----

    /** Short type name, for example "HDD" or "SSD". */
    public abstract String getStorageType();

    /**
     * Writes (stores) data and reports the simulated time it took.
     * @return true on success, false if the size is not positive or there is not enough space.
     */
    public abstract boolean writeData(int sizeGB);

    /**
     * Reads data that is already stored and reports the simulated time it took.
     * @return true on success, false if the size is not positive or larger than the stored data.
     */
    public abstract boolean readData(int sizeGB);

    // ---- Shared helpers for subclasses ----

    /** Reserves space for new data. Used by subclasses inside writeData. */
    protected boolean reserveSpace(int sizeGB) {
        if (sizeGB <= 0 || sizeGB > getAvailableCapacityGB()) {
            return false;
        }
        usedCapacityGB += sizeGB;
        return true;
    }

    /** Checks that the requested amount of data exists on the device. */
    protected boolean canRead(int sizeGB) {
        return sizeGB > 0 && sizeGB <= usedCapacityGB;
    }

    /** Simulated transfer time in seconds for a given size and speed. */
    protected static double transferSeconds(int sizeGB, double speedMBps) {
        return sizeGB * 1024.0 / speedMBps;
    }

    // ---- Common behaviour ----

    public String getDeviceName() {
        return deviceName;
    }

    public int getTotalCapacityGB() {
        return totalCapacityGB;
    }

    public int getUsedCapacityGB() {
        return usedCapacityGB;
    }

    public int getAvailableCapacityGB() {
        return totalCapacityGB - usedCapacityGB;
    }

    /**
     * Simulates deleting data.
     * @return true on success, false if the size is not positive or more than what is stored.
     */
    public boolean removeData(int sizeGB) {
        if (sizeGB <= 0 || sizeGB > usedCapacityGB) {
            return false;
        }
        usedCapacityGB -= sizeGB;
        return true;
    }

    public String getSpecifications() {
        return "Storage: " + getStorageType() + " " + deviceName + " | " + totalCapacityGB + " GB total";
    }

    public void displayStorageStatus() {
        System.out.println(getSpecifications());
        System.out.println("Storage used:      " + usedCapacityGB + " GB");
        System.out.println("Storage available: " + getAvailableCapacityGB() + " GB");
    }

    @Override
    public String toString() {
        return getSpecifications();
    }
}
