package atlas.sorting;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Ordered value ranges, stable scattering and stable insertion within each range. */
public final class DistributionBuckets {
    public static final int MAX_BUCKETS = 1_000_000;
    private DistributionBuckets() { }

    /** Returns original positions in stable key order. Input keys stay unchanged. */
    public static int[] order(int[] keys, int bucketCount) {
        Objects.requireNonNull(keys, "keys");
        checkCount(bucketCount);
        int n = keys.length;
        int[] result = new int[n];
        if (n == 0) return result;
        int min = keys[0], max = keys[0];
        for (int key : keys) { min = Math.min(min, key); max = Math.max(max, key); }
        long range = (long) max - min + 1;
        int[] starts = new int[bucketCount + 1];
        for (int key : keys) starts[index(key, min, range, bucketCount) + 1]++;
        for (int b = 1; b <= bucketCount; b++) starts[b] += starts[b - 1];
        int[] next = starts.clone();
        for (int i = 0; i < n; i++) result[next[index(keys[i], min, range, bucketCount)]++] = i;
        for (int b = 0; b < bucketCount; b++) {
            for (int i = starts[b] + 1; i < starts[b + 1]; i++) {
                int position = result[i], j = i;
                while (j > starts[b] && keys[result[j - 1]] > keys[position]) {
                    result[j] = result[j - 1];
                    j--;
                }
                result[j] = position;
            }
        }
        return result;
    }

    public static int[] sorted(int[] keys, int bucketCount) {
        int[] positions = order(keys, bucketCount);
        int[] result = new int[keys.length];
        for (int i = 0; i < result.length; i++) result[i] = keys[positions[i]];
        return result;
    }

    /** Finite keys in [0,1). Double.compare puts negative zero before positive zero. */
    public static double[] unitSorted(double[] keys, int bucketCount) {
        Objects.requireNonNull(keys, "keys");
        checkCount(bucketCount);
        for (double key : keys) {
            if (!Double.isFinite(key) || key < 0.0 || key >= 1.0)
                throw new IllegalArgumentException("finite key in [0,1) required");
        }
        int[] starts = new int[bucketCount + 1];
        for (double key : keys) starts[unitIndex(key, bucketCount) + 1]++;
        for (int b = 1; b <= bucketCount; b++) starts[b] += starts[b - 1];
        int[] next = starts.clone();
        double[] result = new double[keys.length];
        for (double key : keys) result[next[unitIndex(key, bucketCount)]++] = key;
        for (int b = 0; b < bucketCount; b++) {
            for (int i = starts[b] + 1; i < starts[b + 1]; i++) {
                double key = result[i];
                int j = i;
                while (j > starts[b] && Double.compare(result[j - 1], key) > 0) {
                    result[j] = result[j - 1];
                    j--;
                }
                result[j] = key;
            }
        }
        return result;
    }

    /** One distribution snapshot and one local-sort snapshot, not every insertion step. */
    public static Trace trace(int[] keys, int bucketCount) {
        Objects.requireNonNull(keys, "keys");
        checkCount(bucketCount);
        if (keys.length > 64 || bucketCount > 64)
            throw new IllegalArgumentException("trace limit is 64 keys and 64 buckets");
        List<List<Integer>> before = new ArrayList<>(), after = new ArrayList<>();
        for (int b = 0; b < bucketCount; b++) { before.add(new ArrayList<>()); after.add(new ArrayList<>()); }
        if (keys.length != 0) {
            int min = keys[0], max = keys[0];
            for (int key : keys) { min = Math.min(min, key); max = Math.max(max, key); }
            long range = (long) max - min + 1;
            for (int key : keys) before.get(index(key, min, range, bucketCount)).add(key);
            for (int position : order(keys, bucketCount))
                after.get(index(keys[position], min, range, bucketCount)).add(keys[position]);
        }
        return new Trace(before, after);
    }

    public record Trace(List<List<Integer>> distributed, List<List<Integer>> locallySorted) {
        public Trace {
            distributed = freeze(distributed);
            locallySorted = freeze(locallySorted);
        }
    }

    private static List<List<Integer>> freeze(List<List<Integer>> rows) {
        Objects.requireNonNull(rows, "rows");
        List<List<Integer>> copy = new ArrayList<>();
        for (List<Integer> row : rows) copy.add(List.copyOf(row));
        return List.copyOf(copy);
    }
    private static int index(int key, int min, long range, int count) {
        // Both subtraction and multiplication happen in long, including the full int range.
        return (int) (((long) key - min) * count / range);
    }
    private static int unitIndex(double key, int count) {
        // Defensive clamp contains an upper-end product rounded to count.
        return Math.min(count - 1, (int) (key * count));
    }
    private static void checkCount(int count) {
        if (count < 1 || count > MAX_BUCKETS)
            throw new IllegalArgumentException("bucketCount must be 1 to " + MAX_BUCKETS);
    }
}
