package minicomputer.hardware;

/**
 * Represents the Central Processing Unit.
 * Holds its specifications and two registers: the accumulator and the program counter.
 * Instruction execution will be added in Phase 3.
 */
public class CPU {

    private final String model;
    private final int cores;
    private final double clockSpeedGHz;

    private int accumulator;
    private int programCounter;

    public CPU(String model, int cores, double clockSpeedGHz) {
        if (model == null || model.trim().isEmpty()) {
            throw new IllegalArgumentException("CPU model cannot be empty.");
        }
        if (cores <= 0) {
            throw new IllegalArgumentException("CPU must have at least one core.");
        }
        if (clockSpeedGHz <= 0) {
            throw new IllegalArgumentException("Clock speed must be positive.");
        }
        this.model = model.trim();
        this.cores = cores;
        this.clockSpeedGHz = clockSpeedGHz;
        reset();
    }

    // ---- Controlled access to CPU state ----

    public String getModel() {
        return model;
    }

    public int getCores() {
        return cores;
    }

    public double getClockSpeedGHz() {
        return clockSpeedGHz;
    }

    public int getAccumulator() {
        return accumulator;
    }

    public void setAccumulator(int value) {
        this.accumulator = value;
    }

    public int getProgramCounter() {
        return programCounter;
    }

    /** Sets the program counter. Returns false if the value is negative. */
    public boolean setProgramCounter(int value) {
        if (value < 0) {
            return false;
        }
        this.programCounter = value;
        return true;
    }

    /** Advances the program counter by one instruction. */
    public void incrementProgramCounter() {
        programCounter++;
    }

    /** Resets both registers to zero. */
    public final void reset() {
        accumulator = 0;
        programCounter = 0;
    }

    public String getSpecifications() {
        return String.format("CPU: %s | Cores: %d | Clock: %.2f GHz", model, cores, clockSpeedGHz);
    }

    public String getRegisterState() {
        return "ACC = " + accumulator + " | PC = " + programCounter;
    }

    public void displaySpecifications() {
        System.out.println(getSpecifications());
        System.out.println("Registers: " + getRegisterState());
    }

    @Override
    public String toString() {
        return getSpecifications();
    }
}
