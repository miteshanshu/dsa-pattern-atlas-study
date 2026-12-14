package atlas.sorting;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Strict inversions use original positions i < j and values a[i] > a[j]. */
public final class InversionCounter {
    private InversionCounter() {}
    public record Counted(long inversions, List<Integer> sorted) {
        public Counted { sorted = List.copyOf(sorted); }
    }
    /** One cross-pair batch. The left suffix is sorted; its indices are working indices. */
    public record Batch(int lo, int mid, int hi, int leftStart, int rightValue,
                        List<Integer> leftSuffix, long added, long total) {
        public Batch { leftSuffix = List.copyOf(leftSuffix); }
    }
    public record Trace(Counted result, List<Batch> batches) {
        public Trace { batches = List.copyOf(batches); }
    }
    /** O(n^2) time, O(1) auxiliary storage; does not mutate input. */
    public static long quadratic(int[] input) {
        Objects.requireNonNull(input, "input");
        long count = 0;
        for (int i = 0; i < input.length; i++)
            for (int j = i + 1; j < input.length; j++)
                if (input[i] > input[j]) count++;
        return count;
    }
    /** O(n log(n+1)) time, O(n) auxiliary memory, O(log(n+1)) stack. */
    public static long count(int[] input) {
        Objects.requireNonNull(input, "input");
        int[] work = input.clone();
        return mergeCount(work, new int[work.length], 0, work.length, null, new long[1]);
    }
    /** Sorted output is detached and immutable; input remains unchanged. */
    public static Counted counted(int[] input) {
        Objects.requireNonNull(input, "input");
        int[] work = input.clone();
        long count = mergeCount(work, new int[work.length], 0, work.length, null, new long[1]);
        return new Counted(count, boxed(work, 0, work.length));
    }
    /** Teaching only: n <= 48, O(n^2) worst-case retained suffix values. */
    public static Trace trace(int[] input) {
        Objects.requireNonNull(input, "input");
        if (input.length > 48) throw new IllegalArgumentException("trace supports at most 48 values");
        int[] work = input.clone();
        List<Batch> batches = new ArrayList<>();
        long count = mergeCount(work, new int[work.length], 0, work.length, batches, new long[1]);
        return new Trace(new Counted(count, boxed(work, 0, work.length)), batches);
    }
    private static long mergeCount(int[] a, int[] temp, int lo, int hi,
                                   List<Batch> batches, long[] total) {
        if (hi - lo < 2) return 0;
        int mid = lo + (hi - lo) / 2;
        long count = mergeCount(a, temp, lo, mid, batches, total)
                   + mergeCount(a, temp, mid, hi, batches, total);
        int left = lo, right = mid, out = lo;
        while (left < mid && right < hi) {
            if (a[left] <= a[right]) {
                // Taking the left equal value excludes ties from strict inversion counts.
                temp[out++] = a[left++];
            } else {
                long added = mid - left;
                count += added;
                total[0] += added;
                if (batches != null) batches.add(new Batch(lo, mid, hi, left, a[right],
                    boxed(a, left, mid), added, total[0]));
                temp[out++] = a[right++];
            }
        }
        while (left < mid) temp[out++] = a[left++];
        while (right < hi) temp[out++] = a[right++];
        System.arraycopy(temp, lo, a, lo, hi - lo);
        return count;
    }
    private static List<Integer> boxed(int[] a, int lo, int hi) {
        List<Integer> values = new ArrayList<>(hi - lo);
        for (int i = lo; i < hi; i++) values.add(a[i]);
        return values;
    }
}
