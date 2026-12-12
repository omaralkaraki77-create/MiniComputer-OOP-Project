package minicomputer.hardware;

/**
 * Hard Disk Drive: data sits on spinning platters, so every operation
 * pays a seek time and the transfer speed depends on the rotation speed (RPM).
 */
public class HDD extends Storage {

    private final int rpm;

    public HDD(String deviceName, int totalCapacityGB, int rpm) {
        super(deviceName, totalCapacityGB);
        if (rpm <= 0) {
            throw new IllegalArgumentException("HDD rotation speed (RPM) must be positive.");
        }
        this.rpm = rpm;
    }

    public int getRpm() {
        return rpm;
    }

    /** Faster platters move data faster: 7200 RPM ~ 160 MB/s, slower disks ~ 100 MB/s. */
    private double getReadSpeedMBps() {
        return rpm >= 7200 ? 160 : 100;
    }

    private double getWriteSpeedMBps() {
        return getReadSpeedMBps() * 0.9;
    }

    /** Time for the read/write head to reach the data, in seconds. */
    private double getSeekTimeSeconds() {
        return rpm >= 7200 ? 0.009 : 0.012;
    }

    @Override
    public String getStorageType() {
        return "HDD";
    }

    @Override
    public boolean writeData(int sizeGB) {
        if (!reserveSpace(sizeGB)) {
            return false;
        }
        double seconds = getSeekTimeSeconds() + transferSeconds(sizeGB, getWriteSpeedMBps());
        System.out.printf("[HDD] Platters spinning at %d RPM, head moved to free sectors. Wrote %d GB in %.2f s.%n",
                rpm, sizeGB, seconds);
        return true;
    }

    @Override
    public boolean readData(int sizeGB) {
        if (!canRead(sizeGB)) {
            return false;
        }
        double seconds = getSeekTimeSeconds() + transferSeconds(sizeGB, getReadSpeedMBps());
        System.out.printf("[HDD] Platters spinning at %d RPM, head seeking the data. Read %d GB in %.2f s.%n",
                rpm, sizeGB, seconds);
        return true;
    }

    @Override
    public String getSpecifications() {
        return super.getSpecifications() + " | " + rpm + " RPM";
    }
}
