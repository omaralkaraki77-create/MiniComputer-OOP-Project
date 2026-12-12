package minicomputer.peripherals;

/** A keyboard with a key layout (for example US or AR). */
public class Keyboard extends PeripheralDevice {

    private final String layout;

    public Keyboard(String deviceName, String layout) {
        super(deviceName);
        if (layout == null || layout.trim().isEmpty()) {
            throw new IllegalArgumentException("Keyboard layout cannot be empty.");
        }
        this.layout = layout.trim().toUpperCase();
    }

    public String getLayout() {
        return layout;
    }

    @Override
    public String getDeviceType() {
        return "Keyboard";
    }

    @Override
    public void operate() {
        if (!isConnected()) {
            System.out.println(getDeviceName() + ": cannot type, keyboard is not connected.");
            return;
        }
        System.out.println("[Keyboard] " + getDeviceName() + " (" + layout + " layout) sent keystrokes: \"Hello, MiniComputer!\"");
    }

    @Override
    public String getDeviceInfo() {
        return super.getDeviceInfo() + " | Layout: " + layout;
    }
}
