package atlas.twopointers;

import java.util.Objects;

/** Whole-array stable zero relocation. Counters count array assignments, not elapsed time. */
public final class ZeroRestoration {
    private ZeroRestoration() {}

    public record Work(int kept, long writes) {}

    /** A fresh returned array is a baseline, not admissible for official in-place 283. */
    public static int[] copied(int[] values) {
        Objects.requireNonNull(values, "values");
        int[] result = new int[values.length];
        int write = 0;
        for (int value : values) if (value != 0) result[write++] = value;
        return result;
    }

    /** Rotate each nonzero across its preceding processed zero gap. */
    public static Work byShifting(int[] values) {
        Objects.requireNonNull(values, "values");
        int write = 0;
        long writes = 0;
        for (int read = 0; read < values.length; read++) {
            int item = values[read];
            if (item != 0) {
                if (write != read) {
                    for (int at = read; at > write; at--) {
                        values[at] = values[at - 1];
                        writes++;
                    }
                    values[write] = item;
                    writes++;
                }
                write++;
            }
        }
        return new Work(write, writes);
    }

    /** Exactly n assignments, including self copies and already-zero suffix slots. */
    public static Work copyThenFill(int[] values) {
        Objects.requireNonNull(values, "values");
        int write = 0;
        long writes = 0;
        for (int read = 0; read < values.length; read++) {
            int item = values[read];
            if (item != 0) {
                values[write++] = item;
                writes++;
            }
        }
        int kept = write;
        while (write < values.length) {
            values[write++] = 0;
            writes++;
        }
        return new Work(kept, writes);
    }

    /** Each destination is considered once; skip assignment if its final value is present. */
    public static Work changedSlotsOnly(int[] values) {
        Objects.requireNonNull(values, "values");
        int write = 0;
        long writes = 0;
        for (int read = 0; read < values.length; read++) {
            int item = values[read];
            if (item != 0) {
                if (values[write] != item) {
                    values[write] = item;
                    writes++;
                }
                write++;
            }
        }
        for (int at = write; at < values.length; at++) {
            if (values[at] != 0) {
                values[at] = 0;
                writes++;
            }
        }
        return new Work(write, writes);
    }

    /** The processed gap [write,read) is zero, so each displaced nonzero uses two writes. */
    public static Work zeroGapSwaps(int[] values) {
        Objects.requireNonNull(values, "values");
        int write = 0;
        long writes = 0;
        for (int read = 0; read < values.length; read++) {
            int item = values[read];
            if (item != 0) {
                if (write != read) {
                    values[write] = item;
                    values[read] = 0;
                    writes += 2;
                }
                write++;
            }
        }
        return new Work(write, writes);
    }
}
