package minicomputer.peripherals;

/** A printer that counts the pages it has printed. */
public class Printer extends PeripheralDevice {

    private final boolean color;
    private int pagesPrinted;

    public Printer(String deviceName, boolean color) {
        super(deviceName);
        this.color = color;
        this.pagesPrinted = 0;
    }

    public boolean isColor() {
        return color;
    }

    public int getPagesPrinted() {
        return pagesPrinted;
    }

    @Override
    public String getDeviceType() {
        return "Printer";
    }

    @Override
    public void operate() {
        if (!isConnected()) {
            System.out.println(getDeviceName() + ": cannot print, printer is not connected.");
            return;
        }
        pagesPrinted++;
        System.out.println("[Printer] " + getDeviceName() + " printed test page #" + pagesPrinted
                + (color ? " in color." : " in black and white."));
    }

    @Override
    public String getDeviceInfo() {
        return super.getDeviceInfo() + " | " + (color ? "Color" : "B/W") + " | Pages printed: " + pagesPrinted;
    }
}
