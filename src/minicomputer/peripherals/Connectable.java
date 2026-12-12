package minicomputer.peripherals;

/**
 * Capability of any device that can be plugged into a computer.
 * The Computer manages all its peripherals through this type only,
 * so it never depends on a specific device class.
 */
public interface Connectable {

    /** Plugs the device in. Returns false if it is already connected. */
    boolean connect();

    /** Unplugs the device. Returns false if it is already disconnected. */
    boolean disconnect();

    boolean isConnected();

    String getDeviceName();

    /** Short type name, for example "Printer". */
    String getDeviceType();

    /** One-line description of the device and its state. */
    String getDeviceInfo();

    /** Performs the device's main job. Each device does something different. */
    void operate();
}
