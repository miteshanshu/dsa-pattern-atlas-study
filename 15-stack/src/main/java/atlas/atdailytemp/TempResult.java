package atlas.atdailytemp;

import java.util.Arrays;

/** What a daily temperatures pass found: the wait per day, the reads and the stack work. */
public final class TempResult {
    private final int[] waits;
    private final int reads;
    private final int pushes;
    private final int pops;

    public TempResult(int[] waits, int reads, int pushes, int pops) {
        this.waits = Arrays.copyOf(waits, waits.length);
        this.reads = reads;
        this.pushes = pushes;
        this.pops = pops;
    }

    public int[] waits() {
        return Arrays.copyOf(waits, waits.length);
    }

    public int at(int index) {
        return waits[index];
    }

    public int size() {
        return waits.length;
    }

    public int reads() {
        return reads;
    }

    public int pushes() {
        return pushes;
    }

    public int pops() {
        return pops;
    }

    public int waiting() {
        return pushes - pops;
    }

    public int total() {
        int sum = 0;
        for (int wait : waits) {
            sum += wait;
        }
        return sum;
    }
}
