package minicomputer.hardware;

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

    private double getReadSpeedMBps() {
        return rpm >= 7200 ? 160 : 100;
    }

    private double getWriteSpeedMBps() {
        return getReadSpeedMBps() * 0.9;
    }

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
