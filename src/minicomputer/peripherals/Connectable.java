package minicomputer.peripherals;

public interface Connectable {
    boolean connect();

    boolean disconnect();

    boolean isConnected();

    String getDeviceName();

    String getDeviceType();

    String getDeviceInfo();

    void operate();
}
