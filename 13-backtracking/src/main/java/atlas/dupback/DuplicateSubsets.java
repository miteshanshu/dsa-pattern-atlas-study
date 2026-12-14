package atlas.dupback;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Subsets of an array that may hold repeated values. Sorting puts equal values next to each other, and the loop then skips a value that equals the one just tried at the same position, so each distinct subset is built once. */
public final class DuplicateSubsets {
    private DuplicateSubsets() { }

    /** The subsets in the order the recursion found them, the calls made and the deepest chain of calls. */
    public record Result(List<List<Integer>> subsets, long calls, int depth) { }

    /** The most items accepted by the lesson methods. */
    public static final int LIMIT = 16;

    private static void check(int[] a) {
        if (a == null || a.length > LIMIT) throw new IllegalArgumentException("array missing or too long");
    }

    /** The subsets of the sorted array with no duplicate skip. Equal values are separate items, so the answer holds 2^n subsets with repeats. */
    public static Result withoutSkipping(int[] a) {
        check(a);
        int[] sorted = a.clone();
        Arrays.sort(sorted);
        List<List<Integer>> out = new ArrayList<>();
        long[] stats = new long[2];
        walk(sorted, 0, new ArrayList<>(), out, 0, stats, false);
        return new Result(out, stats[0], (int) stats[1]);
    }

    /** The distinct subsets of the sorted array, each built once, by skipping a value equal to the one just tried at the same position. */
    public static Result withSkipping(int[] a) {
        check(a);
        int[] sorted = a.clone();
        Arrays.sort(sorted);
        List<List<Integer>> out = new ArrayList<>();
        long[] stats = new long[2];
        walk(sorted, 0, new ArrayList<>(), out, 0, stats, true);
        return new Result(out, stats[0], (int) stats[1]);
    }

    private static void walk(int[] a, int start, List<Integer> current, List<List<Integer>> out, int level, long[] stats, boolean skip) {
        stats[0]++;
        if (level > stats[1]) stats[1] = level;
        out.add(List.copyOf(current));
        for (int i = start; i < a.length; i++) {
            if (skip && i > start && a[i] == a[i - 1]) continue;
            current.add(a[i]);
            walk(a, i + 1, current, out, level + 1, stats, skip);
            current.remove(current.size() - 1);
        }
    }

    /** The number of distinct subsets, which is the product over distinct values of its count plus one. */
    public static long distinctCount(int[] a) {
        check(a);
        int[] sorted = a.clone();
        Arrays.sort(sorted);
        long total = 1;
        int i = 0;
        while (i < sorted.length) {
            int j = i;
            while (j < sorted.length && sorted[j] == sorted[i]) j++;
            total *= (j - i + 1);
            i = j;
        }
        return total;
    }

    /** The decisions of the skipping recursion for a small array, as lines. */
    public static List<String> trace(int[] a) {
        check(a);
        int[] sorted = a.clone();
        Arrays.sort(sorted);
        List<String> lines = new ArrayList<>();
        traceWalk(sorted, 0, new ArrayList<>(), lines);
        return lines;
    }

    private static void traceWalk(int[] a, int start, List<Integer> current, List<String> lines) {
        lines.add("subset " + current);
        for (int i = start; i < a.length; i++) {
            if (i > start && a[i] == a[i - 1]) {
                lines.add("skip " + a[i] + " at position " + i);
                continue;
            }
            current.add(a[i]);
            traceWalk(a, i + 1, current, lines);
            current.remove(current.size() - 1);
        }
    }
}
