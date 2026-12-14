package atlas.permutations;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Generate permutations two ways. The swapping form fixes one position at a time by swapping each later item into it and swapping back. The used-array form builds a path and marks each item used while it is on the path. Both make the same number of calls. Each has a form for repeated values that makes every distinct permutation once. */
public final class Permute {
    /** The most items accepted, so the n! permutations stay small. */
    public static final int MAX_ITEMS = 8;

    private Permute() { }

    /** Every permutation by swapping, in the order the calls reach them. */
    public static List<List<Integer>> bySwapping(int[] items) {
        check(items);
        List<List<Integer>> found = new ArrayList<>();
        swapFrom(items.clone(), 0, found, new int[1]);
        return found;
    }

    private static void swapFrom(int[] a, int index, List<List<Integer>> found, int[] calls) {
        calls[0]++;
        if (index == a.length) {
            if (found != null) found.add(toList(a));
            return;
        }
        for (int j = index; j < a.length; j++) {
            swap(a, index, j);
            swapFrom(a, index + 1, found, calls);
            swap(a, index, j);
        }
    }

    /** Every permutation by the used array, in the order of the positions of the items. */
    public static List<List<Integer>> byUsedArray(int[] items) {
        check(items);
        List<List<Integer>> found = new ArrayList<>();
        usedFrom(items, new boolean[items.length], new ArrayList<>(), found, new int[1], false);
        return found;
    }

    /** Every distinct permutation of items that may repeat, by the used array on sorted items: an item is skipped when it equals the one before it and that one is not used. */
    public static List<List<Integer>> distinctByUsedArray(int[] items) {
        check(items);
        int[] sorted = items.clone();
        Arrays.sort(sorted);
        List<List<Integer>> found = new ArrayList<>();
        usedFrom(sorted, new boolean[sorted.length], new ArrayList<>(), found, new int[1], true);
        return found;
    }

    private static void usedFrom(int[] items, boolean[] used, List<Integer> path, List<List<Integer>> found, int[] calls, boolean skipCopies) {
        calls[0]++;
        if (path.size() == items.length) {
            if (found != null) found.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < items.length; i++) {
            if (used[i]) continue;
            if (skipCopies && i > 0 && items[i] == items[i - 1] && !used[i - 1]) continue;
            used[i] = true;
            path.add(items[i]);
            usedFrom(items, used, path, found, calls, skipCopies);
            path.remove(path.size() - 1);
            used[i] = false;
        }
    }

    /** Every distinct permutation of items that may repeat, by swapping: each call swaps in a value only once for its position. */
    public static List<List<Integer>> distinctBySwapping(int[] items) {
        check(items);
        List<List<Integer>> found = new ArrayList<>();
        distinctSwapFrom(items.clone(), 0, found, new int[1]);
        return found;
    }

    private static void distinctSwapFrom(int[] a, int index, List<List<Integer>> found, int[] calls) {
        calls[0]++;
        if (index == a.length) {
            if (found != null) found.add(toList(a));
            return;
        }
        Set<Integer> seen = new HashSet<>();
        for (int j = index; j < a.length; j++) {
            if (!seen.add(a[j])) continue;
            swap(a, index, j);
            distinctSwapFrom(a, index + 1, found, calls);
            swap(a, index, j);
        }
    }

    /** The calls of the swapping form for n items, counted by running it. */
    public static int callsSwapping(int n) {
        checkCount(n);
        int[] calls = new int[1];
        swapFrom(new int[n], 0, null, calls);
        return calls[0];
    }

    /** The calls of the used-array form for n items, counted by running it. */
    public static int callsUsedArray(int n) {
        checkCount(n);
        int[] calls = new int[1];
        usedFrom(new int[n], new boolean[n], new ArrayList<>(), null, calls, false);
        return calls[0];
    }

    /** The calls of the used-array form for repeated values, counted by running it. */
    public static int callsDistinctUsedArray(int[] items) {
        check(items);
        int[] sorted = items.clone();
        Arrays.sort(sorted);
        int[] calls = new int[1];
        usedFrom(sorted, new boolean[sorted.length], new ArrayList<>(), null, calls, true);
        return calls[0];
    }

    /** The calls of the swapping form for repeated values, counted by running it. */
    public static int callsDistinctSwapping(int[] items) {
        check(items);
        int[] calls = new int[1];
        distinctSwapFrom(items.clone(), 0, null, calls);
        return calls[0];
    }

    /** Each permutation as items separated by one space. */
    public static List<String> text(List<List<Integer>> permutations) {
        List<String> lines = new ArrayList<>();
        for (List<Integer> p : permutations) {
            StringBuilder sb = new StringBuilder();
            for (int v : p) {
                if (sb.length() > 0) sb.append(' ');
                sb.append(v);
            }
            lines.add(sb.toString());
        }
        return lines;
    }

    private static List<Integer> toList(int[] a) {
        List<Integer> list = new ArrayList<>(a.length);
        for (int v : a) list.add(v);
        return list;
    }

    private static void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }

    private static void check(int[] items) {
        if (items == null) throw new IllegalArgumentException("items is null");
        checkCount(items.length);
    }

    private static void checkCount(int n) {
        if (n < 0 || n > MAX_ITEMS) throw new IllegalArgumentException("item count out of range: " + n);
    }
}
