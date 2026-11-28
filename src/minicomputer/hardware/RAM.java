package minicomputer.hardware;

/**
 * Represents the computer's main memory (capacity measured in MB).
 * Memory can only be allocated or released through validated methods.
 */
public class RAM {

    private final int totalCapacityMB;
    private int usedMemoryMB;

    public RAM(int totalCapacityMB) {
        if (totalCapacityMB <= 0) {
            throw new IllegalArgumentException("RAM capacity must be positive.");
        }
        this.totalCapacityMB = totalCapacityMB;
        this.usedMemoryMB = 0;
    }

    public int getTotalCapacityMB() {
        return totalCapacityMB;
    }

    public int getUsedMemoryMB() {
        return usedMemoryMB;
    }

    public int getAvailableMemoryMB() {
        return totalCapacityMB - usedMemoryMB;
    }

    /**
     * Allocates memory.
     * @return true on success, false if the amount is not positive or exceeds available memory.
     */
    public boolean allocate(int amountMB) {
        if (amountMB <= 0 || amountMB > getAvailableMemoryMB()) {
            return false;
        }
        usedMemoryMB += amountMB;
        return true;
    }

    /**
     * Releases memory.
     * @return true on success, false if the amount is not positive or more than what is in use.
     */
    public boolean release(int amountMB) {
        if (amountMB <= 0 || amountMB > usedMemoryMB) {
            return false;
        }
        usedMemoryMB -= amountMB;
        return true;
    }

    /** Frees all memory (used when the computer shuts down). */
    public void releaseAll() {
        usedMemoryMB = 0;
    }

    public String getSpecifications() {
        return "RAM: " + totalCapacityMB + " MB total";
    }

    public void displayMemoryStatus() {
        System.out.println("RAM total:     " + totalCapacityMB + " MB");
        System.out.println("RAM used:      " + usedMemoryMB + " MB");
        System.out.println("RAM available: " + getAvailableMemoryMB() + " MB");
    }

    @Override
    public String toString() {
        return getSpecifications();
    }
}
