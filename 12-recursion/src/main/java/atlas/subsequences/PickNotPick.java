package atlas.subsequences;

import java.util.ArrayList;
import java.util.List;

/** Pick or not pick: one call decides one item, and the two calls that follow either keep it or leave it out. A call for item i with n items has two children until i reaches n, so n items give 2^n subsequences and 2^(n + 1) - 1 calls. */
public final class PickNotPick {
    /** The most items accepted, so the 2^n subsequences stay small. */
    public static final int MAX_ITEMS = 16;

    private PickNotPick() { }

    /** Every subsequence of the items, the picked item first, in the order the calls reach them. */
    public static List<List<Integer>> all(int[] items) {
        check(items);
        List<List<Integer>> found = new ArrayList<>();
        decide(items, 0, new ArrayList<>(), found);
        return found;
    }

    private static void decide(int[] items, int index, List<Integer> path, List<List<Integer>> found) {
        if (index == items.length) {
            found.add(new ArrayList<>(path));
            return;
        }
        path.add(items[index]);
        decide(items, index + 1, path, found);
        path.remove(path.size() - 1);
        decide(items, index + 1, path, found);
    }

    /** Every subsequence with exactly k items, stopping a call when too few items are left to reach k. */
    public static List<List<Integer>> pickExactly(int[] items, int k) {
        check(items);
        if (k < 0) throw new IllegalArgumentException("k out of range: " + k);
        List<List<Integer>> found = new ArrayList<>();
        exactly(items, k, 0, new ArrayList<>(), found, new int[1]);
        return found;
    }

    /** The calls of pickExactly, counted by running it. */
    public static int pickExactlyCalls(int itemCount, int k) {
        if (itemCount < 0 || itemCount > MAX_ITEMS || k < 0) throw new IllegalArgumentException("out of range: " + itemCount + " " + k);
        int[] counter = new int[1];
        exactly(new int[itemCount], k, 0, new ArrayList<>(), new ArrayList<>(), counter);
        return counter[0];
    }

    private static void exactly(int[] items, int k, int index, List<Integer> path, List<List<Integer>> found, int[] calls) {
        calls[0]++;
        if (path.size() == k) {
            found.add(new ArrayList<>(path));
            return;
        }
        if (index == items.length || path.size() + items.length - index < k) return;
        path.add(items[index]);
        exactly(items, k, index + 1, path, found, calls);
        path.remove(path.size() - 1);
        exactly(items, k, index + 1, path, found, calls);
    }

    /** The subsequences as text in the order of the calls, such as "1 2" and the empty one as "-". */
    public static List<String> trace(int[] items) {
        List<String> lines = new ArrayList<>();
        for (List<Integer> s : all(items)) {
            StringBuilder b = new StringBuilder();
            for (int v : s) b.append(b.length() == 0 ? "" : " ").append(v);
            lines.add(b.length() == 0 ? "-" : b.toString());
        }
        return lines;
    }

    /** The number of subsequences of n items, 2^n. */
    public static long count(int n) {
        checkSize(n);
        return 1L << n;
    }

    /** The number of calls for n items, 2^(n + 1) - 1. */
    public static long callCount(int n) {
        checkSize(n);
        return (2L << n) - 1;
    }

    private static void check(int[] items) {
        if (items == null) throw new IllegalArgumentException("items are missing");
        checkSize(items.length);
    }

    private static void checkSize(int n) {
        if (n < 0 || n > MAX_ITEMS) throw new IllegalArgumentException("item count out of range: " + n);
    }

    static {
        if (all(new int[] {1, 2, 3}).size() != 8 || !trace(new int[] {1, 2}).equals(List.of("1 2", "1", "2", "-")) || callCount(3) != 15 || pickExactly(new int[] {1, 2, 3, 4}, 2).size() != 6) throw new AssertionError("lesson drift");
    }
}
