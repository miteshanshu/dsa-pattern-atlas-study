package atlas.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Random;

/** A half-open equal band is finished; partitioning does not sort the sides. */
public final class PivotPartition {
    private PivotPartition() { }
    public enum Policy { FIRST, MEDIAN_OF_THREE, RANDOM }
    public record Band(int lessEnd, int greaterStart, int pivot) { }
    public record Work(long keyComparisons, long examined, long swaps,
                       long partitions, int maxFrames) { }
    public record Step(int lo, int hi, Band band, List<Integer> before,
                       List<Integer> after) {
        public Step { before = List.copyOf(before); after = List.copyOf(after); }
    }
    public record Trace(Work work, List<Step> steps, List<Integer> result) {
        public Trace { steps = List.copyOf(steps); result = List.copyOf(result); }
    }
    private static final class Counter {
        long comparisons, examined, swaps, partitions;
        int maxFrames;
        Work result() { return new Work(comparisons, examined, swaps, partitions, maxFrames); }
    }
    public static Work sort(int[] values, Policy policy, long seed) {
        Objects.requireNonNull(values);
        return sortRange(values, 0, values.length, policy, seed);
    }
    public static Work sortRange(int[] a, int lo, int hi, Policy policy, long seed) {
        checkRange(a, lo, hi); Objects.requireNonNull(policy);
        Counter c = new Counter();
        if (hi - lo > 1) drive(a, lo, hi, policy, new Random(seed), c, null, 1);
        return c.result();
    }
    /** A valid pivot index belongs to the nonempty range. Invalid input never writes. */
    public static Band partition(int[] a, int lo, int hi, int pivotIndex) {
        checkRange(a, lo, hi);
        if (pivotIndex < lo || pivotIndex >= hi)
            throw new IllegalArgumentException("pivot outside range");
        return band(a, lo, hi, a[pivotIndex], new Counter());
    }
    public static Trace trace(int[] a, Policy policy, long seed) {
        Objects.requireNonNull(a); Objects.requireNonNull(policy);
        if (a.length > 64) throw new IllegalArgumentException("trace limit is 64 values");
        Counter c = new Counter(); List<Step> steps = new ArrayList<>();
        if (a.length > 1) drive(a, 0, a.length, policy, new Random(seed), c, steps, 1);
        return new Trace(c.result(), steps, snapshot(a));
    }
    private static void drive(int[] a, int lo, int hi, Policy policy, Random random,
                              Counter c, List<Step> steps, int frames) {
        c.maxFrames = Math.max(c.maxFrames, frames);
        while (hi - lo > 1) {
            int pivot = choose(a, lo, hi, policy, random, c);
            List<Integer> before = steps == null ? null : snapshot(a);
            Band b = band(a, lo, hi, pivot, c);
            if (steps != null) steps.add(new Step(lo, hi, b, before, snapshot(a)));
            int left = b.lessEnd() - lo, right = hi - b.greaterStart();
            // Only the smaller side gets a frame. The larger side reuses this one.
            if (left < right) {
                if (left > 1) drive(a, lo, b.lessEnd(), policy, random, c, steps, frames + 1);
                lo = b.greaterStart();
            } else {
                if (right > 1) drive(a, b.greaterStart(), hi, policy, random, c, steps, frames + 1);
                hi = b.lessEnd();
            }
        }
    }
    private static Band band(int[] a, int lo, int hi, int pivot, Counter c) {
        int lt = lo, scan = lo, gt = hi;
        c.partitions++;
        while (scan < gt) {
            c.examined++;
            int order = compare(a[scan], pivot, c);
            if (order < 0) swap(a, lt++, scan++, c);
            else if (order > 0) swap(a, scan, --gt, c);
            else scan++;
        }
        return new Band(lt, gt, pivot);
    }
    private static int choose(int[] a, int lo, int hi, Policy policy, Random r, Counter c) {
        if (policy == Policy.FIRST) return a[lo];
        if (policy == Policy.RANDOM) return a[lo + r.nextInt(hi - lo)];
        int x = a[lo], y = a[lo + (hi - lo) / 2], z = a[hi - 1];
        if (compare(x, y, c) > 0) { int hold = x; x = y; y = hold; }
        if (compare(y, z, c) > 0) { y = z; }
        return compare(x, y, c) > 0 ? x : y;
    }
    private static int compare(int x, int y, Counter c) {
        c.comparisons++;
        return Integer.compare(x, y);
    }
    private static void swap(int[] a, int i, int j, Counter c) {
        if (i == j) return;
        int hold = a[i]; a[i] = a[j]; a[j] = hold; c.swaps++;
    }
    private static void checkRange(int[] a, int lo, int hi) {
        Objects.requireNonNull(a);
        if (lo < 0 || hi < lo || hi > a.length)
            throw new IllegalArgumentException("invalid half-open range");
    }
    private static List<Integer> snapshot(int[] a) {
        return Arrays.stream(a).boxed().toList();
    }
}
