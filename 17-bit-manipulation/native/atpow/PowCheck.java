package atlas.atpow;

/** Three checks for a power of two, and the counters that separate them. */
public final class PowCheck {

    private PowCheck() {
    }

    /** And-ing with one less clears the lowest set bit, so one step is all a power takes. */
    public static PowStats byClearing(int n) {
        require(n);
        int steps = 0;
        int value = n;
        while (value != 0) {
            value = value & (value - 1);
            steps++;
        }
        return new PowStats(steps, steps, steps == 1);
    }

    /** Shifting one place at a time costs the width whatever the value is. */
    public static PowStats byCounting(int n) {
        require(n);
        int steps = 0;
        int ones = 0;
        int value = n;
        while (value != 0) {
            ones += value & 1;
            value >>>= 1;
            steps++;
        }
        return new PowStats(steps, ones, ones == 1);
    }

    /** The machine's own count answers without a loop. */
    public static PowStats byBuiltIn(int n) {
        require(n);
        int ones = Integer.bitCount(n);
        return new PowStats(0, ones, ones == 1);
    }

    /** The check itself, without the counters. */
    public static boolean isPower(int n) {
        require(n);
        return n != 0 && (n & (n - 1)) == 0;
    }

    private static void require(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("negative value " + n);
        }
    }
}
