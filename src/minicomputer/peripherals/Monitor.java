package minicomputer.peripherals;

/** A monitor with a screen size and resolution. */
public class Monitor extends PeripheralDevice {

    private final double sizeInches;
    private final int widthPx;
    private final int heightPx;

    public Monitor(String deviceName, double sizeInches, int widthPx, int heightPx) {
        super(deviceName);
        if (sizeInches <= 0) {
            throw new IllegalArgumentException("Monitor size must be positive.");
        }
        if (widthPx <= 0 || heightPx <= 0) {
            throw new IllegalArgumentException("Monitor resolution must be positive.");
        }
        this.sizeInches = sizeInches;
        this.widthPx = widthPx;
        this.heightPx = heightPx;
    }

    public double getSizeInches() {
        return sizeInches;
    }

    public String getResolution() {
        return widthPx + "x" + heightPx;
    }

    @Override
    public String getDeviceType() {
        return "Monitor";
    }

    @Override
    public void operate() {
        if (!isConnected()) {
            System.out.println(getDeviceName() + ": no signal, monitor is not connected.");
            return;
        }
        System.out.printf("[Monitor] %s is displaying the desktop at %s on a %.1f\" screen.%n",
                getDeviceName(), getResolution(), sizeInches);
    }

    @Override
    public String getDeviceInfo() {
        return super.getDeviceInfo() + String.format(" | %.1f\" | %s", sizeInches, getResolution());
    }
}
