package minicomputer.peripherals;

/**
 * Common base for peripheral devices.
 * Implements the connection logic once, so Printer, Keyboard and Monitor
 * do not repeat it. Each subclass still defines its own type and operate().
 */
public abstract class PeripheralDevice implements Connectable {

    private final String deviceName;
    private boolean connected;

    protected PeripheralDevice(String deviceName) {
        if (deviceName == null || deviceName.trim().isEmpty()) {
            throw new IllegalArgumentException("Device name cannot be empty.");
        }
        this.deviceName = deviceName.trim();
        this.connected = false;
    }

    @Override
    public boolean connect() {
        if (connected) {
            return false;
        }
        connected = true;
        return true;
    }

    @Override
    public boolean disconnect() {
        if (!connected) {
            return false;
        }
        connected = false;
        return true;
    }

    @Override
    public boolean isConnected() {
        return connected;
    }

    @Override
    public String getDeviceName() {
        return deviceName;
    }

    @Override
    public String getDeviceInfo() {
        return getDeviceType() + " \"" + deviceName + "\" [" + (connected ? "connected" : "disconnected") + "]";
    }

    @Override
    public String toString() {
        return getDeviceInfo();
    }
}
