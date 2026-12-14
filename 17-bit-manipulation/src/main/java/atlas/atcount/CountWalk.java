package atlas.atcount;

/** Three counts of the ones in a value: by shifting, by clearing the lowest one, and by the built-in count. */
public final class CountWalk {

    private CountWalk() {
    }

    /** The ones counted by reading the low bit and shifting the value down, one position at a time. */
    public static int byShift(int value, CountStats stats) {
        check(value);
        if (stats == null) {
            throw new IllegalArgumentException("stats must not be null");
        }
        int count = 0;
        int held = value;
        while (held != 0) {
            stats.record((held & 1) == 1);
            if ((held & 1) == 1) {
                count++;
            }
            held >>>= 1;
        }
        return count;
    }

    /** The ones counted by clearing the lowest set bit, so the loop runs once per one rather than once per position. */
    public static int byClearing(int value, CountStats stats) {
        check(value);
        if (stats == null) {
            throw new IllegalArgumentException("stats must not be null");
        }
        int count = 0;
        int held = value;
        while (held != 0) {
            held = held & (held - 1);
            count++;
            stats.recordStep();
        }
        stats.recordOnes(count);
        return count;
    }

    /** The ones the machine already counts, which costs one instruction. */
    public static int byBuiltIn(int value, CountStats stats) {
        check(value);
        if (stats == null) {
            throw new IllegalArgumentException("stats must not be null");
        }
        int count = Integer.bitCount(value);
        stats.recordOnes(count);
        return count;
    }

    private static void check(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("the value is zero or more");
        }
    }
}
