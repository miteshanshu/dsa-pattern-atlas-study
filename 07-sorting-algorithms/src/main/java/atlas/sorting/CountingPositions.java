package atlas.sorting;

import java.util.Arrays;
import java.util.Objects;

/** Stable direct addressing over a caller-approved signed key interval. */
public final class CountingPositions {
    private CountingPositions() { }

    /** A detached histogram. The original keys are never changed. */
    public static int[] frequencies(int[] keys, int minimum, int maximum, int maxBuckets) {
        Objects.requireNonNull(keys);
        int width = checkedWidth(minimum, maximum, maxBuckets);
        // Validate first, before a potentially large counter allocation.
        for (int key : keys) checkedOffset(key, minimum, width);
        int[] counts = new int[width];
        for (int key : keys) counts[(int) ((long) key - minimum)]++;
        return counts;
    }

    /** Exclusive starting positions; sum must fit one Java array's length. */
    public static int[] starts(int[] counts) {
        Objects.requireNonNull(counts);
        long sum = 0;
        // A validation pass prevents wrapping either a total or a cursor.
        for (int count : counts) {
            if (count < 0) throw new IllegalArgumentException("negative frequency");
            sum += count;
            if (sum > Integer.MAX_VALUE) throw new IllegalArgumentException("total too large");
        }
        int[] result = new int[counts.length];
        int prefix = 0;
        for (int key = 0; key < counts.length; key++) {
            result[key] = prefix;
            prefix += counts[key];
        }
        return result;
    }

    /** Original input indices in stable ascending-key order. Input is unchanged. */
    public static int[] stableOrder(int[] keys, int minimum, int maximum, int maxBuckets) {
        int[] counts = frequencies(keys, minimum, maximum, maxBuckets);
        int[] next = starts(counts);
        int[] order = new int[keys.length];
        for (int input = 0; input < keys.length; input++) {
            int key = (int) ((long) keys[input] - minimum);
            order[next[key]++] = input;
        }
        return order;
    }

    /** Detached sorted values. Unlike stableOrder, equal primitive values have no identity. */
    public static int[] sorted(int[] keys, int minimum, int maximum, int maxBuckets) {
        int[] order = stableOrder(keys, minimum, maximum, maxBuckets);
        int[] result = new int[keys.length];
        for (int i = 0; i < order.length; i++) result[i] = keys[order[i]];
        return result;
    }

    /** Small immutable teaching trace; cloning accessors do not expose stored arrays. */
    public static final class Trace {
        private final int minimum;
        private final int[] keys, counts, starts, order;
        private Trace(int minimum, int[] keys, int[] counts, int[] starts, int[] order) {
            this.minimum = minimum;
            this.keys = keys.clone();
            this.counts = counts.clone();
            this.starts = starts.clone();
            this.order = order.clone();
        }
        public int minimum() { return minimum; }
        public int[] keys() { return keys.clone(); }
        public int[] counts() { return counts.clone(); }
        public int[] starts() { return starts.clone(); }
        public int[] order() { return order.clone(); }
        public int[] sorted() {
            int[] result = new int[order.length];
            for (int i = 0; i < order.length; i++) result[i] = keys[order[i]];
            return result;
        }
        @Override public String toString() {
            return "counts=" + Arrays.toString(counts) + ", starts=" + Arrays.toString(starts)
                    + ", order=" + Arrays.toString(order) + ", sorted=" + Arrays.toString(sorted());
        }
    }

    public static Trace trace(int[] keys, int minimum, int maximum, int maxBuckets) {
        Objects.requireNonNull(keys);
        int width = checkedWidth(minimum, maximum, maxBuckets);
        if (keys.length > 64 || width > 256) throw new IllegalArgumentException("trace bounds");
        int[] counts = frequencies(keys, minimum, maximum, maxBuckets);
        return new Trace(minimum, keys, counts, starts(counts),
                stableOrder(keys, minimum, maximum, maxBuckets));
    }

    private static int checkedWidth(int minimum, int maximum, int maxBuckets) {
        if (maxBuckets < 1 || maximum < minimum) throw new IllegalArgumentException("range policy");
        long width = (long) maximum - minimum + 1;
        if (width > maxBuckets || width > Integer.MAX_VALUE)
            throw new IllegalArgumentException("range exceeds bucket budget");
        return (int) width;
    }

    private static int checkedOffset(int key, int minimum, int width) {
        long offset = (long) key - minimum;
        if (offset < 0 || offset >= width) throw new IllegalArgumentException("key outside interval");
        return (int) offset;
    }
}
