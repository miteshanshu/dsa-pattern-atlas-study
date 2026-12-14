package atlas.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.SplittableRandom;

/** Selection counts duplicates as separate positions. Selection does not promise sorted output. */
public final class RankSelection {
    private RankSelection() { }

    /** Zero-based ascending rank, input preserved, expected O(n), worst O(n*n). */
    public static int selected(int[] values, int rank, long seed) {
        check(values, rank);
        return selectRandom(values.clone(), rank, new SplittableRandom(seed));
    }

    /** Same rank contract, mutates the input, O(1) auxiliary selection state. */
    public static int selectInPlace(int[] values, int rank, long seed) {
        check(values, rank);
        return selectRandom(values, rank, new SplittableRandom(seed));
    }

    /** Deterministic worst-case O(n), mutates input, O(log n) pivot-recursion stack. */
    public static int selectGuaranteedInPlace(int[] values, int rank) {
        check(values, rank);
        return guaranteed(values, 0, values.length, rank);
    }

    /** Returns an unsorted copy containing exactly k smallest values, including ties. */
    public static int[] smallest(int[] values, int k, long seed) {
        Objects.requireNonNull(values, "values");
        if (k < 0 || k > values.length) throw new IllegalArgumentException("invalid count");
        if (k == 0) return new int[0];
        int[] work = values.clone();
        if (k < work.length) selectRandom(work, k - 1, new SplittableRandom(seed));
        return Arrays.copyOf(work, k);
    }

    private static void check(int[] values, int rank) {
        Objects.requireNonNull(values, "values");
        if (rank < 0 || rank >= values.length) throw new IllegalArgumentException("invalid rank");
    }

    private static int selectRandom(int[] a, int rank, SplittableRandom random) {
        int lo = 0, hi = a.length;
        while (hi - lo > 1) {
            int pivot = a[lo + random.nextInt(hi - lo)];
            Band band = partition(a, lo, hi, pivot);
            if (rank < band.from()) hi = band.from();
            else if (rank >= band.until()) lo = band.until();
            else return a[rank];
        }
        return a[lo];
    }

    private record Band(int from, int until) { }

    /** Half-open regions [lo,lt)<pivot, [lt,i)==pivot, [i,gt) unknown, [gt,hi)>pivot. */
    private static Band partition(int[] a, int lo, int hi, int pivot) {
        int lt = lo, i = lo, gt = hi;
        while (i < gt) {
            if (a[i] < pivot) swap(a, lt++, i++);
            else if (a[i] > pivot) swap(a, i, --gt); // inspect the incoming value again
            else i++;
        }
        return new Band(lt, gt);
    }

    private static int guaranteed(int[] a, int lo, int hi, int rank) {
        while (hi - lo > 16) {
            int pivot = medianOfMedians(a, lo, hi);
            Band band = partition(a, lo, hi, pivot);
            if (rank < band.from()) hi = band.from();
            else if (rank >= band.until()) lo = band.until();
            else return a[rank];
        }
        insertionSort(a, lo, hi);
        return a[rank];
    }

    private static int medianOfMedians(int[] a, int lo, int hi) {
        int count = 0, start = lo;
        while (start < hi) {
            int end = start + Math.min(5, hi - start);
            insertionSort(a, start, end);
            swap(a, lo + count, start + (end - start) / 2);
            count++;
            start = end;
        }
        // Only the compressed median prefix is selected recursively.
        return guaranteed(a, lo, lo + count, lo + count / 2);
    }

    private static void insertionSort(int[] a, int lo, int hi) {
        for (int i = lo + 1; i < hi; i++) {
            int value = a[i], j = i;
            while (j > lo && a[j - 1] > value) {
                a[j] = a[j - 1];
                j--;
            }
            a[j] = value;
        }
    }

    private static void swap(int[] a, int i, int j) {
        int value = a[i]; a[i] = a[j]; a[j] = value;
    }

    public record Step(int lo, int hi, int pivot, int equalFrom, int equalUntil,
                       List<Integer> after, String next) {
        public Step { after = List.copyOf(after); }
    }
    public record Trace(int rank, int answer, List<Step> steps, List<Integer> after) {
        public Trace { steps = List.copyOf(steps); after = List.copyOf(after); }
    }

    /** First-active-value pivots make dry runs repeatable, not expected-linear. Max 48 values. */
    public static Trace trace(int[] values, int rank) {
        check(values, rank);
        if (values.length > 48) throw new IllegalArgumentException("trace limit is 48 values");
        int[] a = values.clone();
        List<Step> steps = new ArrayList<>();
        int lo = 0, hi = a.length;
        while (lo < hi) {
            int pivot = a[lo];
            Band b = partition(a, lo, hi, pivot);
            String next = rank < b.from() ? "left" : rank >= b.until() ? "right" : "done";
            steps.add(new Step(lo, hi, pivot, b.from(), b.until(), boxed(a), next));
            if (next.equals("done")) return new Trace(rank, a[rank], steps, boxed(a));
            if (next.equals("left")) hi = b.from();
            else lo = b.until();
        }
        throw new AssertionError("valid rank cannot leave its active interval");
    }

    private static List<Integer> boxed(int[] a) {
        return Arrays.stream(a).boxed().toList();
    }
}
