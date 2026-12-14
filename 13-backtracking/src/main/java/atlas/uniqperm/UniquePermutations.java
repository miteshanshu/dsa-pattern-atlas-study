package atlas.uniqperm;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;

/**
 * Unique Permutations: every different ordering of a multiset, where equal values may repeat.
 * Three forms build the same list. The sorted form sorts the values and refuses a copy while an
 * equal copy before it is still free. The swap form remembers the values it has already tried in
 * one slot. The counting form keeps how many copies of each value are left, so it cannot build a
 * repeat in the first place.
 */
public final class UniquePermutations {
    /** The largest multiset the three forms accept, because the plain number of orders is n factorial. */
    public static final int MAX_SIZE = 8;

    /** The orders of one run, with the number of calls it made and the most values it placed. */
    public record Result(List<List<Integer>> permutations, int calls, int depth) { }

    private UniquePermutations() { }

    /** Every different order, built from a sorted copy that skips a copy of a value already taken. */
    public static Result bySortAndSkip(int[] values) {
        check(values);
        int[] work = values.clone();
        Arrays.sort(work);
        boolean[] used = new boolean[work.length];
        int[] current = new int[work.length];
        List<List<Integer>> out = new ArrayList<>();
        int[] counter = new int[2];
        skipSearch(work, used, current, 0, out, counter);
        return new Result(out, counter[0], counter[1]);
    }

    private static void skipSearch(int[] work, boolean[] used, int[] current, int filled,
            List<List<Integer>> out, int[] counter) {
        counter[0]++;
        counter[1] = Math.max(counter[1], filled);
        if (filled == work.length) {
            out.add(boxed(current));
            return;
        }
        for (int pick = 0; pick < work.length; pick++) {
            if (used[pick]) {
                continue;
            }
            if (pick > 0 && work[pick] == work[pick - 1] && !used[pick - 1]) {
                continue;
            }
            used[pick] = true;
            current[filled] = work[pick];
            skipSearch(work, used, current, filled + 1, out, counter);
            used[pick] = false;
        }
    }

    /** Every different order, built by swapping, with the values tried in one slot remembered. */
    public static Result bySwapWithSeenSet(int[] values) {
        check(values);
        int[] work = values.clone();
        List<List<Integer>> out = new ArrayList<>();
        int[] counter = new int[2];
        swapSearch(work, 0, out, counter);
        return new Result(out, counter[0], counter[1]);
    }

    private static void swapSearch(int[] work, int index, List<List<Integer>> out, int[] counter) {
        counter[0]++;
        counter[1] = Math.max(counter[1], index);
        if (index == work.length) {
            out.add(boxed(work));
            return;
        }
        Set<Integer> tried = new HashSet<>();
        for (int pick = index; pick < work.length; pick++) {
            if (!tried.add(work[pick])) {
                continue;
            }
            swap(work, index, pick);
            swapSearch(work, index + 1, out, counter);
            swap(work, index, pick);
        }
    }

    /**
     * Every different order, built from how many copies of each value are left. A value that has no
     * copy left cannot be placed, so no order is built twice and no skip rule is needed.
     */
    public static Result byCounts(int[] values) {
        check(values);
        TreeMap<Integer, Integer> left = new TreeMap<>();
        for (int value : values) {
            left.merge(value, 1, Integer::sum);
        }
        int[] distinct = new int[left.size()];
        int[] counts = new int[left.size()];
        int index = 0;
        for (var entry : left.entrySet()) {
            distinct[index] = entry.getKey();
            counts[index] = entry.getValue();
            index++;
        }
        int[] current = new int[values.length];
        List<List<Integer>> out = new ArrayList<>();
        int[] counter = new int[2];
        countSearch(distinct, counts, current, 0, out, counter);
        return new Result(out, counter[0], counter[1]);
    }

    private static void countSearch(int[] distinct, int[] counts, int[] current, int filled,
            List<List<Integer>> out, int[] counter) {
        counter[0]++;
        counter[1] = Math.max(counter[1], filled);
        if (filled == current.length) {
            out.add(boxed(current));
            return;
        }
        for (int slot = 0; slot < distinct.length; slot++) {
            if (counts[slot] == 0) {
                continue;
            }
            counts[slot]--;
            current[filled] = distinct[slot];
            countSearch(distinct, counts, current, filled + 1, out, counter);
            counts[slot]++;
        }
    }

    /** How many different orders the multiset has, which is n factorial over the factorials of the counts. */
    public static long countDistinct(int[] values) {
        check(values);
        long total = factorial(values.length);
        TreeMap<Integer, Integer> seen = new TreeMap<>();
        for (int value : values) {
            seen.merge(value, 1, Integer::sum);
        }
        for (int count : seen.values()) {
            total /= factorial(count);
        }
        return total;
    }

    /** n factorial, kept inside a long by refusing more than twenty. */
    public static long factorial(int n) {
        if (n < 0 || n > 20) {
            throw new IllegalArgumentException("n must be between 0 and 20");
        }
        long total = 1;
        for (int factor = 2; factor <= n; factor++) {
            total *= factor;
        }
        return total;
    }

    private static void check(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("values must not be null");
        }
        if (values.length > MAX_SIZE) {
            throw new IllegalArgumentException("at most " + MAX_SIZE + " values");
        }
    }

    private static List<Integer> boxed(int[] values) {
        List<Integer> out = new ArrayList<>(values.length);
        for (int value : values) {
            out.add(value);
        }
        return out;
    }

    private static void swap(int[] values, int one, int other) {
        int held = values[one];
        values[one] = values[other];
        values[other] = held;
    }
}
