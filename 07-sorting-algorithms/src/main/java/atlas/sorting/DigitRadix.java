package atlas.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/** Stable signed-int ordering by four least-significant-byte passes. */
public final class DigitRadix {
    private DigitRadix() { }
    public record Pass(int shift, List<Integer> originalIndices, List<Integer> values) {
        public Pass { originalIndices = List.copyOf(originalIndices); values = List.copyOf(values); }
    }
    public record Trace(List<Integer> resultIndices, List<Pass> passes) {
        public Trace { resultIndices = List.copyOf(resultIndices); passes = List.copyOf(passes); }
    }
    /** Detached original indices, sorted by signed key and then original position. */
    public static int[] stableOrder(int[] keys) {
        Objects.requireNonNull(keys, "keys");
        return order(keys, null);
    }
    /** Input is unchanged. Four passes take O(4(n+256)) time and O(n+256) space. */
    public static int[] sortedCopy(int[] keys) {
        int[] indices = stableOrder(keys);
        int[] result = new int[keys.length];
        for (int i = 0; i < result.length; i++) result[i] = keys[indices[i]];
        return result;
    }
    /** Four detached full snapshots, with a pre-allocation input bound. */
    public static Trace trace(int[] keys) {
        Objects.requireNonNull(keys, "keys");
        if (keys.length > 64) throw new IllegalArgumentException("trace accepts at most 64 keys");
        List<Pass> passes = new ArrayList<>();
        return new Trace(boxed(order(keys, passes)), passes);
    }
    private static int digit(int key, int shift) {
        // Flipping the sign bit makes unsigned byte order agree with signed int order.
        return ((key ^ Integer.MIN_VALUE) >>> shift) & 255;
    }
    private static int[] order(int[] keys, List<Pass> trace) {
        int[] current = new int[keys.length], next = new int[keys.length];
        int[] positions = new int[256];
        for (int i = 0; i < current.length; i++) current[i] = i;
        for (int shift = 0; shift < 32; shift += 8) {
            Arrays.fill(positions, 0);
            for (int index : current) positions[digit(keys[index], shift)]++;
            int start = 0;
            for (int d = 0; d < 256; d++) {
                int count = positions[d]; positions[d] = start; start += count;
            }
            // Forward scan and exclusive starts preserve the current tie order.
            for (int index : current) next[positions[digit(keys[index], shift)]++] = index;
            int[] swap = current; current = next; next = swap;
            if (trace != null) {
                int[] values = new int[keys.length];
                for (int i = 0; i < current.length; i++) values[i] = keys[current[i]];
                trace.add(new Pass(shift, boxed(current), boxed(values)));
            }
        }
        return current;
    }
    /** Decimal teaching alternative: nonnegative keys only, no signed abs trick. */
    public static int[] decimalCopy(int[] keys) {
        Objects.requireNonNull(keys, "keys");
        int maximum = 0;
        for (int value : keys) {
            if (value < 0) throw new IllegalArgumentException("decimal keys must be nonnegative");
            maximum = Math.max(maximum, value);
        }
        int[] current = keys.clone(), next = new int[keys.length];
        // long avoids exponent overflow after the billion's-place pass.
        for (long place = 1; place <= maximum; place *= 10) {
            int[] cursor = new int[10];
            for (int value : current) cursor[(int) (value / place % 10)]++;
            int start = 0;
            for (int d = 0; d < 10; d++) { int count = cursor[d]; cursor[d] = start; start += count; }
            for (int value : current) next[cursor[(int) (value / place % 10)]++] = value;
            int[] swap = current; current = next; next = swap;
        }
        return current;
    }
    private static List<Integer> boxed(int[] values) {
        List<Integer> result = new ArrayList<>(values.length);
        for (int value : values) result.add(value);
        return List.copyOf(result);
    }
}
