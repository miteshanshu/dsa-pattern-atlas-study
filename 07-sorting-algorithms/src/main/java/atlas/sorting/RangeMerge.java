package atlas.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/** Sorted adjacent ranges are the precondition, not the result of the merge loop. */
public final class RangeMerge {
    private RangeMerge() { }
    public record Work(long comparisons, long bufferWrites, long arrayWrites, long merges,
                       long skippedMerges) { }
    public record Tagged(int key, int identity) { }
    public record Step(int lo, int mid, int hi, List<Integer> before,
                       List<Integer> after, boolean skipped) {
        public Step { before = List.copyOf(before); after = List.copyOf(after); }
    }
    public record Trace(Work work, List<Step> steps, List<Integer> result) {
        public Trace { steps = List.copyOf(steps); result = List.copyOf(result); }
    }
    private static final class Counter {
        long comparisons, bufferWrites, arrayWrites, merges, skipped;
        Work result() { return new Work(comparisons, bufferWrites, arrayWrites, merges, skipped); }
    }
    public static Work topDown(int[] values) { return sort(values, false, null); }
    public static Work adaptive(int[] values) { return sort(values, true, null); }
    public static Trace trace(int[] values) {
        Objects.requireNonNull(values);
        if (values.length > 64) throw new IllegalArgumentException("trace limit is 64 values");
        List<Step> steps = new ArrayList<>();
        Work work = sort(values, false, steps);
        return new Trace(work, steps, snapshot(values));
    }
    private static Work sort(int[] a, boolean skipOrdered, List<Step> steps) {
        Objects.requireNonNull(a);
        int[] buffer = new int[a.length];
        Counter c = new Counter();
        split(a, buffer, 0, a.length, skipOrdered, c, steps);
        return c.result();
    }
    private static void split(int[] a, int[] buffer, int lo, int hi, boolean skipOrdered,
                              Counter c, List<Step> steps) {
        if (hi - lo < 2) return;
        int mid = lo + (hi - lo) / 2;
        split(a, buffer, lo, mid, skipOrdered, c, steps);
        split(a, buffer, mid, hi, skipOrdered, c, steps);
        if (skipOrdered) {
            c.comparisons++;
            if (a[mid - 1] <= a[mid]) { c.skipped++; return; }
        }
        List<Integer> before = steps == null ? null : snapshot(a);
        merge(a, buffer, lo, mid, hi, c);
        if (steps != null) steps.add(new Step(lo, mid, hi, before, snapshot(a), false));
    }
    private static void merge(int[] a, int[] buffer, int lo, int mid, int hi, Counter c) {
        System.arraycopy(a, lo, buffer, lo, hi - lo);
        c.bufferWrites += hi - lo;
        c.merges++;
        int left = lo, right = mid;
        for (int out = lo; out < hi; out++) {
            if (left == mid) a[out] = buffer[right++];
            else if (right == hi) a[out] = buffer[left++];
            else {
                c.comparisons++;
                if (buffer[left] <= buffer[right]) a[out] = buffer[left++];
                else a[out] = buffer[right++];
            }
            c.arrayWrites++;
        }
    }
    public static Work bottomUp(int[] a) {
        Objects.requireNonNull(a);
        int n = a.length;
        int[] buffer = new int[n];
        Counter c = new Counter();
        // Long bounds keep both doubled width and the last partial run safe.
        for (long width = 1; width < n; width *= 2) {
            for (long start = 0; start + width < n; start += 2 * width) {
                int lo = (int) start, mid = (int) (start + width);
                int hi = (int) Math.min(start + 2 * width, n);
                merge(a, buffer, lo, mid, hi, c);
            }
        }
        return c.result();
    }
    public static Tagged[] stableCopy(Tagged[] input) {
        Objects.requireNonNull(input);
        // Validate every entry before sorting the detached reference array.
        for (Tagged item : input) Objects.requireNonNull(item);
        Tagged[] result = input.clone();
        tagged(result, new Tagged[result.length], 0, result.length);
        return result;
    }
    private static void tagged(Tagged[] a, Tagged[] buffer, int lo, int hi) {
        if (hi - lo < 2) return;
        int mid = lo + (hi - lo) / 2;
        tagged(a, buffer, lo, mid); tagged(a, buffer, mid, hi);
        System.arraycopy(a, lo, buffer, lo, hi - lo);
        int left = lo, right = mid;
        for (int out = lo; out < hi; out++) {
            if (left == mid) a[out] = buffer[right++];
            else if (right == hi) a[out] = buffer[left++];
            else if (buffer[left].key() <= buffer[right].key()) a[out] = buffer[left++];
            else a[out] = buffer[right++];
        }
    }
    private static List<Integer> snapshot(int[] a) {
        return Arrays.stream(a).boxed().toList();
    }
}
