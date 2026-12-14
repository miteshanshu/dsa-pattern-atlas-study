package atlas.backtrack;

import java.util.ArrayList;
import java.util.List;

/** Generating every subset of an array by two recursions. The pick or not pick form decides at every index and keeps a subset at each leaf. The include or exclude form takes the next index from a start position and keeps a subset at every node. */
public final class SubsetGeneration {
    private SubsetGeneration() { }

    /** The subsets in the order the recursion found them, the calls made and the deepest chain of calls. */
    public record Result(List<List<Integer>> subsets, long calls, int depth) { }

    /** The most items accepted by the lesson methods. */
    public static final int LIMIT = 16;

    private static void check(int[] a) {
        if (a == null || a.length > LIMIT) throw new IllegalArgumentException("array missing or too long");
    }

    /** Pick or not pick at every index. Each leaf is one subset, so n items make 2^n subsets and 2^(n+1) - 1 calls, and the deepest chain is n + 1 calls. */
    public static Result pickNotPick(int[] a) {
        check(a);
        List<List<Integer>> out = new ArrayList<>();
        long[] stats = new long[2];
        pick(a, 0, new ArrayList<>(), out, 0, stats);
        return new Result(out, stats[0], (int) stats[1]);
    }

    private static void pick(int[] a, int i, List<Integer> current, List<List<Integer>> out, int level, long[] stats) {
        stats[0]++;
        if (level > stats[1]) stats[1] = level;
        if (i == a.length) {
            out.add(List.copyOf(current));
            return;
        }
        pick(a, i + 1, current, out, level + 1, stats);
        current.add(a[i]);
        pick(a, i + 1, current, out, level + 1, stats);
        current.remove(current.size() - 1);
    }

    /** Include or exclude by taking the next index from a start position. Every node is one subset, so n items make 2^n calls, and the deepest chain is n + 1 calls. */
    public static Result includeExclude(int[] a) {
        check(a);
        List<List<Integer>> out = new ArrayList<>();
        long[] stats = new long[2];
        include(a, 0, new ArrayList<>(), out, 0, stats);
        return new Result(out, stats[0], (int) stats[1]);
    }

    private static void include(int[] a, int start, List<Integer> current, List<List<Integer>> out, int level, long[] stats) {
        stats[0]++;
        if (level > stats[1]) stats[1] = level;
        out.add(List.copyOf(current));
        for (int i = start; i < a.length; i++) {
            current.add(a[i]);
            include(a, i + 1, current, out, level + 1, stats);
            current.remove(current.size() - 1);
        }
    }

    /** The number of subsets of n items, by counting masks. */
    public static long countByMask(int n) {
        if (n < 0 || n > 30) throw new IllegalArgumentException("size outside 0 to 30");
        return 1L << n;
    }

    /** A pick or not pick recursion that forgets to copy the current list. Every subset it keeps is the same list, so the answer is wrong. */
    public static List<List<Integer>> pickNotPickWithoutCopy(int[] a) {
        check(a);
        List<List<Integer>> out = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        withoutCopy(a, 0, current, out);
        return out;
    }

    private static void withoutCopy(int[] a, int i, List<Integer> current, List<List<Integer>> out) {
        if (i == a.length) {
            out.add(current);
            return;
        }
        withoutCopy(a, i + 1, current, out);
        current.add(a[i]);
        withoutCopy(a, i + 1, current, out);
        current.remove(current.size() - 1);
    }

    /** The decisions of the pick or not pick recursion for a small array, as lines. */
    public static List<String> trace(int[] a) {
        check(a);
        List<String> lines = new ArrayList<>();
        tracePick(a, 0, new ArrayList<>(), lines);
        return lines;
    }

    private static void tracePick(int[] a, int i, List<Integer> current, List<String> lines) {
        if (i == a.length) {
            lines.add("subset " + current);
            return;
        }
        lines.add("not pick " + a[i]);
        tracePick(a, i + 1, current, lines);
        current.add(a[i]);
        lines.add("pick " + a[i]);
        tracePick(a, i + 1, current, lines);
        current.remove(current.size() - 1);
    }
}
