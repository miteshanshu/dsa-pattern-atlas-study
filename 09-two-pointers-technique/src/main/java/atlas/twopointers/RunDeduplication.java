package atlas.twopointers;

import java.util.Arrays;
import java.util.Objects;

/** Sorted whole arrays. Mutators return a logical length; the tail is unspecified. */
public final class RunDeduplication {
    private RunDeduplication() {}

    private static void sorted(int[] values) {
        Objects.requireNonNull(values, "values");
        for (int i = 1; i < values.length; i++)
            if (values[i - 1] > values[i])
                throw new IllegalArgumentException("input must be nondecreasing");
    }

    /** Correct quadratic baseline: recheck the slot whose suffix just shifted. */
    public static int oneByShifting(int[] values) {
        sorted(values);
        int size = values.length, read = 1;
        while (read < size) {
            if (values[read] != values[read - 1]) read++;
            else {
                for (int at = read + 1; at < size; at++) values[at - 1] = values[at];
                size--;
            }
        }
        return size;
    }

    /** One representative per sorted run. Zero values is an ordinary empty result. */
    public static int onePerRun(int[] values) {
        return atMost(values, 1);
    }

    /** Compare against retained output, not overwritten input history. */
    public static int atMost(int[] values, int allowance) {
        Objects.requireNonNull(values, "values");
        if (allowance < 0) throw new IllegalArgumentException("negative allowance");
        sorted(values); // Validate all input before any write, even when allowance is zero.
        if (allowance == 0) return 0;
        int write = 0;
        for (int read = 0; read < values.length; read++) {
            int item = values[read];
            if (write < allowance || item != values[write - allowance])
                values[write++] = item;
        }
        return write;
    }

    /** Remove every member of a repeated run, keeping only original frequency-one values. */
    public static int singletonRuns(int[] values) {
        sorted(values);
        int write = 0, read = 0;
        while (read < values.length) {
            int start = read, item = values[read];
            while (read < values.length && values[read] == item) read++;
            if (read - start == 1) values[write++] = item;
        }
        return write;
    }

    /** Linear buffer baseline for singleton runs. Input stays unchanged; result is detached. */
    public static int[] singletonCopy(int[] values) {
        sorted(values);
        int[] result = new int[values.length];
        int size = 0, read = 0;
        while (read < values.length) {
            int start = read, item = values[read];
            while (read < values.length && values[read] == item) read++;
            if (read - start == 1) result[size++] = item;
        }
        return Arrays.copyOf(result, size);
    }
}
