package atlas.permgen;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Generate Permutations: every ordering of a small set of numbers.
 * The swap form moves one value to the front of the part that is still free and then hands the
 * rest of the work to the next level. The used-array form keeps a boolean for every value that is
 * already placed and picks the next one from the values that are still free. Both forms visit the
 * same tree of partial arrangements, so they make the same number of calls.
 */
public final class Permutations {
    /** The largest set the swap and used-array forms accept, because n! grows fast. */
    public static final int MAX_SIZE = 8;

    /** The arrangements of one run, with the number of calls it made and the most values it placed. */
    public record Result(List<List<Integer>> permutations, int calls, int depth) { }

    private Permutations() { }

    /** Every arrangement of the values, built by swapping a free value to the front of the free part. */
    public static Result bySwapping(int[] values) {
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
        for (int pick = index; pick < work.length; pick++) {
            swap(work, index, pick);
            swapSearch(work, index + 1, out, counter);
            swap(work, index, pick);
        }
    }

    /** Every arrangement of the values, built by marking each placed value in a used array. */
    public static Result byUsedArray(int[] values) {
        check(values);
        int[] work = values.clone();
        boolean[] used = new boolean[work.length];
        int[] current = new int[work.length];
        List<List<Integer>> out = new ArrayList<>();
        int[] counter = new int[2];
        usedSearch(work, used, current, 0, out, counter);
        return new Result(out, counter[0], counter[1]);
    }

    private static void usedSearch(int[] work, boolean[] used, int[] current, int filled,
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
            used[pick] = true;
            current[filled] = work[pick];
            usedSearch(work, used, current, filled + 1, out, counter);
            used[pick] = false;
        }
    }

    /**
     * Every different arrangement when the values may repeat. The values are sorted first, so equal
     * values sit next to each other, and the search skips a value that repeats the one before it
     * unless that earlier copy is still free.
     */
    public static Result distinctByUsedArray(int[] values) {
        check(values);
        int[] work = values.clone();
        Arrays.sort(work);
        boolean[] used = new boolean[work.length];
        int[] current = new int[work.length];
        List<List<Integer>> out = new ArrayList<>();
        int[] counter = new int[2];
        distinctUsedSearch(work, used, current, 0, out, counter);
        return new Result(out, counter[0], counter[1]);
    }

    private static void distinctUsedSearch(int[] work, boolean[] used, int[] current, int filled,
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
            distinctUsedSearch(work, used, current, filled + 1, out, counter);
            used[pick] = false;
        }
    }

    /**
     * The same answers by swapping, which needs no used array. Each level remembers the values it
     * has already tried in the first free slot, and a value that repeats one of them is skipped.
     */
    public static Result distinctBySwapping(int[] values) {
        check(values);
        int[] work = values.clone();
        List<List<Integer>> out = new ArrayList<>();
        int[] counter = new int[2];
        distinctSwapSearch(work, 0, out, counter);
        return new Result(out, counter[0], counter[1]);
    }

    private static void distinctSwapSearch(int[] work, int index, List<List<Integer>> out, int[] counter) {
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
            distinctSwapSearch(work, index + 1, out, counter);
            swap(work, index, pick);
        }
    }

    /** How many arrangements n different values have, which is n factorial. */
    public static long countDistinct(int n) {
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
