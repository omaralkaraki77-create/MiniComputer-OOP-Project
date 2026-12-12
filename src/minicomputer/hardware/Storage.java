package minicomputer.hardware;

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

    public abstract String getStorageType();

    public abstract boolean writeData(int sizeGB);

    public abstract boolean readData(int sizeGB);

    protected boolean reserveSpace(int sizeGB) {
        if (sizeGB <= 0 || sizeGB > getAvailableCapacityGB()) {
            return false;
        }
        usedCapacityGB += sizeGB;
        return true;
    }

    protected boolean canRead(int sizeGB) {
        return sizeGB > 0 && sizeGB <= usedCapacityGB;
    }

    protected static double transferSeconds(int sizeGB, double speedMBps) {
        return sizeGB * 1024.0 / speedMBps;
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
