package atlas.dandc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Divide and conquer recursion over an array. Split cuts the range in two, solve answers each half by the same method, and combine joins the two answers. The same split and solve are used with three different combines: a merge for sorting, a larger value for the maximum, and a merge that also counts cross inversions. */
public final class DivideConquer {
    private DivideConquer() { }

    /** The range from lo (included) to hi (excluded) cut at mid. */
    public record Split(int lo, int mid, int hi) { }

    /** The sorted values with the calls, the comparisons of the merges and the deepest chain of calls. */
    public record Sorted(int[] values, long calls, long comparisons, int depth) { }

    /** The most items accepted by the lesson methods. */
    public static final int LIMIT = 200_000;

    public static Split split(int lo, int hi) {
        if (lo < 0 || hi - lo < 2) throw new IllegalArgumentException("need a range of at least 2 items");
        return new Split(lo, lo + (hi - lo) / 2, hi);
    }

    private static void check(int[] a) {
        if (a == null || a.length > LIMIT) throw new IllegalArgumentException("array missing or too long");
    }

    /** Merge sort. An empty array makes no calls. */
    public static Sorted sort(int[] a) {
        check(a);
        if (a.length == 0) return new Sorted(new int[0], 0, 0, 0);
        long[] stats = new long[3];
        int[] values = sortRange(a, 0, a.length, 0, stats);
        return new Sorted(values, stats[0], stats[1], (int) stats[2]);
    }

    private static int[] sortRange(int[] a, int lo, int hi, int level, long[] stats) {
        stats[0]++;
        if (level > stats[2]) stats[2] = level;
        if (hi - lo == 1) return new int[] {a[lo]};
        Split s = split(lo, hi);
        int[] left = sortRange(a, s.lo(), s.mid(), level + 1, stats);
        int[] right = sortRange(a, s.mid(), s.hi(), level + 1, stats);
        int[] out = new int[left.length + right.length];
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            stats[1]++;
            out[k++] = left[i] <= right[j] ? left[i++] : right[j++];
        }
        while (i < left.length) out[k++] = left[i++];
        while (j < right.length) out[k++] = right[j++];
        return out;
    }

    /** The largest value, by the same split and a combine that keeps the larger answer. At least one item is needed. */
    public static int maximum(int[] a) {
        check(a);
        if (a.length == 0) throw new IllegalArgumentException("need at least one item");
        return maxRange(a, 0, a.length);
    }

    private static int maxRange(int[] a, int lo, int hi) {
        if (hi - lo == 1) return a[lo];
        Split s = split(lo, hi);
        return Math.max(maxRange(a, s.lo(), s.mid()), maxRange(a, s.mid(), s.hi()));
    }

    /** The number of pairs i < j with a[i] > a[j], by the same split and a combine that counts the cross pairs while it merges. */
    public static long inversions(int[] a) {
        check(a);
        if (a.length == 0) return 0;
        long[] total = new long[1];
        invRange(a, 0, a.length, total);
        return total[0];
    }

    private static int[] invRange(int[] a, int lo, int hi, long[] total) {
        if (hi - lo == 1) return new int[] {a[lo]};
        Split s = split(lo, hi);
        int[] left = invRange(a, s.lo(), s.mid(), total);
        int[] right = invRange(a, s.mid(), s.hi(), total);
        int[] out = new int[left.length + right.length];
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                out[k++] = left[i++];
            } else {
                total[0] += left.length - i;
                out[k++] = right[j++];
            }
        }
        while (i < left.length) out[k++] = left[i++];
        while (j < right.length) out[k++] = right[j++];
        return out;
    }

    /** A combine that forgets the rest of the longer side. It exists to be wrong, and the tests show that it loses items. */
    public static int[] mergeDroppingTail(int[] left, int[] right) {
        int[] out = new int[left.length + right.length];
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) out[k++] = left[i] <= right[j] ? left[i++] : right[j++];
        return Arrays.copyOf(out, k);
    }

    /** The lines of the three steps for an array of at most 8 items, one line for each split, solve of a single item and combine. */
    public static List<String> trace(int[] a) {
        check(a);
        if (a.length == 0 || a.length > 8) throw new IllegalArgumentException("need 1 to 8 items");
        List<String> out = new ArrayList<>();
        traceRange(a, 0, a.length, out);
        return out;
    }

    private static int[] traceRange(int[] a, int lo, int hi, List<String> out) {
        if (hi - lo == 1) {
            out.add("solve [" + lo + "," + hi + ") = " + a[lo]);
            return new int[] {a[lo]};
        }
        Split s = split(lo, hi);
        out.add("split [" + lo + "," + hi + ") at " + s.mid());
        int[] left = traceRange(a, s.lo(), s.mid(), out);
        int[] right = traceRange(a, s.mid(), s.hi(), out);
        int[] merged = CombineSteps.merge(left, right);
        out.add("combine " + Arrays.toString(left) + " " + Arrays.toString(right) + " -> " + Arrays.toString(merged));
        return merged;
    }

    private static final class CombineSteps {
        static int[] merge(int[] l, int[] r) {
            int[] out = new int[l.length + r.length];
            int i = 0, j = 0, k = 0;
            while (i < l.length && j < r.length) out[k++] = l[i] <= r[j] ? l[i++] : r[j++];
            while (i < l.length) out[k++] = l[i++];
            while (j < r.length) out[k++] = r[j++];
            return out;
        }
    }
}
