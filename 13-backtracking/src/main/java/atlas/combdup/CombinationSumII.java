package atlas.combdup;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Combination Sum II: every combination of the candidates that sums to the target,
 * with each candidate used at most once and no answer repeated.
 * The naive search builds the same answer once per copy of a repeated value, and the
 * sorted searches skip those copies.
 */
public final class CombinationSumII {
    /** The largest target the answer building accepts. */
    public static final int MAX_TARGET = 40;
    /** The largest number of candidates the answer building accepts. */
    public static final int MAX_CANDIDATES = 10;

    /** The answers of one search, with the number of calls it made and the deepest call it reached. */
    public record Result(List<List<Integer>> combinations, int calls, int depth) { }

    private CombinationSumII() { }

    /** Every answer of the plain search, which keeps one answer per set of indices and so repeats equal answers. */
    public static Result naive(int[] candidates, int target) {
        check(candidates, target);
        int[] values = candidates.clone();
        List<List<Integer>> out = new ArrayList<>();
        int[] state = new int[2];
        walkNaive(values, target, 0, new ArrayList<>(), out, state, 0);
        return new Result(out, state[0], state[1]);
    }

    /** Every distinct answer, by the loop form over a sorted array with the skip of a repeated value. */
    public static Result distinct(int[] candidates, int target) {
        check(candidates, target);
        int[] values = candidates.clone();
        Arrays.sort(values);
        List<List<Integer>> out = new ArrayList<>();
        int[] state = new int[2];
        walkLoop(values, target, 0, new ArrayList<>(), out, state, 0);
        return new Result(out, state[0], state[1]);
    }

    /** The same distinct answers, by the pick and skip form, where a copy cannot be taken after its twin was left out. */
    public static Result distinctByPickSkip(int[] candidates, int target) {
        check(candidates, target);
        int[] values = candidates.clone();
        Arrays.sort(values);
        List<List<Integer>> out = new ArrayList<>();
        int[] state = new int[2];
        walkPickSkip(values, target, 0, false, new ArrayList<>(), out, state, 0);
        return new Result(out, state[0], state[1]);
    }

    /** The number of distinct answers, counted by one pass per group of equal values instead of by building them. */
    public static long countDistinct(int[] candidates, int target) {
        if (candidates == null || target < 0) {
            throw new IllegalArgumentException("candidates are required and the target must not be negative");
        }
        int[] values = candidates.clone();
        Arrays.sort(values);
        long[] ways = new long[target + 1];
        ways[0] = 1;
        int start = 0;
        while (start < values.length) {
            int end = start;
            while (end < values.length && values[end] == values[start]) {
                end++;
            }
            int value = values[start];
            int copies = end - start;
            long[] next = ways.clone();
            for (int take = 1; take <= copies; take++) {
                int add = take * value;
                for (int amount = add; amount <= target; amount++) {
                    next[amount] += ways[amount - add];
                }
            }
            ways = next;
            start = end;
        }
        return ways[target];
    }

    /** The decisions of the sorted loop search, one line per branch. */
    public static List<String> trace(int[] candidates, int target) {
        check(candidates, target);
        int[] values = candidates.clone();
        Arrays.sort(values);
        List<String> lines = new ArrayList<>();
        traceLoop(values, target, 0, new ArrayList<>(), lines);
        return lines;
    }

    private static void walkNaive(int[] values, int target, int start, List<Integer> current, List<List<Integer>> out, int[] state, int depth) {
        state[0]++;
        state[1] = Math.max(state[1], depth);
        if (target == 0) {
            out.add(new ArrayList<>(current));
            return;
        }
        for (int i = start; i < values.length; i++) {
            if (values[i] > target) {
                continue;
            }
            current.add(values[i]);
            walkNaive(values, target - values[i], i + 1, current, out, state, depth + 1);
            current.remove(current.size() - 1);
        }
    }

    private static void walkLoop(int[] values, int target, int start, List<Integer> current, List<List<Integer>> out, int[] state, int depth) {
        state[0]++;
        state[1] = Math.max(state[1], depth);
        if (target == 0) {
            out.add(new ArrayList<>(current));
            return;
        }
        for (int i = start; i < values.length; i++) {
            if (i > start && values[i] == values[i - 1]) {
                continue;
            }
            if (values[i] > target) {
                break;
            }
            current.add(values[i]);
            walkLoop(values, target - values[i], i + 1, current, out, state, depth + 1);
            current.remove(current.size() - 1);
        }
    }

    private static void walkPickSkip(int[] values, int target, int index, boolean tookPrevious, List<Integer> current, List<List<Integer>> out, int[] state, int depth) {
        state[0]++;
        state[1] = Math.max(state[1], depth);
        if (target == 0) {
            out.add(new ArrayList<>(current));
            return;
        }
        if (index == values.length || target < 0) {
            return;
        }
        boolean twinLeftOut = index > 0 && values[index] == values[index - 1] && !tookPrevious;
        if (!twinLeftOut) {
            current.add(values[index]);
            walkPickSkip(values, target - values[index], index + 1, true, current, out, state, depth + 1);
            current.remove(current.size() - 1);
        }
        walkPickSkip(values, target, index + 1, false, current, out, state, depth);
    }

    private static void traceLoop(int[] values, int target, int start, List<Integer> current, List<String> lines) {
        if (target == 0) {
            lines.add("answer " + current);
            return;
        }
        for (int i = start; i < values.length; i++) {
            if (i > start && values[i] == values[i - 1]) {
                lines.add("skip duplicate " + values[i] + " at index " + i);
                continue;
            }
            if (values[i] > target) {
                lines.add("stop at index " + i + " with remaining " + target);
                break;
            }
            lines.add("take " + values[i] + " at index " + i);
            current.add(values[i]);
            traceLoop(values, target - values[i], i + 1, current, lines);
            current.remove(current.size() - 1);
        }
    }

    private static void check(int[] candidates, int target) {
        if (candidates == null || candidates.length > MAX_CANDIDATES) {
            throw new IllegalArgumentException("candidates are required and at most " + MAX_CANDIDATES + " are accepted");
        }
        if (target < 0 || target > MAX_TARGET) {
            throw new IllegalArgumentException("the target must be between 0 and " + MAX_TARGET);
        }
        for (int candidate : candidates) {
            if (candidate <= 0) {
                throw new IllegalArgumentException("every candidate must be positive");
            }
        }
    }
}
