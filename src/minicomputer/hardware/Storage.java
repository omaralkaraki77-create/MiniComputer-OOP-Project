package minicomputer.hardware;

/**
 * Represents a storage device (capacity measured in GB).
 * In Phase 2 this class will become abstract with HDD and SSD subclasses.
 */
public class Storage {

    private final String deviceName;
    private final int totalCapacityGB;
    private int usedCapacityGB;

    public Storage(String deviceName, int totalCapacityGB) {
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
     * Simulates storing data.
     * @return true on success, false if the size is not positive or there is not enough space.
     */
    public boolean storeData(int sizeGB) {
        if (sizeGB <= 0 || sizeGB > getAvailableCapacityGB()) {
            return false;
        }
        usedCapacityGB += sizeGB;
        return true;
    }

    /**
     * Simulates removing data.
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
        return "Storage: " + deviceName + " | " + totalCapacityGB + " GB total";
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
