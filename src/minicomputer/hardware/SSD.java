package minicomputer.hardware;

/**
 * Solid State Drive: flash memory with no moving parts, so there is no seek time
 * and transfers are much faster than an HDD. Flash cells wear out with writes,
 * so the SSD also tracks how much data has ever been written to it.
 */
public class SSD extends Storage {

    private static final double READ_SPEED_MBPS = 3500;
    private static final double WRITE_SPEED_MBPS = 3000;

    private long totalWrittenGB;

    public SSD(String deviceName, int totalCapacityGB) {
        super(deviceName, totalCapacityGB);
        this.totalWrittenGB = 0;
    }

    public long getTotalWrittenGB() {
        return totalWrittenGB;
    }

    @Override
    public String getStorageType() {
        return "SSD";
    }

    @Override
    public boolean writeData(int sizeGB) {
        if (!reserveSpace(sizeGB)) {
            return false;
        }
        totalWrittenGB += sizeGB;
        double seconds = transferSeconds(sizeGB, WRITE_SPEED_MBPS);
        System.out.printf("[SSD] Flash cells programmed, no moving parts. Wrote %d GB in %.2f s (lifetime writes: %d GB).%n",
                sizeGB, seconds, totalWrittenGB);
        return true;
    }

    @Override
    public boolean readData(int sizeGB) {
        if (!canRead(sizeGB)) {
            return false;
        }
        double seconds = transferSeconds(sizeGB, READ_SPEED_MBPS);
        System.out.printf("[SSD] Flash cells read instantly, no seek time. Read %d GB in %.2f s.%n",
                sizeGB, seconds);
        return true;
    }

    @Override
    public String getSpecifications() {
        return super.getSpecifications() + " | Flash memory";
    }
}
