package atlas.combsum;

import java.util.ArrayList;
import java.util.List;

/**
 * Combinations that add up to a target. With reuse the same candidate may be taken again, so the pick branch
 * stays at the same index; without reuse it moves on to the next index.
 */
public final class CombinationSum {
    /** The largest target this lesson builds answers for. */
    public static final int MAX_TARGET = 60;
    /** The most candidates this lesson builds answers for. */
    public static final int MAX_CANDIDATES = 8;

    /** The answers, the number of calls and the deepest run of decisions. */
    public record Result(List<List<Integer>> combinations, int calls, int depth) { }

    private CombinationSum() { }

    /** Every combination of the candidates that sums to the target, with a candidate usable any number of times. */
    public static Result withReuse(int[] candidates, int target) {
        check(candidates, target);
        List<List<Integer>> out = new ArrayList<>();
        int[] counter = new int[1];
        int depth = walk(candidates, target, 0, 0, new ArrayList<>(), out, counter, true, 0);
        return new Result(out, counter[0], depth);
    }

    /** Every combination that sums to the target, with each candidate usable at most once. */
    public static Result withoutReuse(int[] candidates, int target) {
        check(candidates, target);
        List<List<Integer>> out = new ArrayList<>();
        int[] counter = new int[1];
        int depth = walk(candidates, target, 0, 0, new ArrayList<>(), out, counter, false, 0);
        return new Result(out, counter[0], depth);
    }

    private static int walk(int[] candidates, int target, int index, int sum, List<Integer> current,
                            List<List<Integer>> out, int[] counter, boolean reuse, int depth) {
        counter[0]++;
        if (sum == target) {
            out.add(new ArrayList<>(current));
            return depth;
        }
        if (index == candidates.length || sum > target) {
            return depth;
        }
        current.add(candidates[index]);
        int best = walk(candidates, target, reuse ? index : index + 1, sum + candidates[index], current, out, counter, reuse, depth + 1);
        current.remove(current.size() - 1);
        best = Math.max(best, walk(candidates, target, index + 1, sum, current, out, counter, reuse, depth));
        return best;
    }

    /**
     * The number of combinations that sum to the target with reuse, counted without building any of them.
     * The candidates are read one at a time, and every amount that can use the candidate takes it once more.
     */
    public static long countWithReuse(int[] candidates, int target) {
        check(candidates, target);
        long[] ways = new long[target + 1];
        ways[0] = 1;
        for (int candidate : candidates) {
            for (int amount = candidate; amount <= target; amount++) {
                ways[amount] += ways[amount - candidate];
            }
        }
        return ways[target];
    }

    private static void check(int[] candidates, int target) {
        if (candidates == null) {
            throw new IllegalArgumentException("candidates are required");
        }
        if (candidates.length > MAX_CANDIDATES) {
            throw new IllegalArgumentException("more than " + MAX_CANDIDATES + " candidates");
        }
        if (target < 0 || target > MAX_TARGET) {
            throw new IllegalArgumentException("target out of range");
        }
        for (int candidate : candidates) {
            if (candidate <= 0) {
                throw new IllegalArgumentException("candidates must be positive");
            }
        }
    }

    /** The decisions of a small case, one line per take, per skip and per answer. */
    public static List<String> trace(int[] candidates, int target) {
        check(candidates, target);
        List<String> lines = new ArrayList<>();
        traceWalk(candidates, target, 0, 0, new ArrayList<>(), lines);
        return lines;
    }

    private static void traceWalk(int[] candidates, int target, int index, int sum, List<Integer> current, List<String> lines) {
        if (sum == target) {
            lines.add("answer " + current);
            return;
        }
        if (index == candidates.length || sum > target) {
            lines.add("stop at index " + index + " with sum " + sum);
            return;
        }
        current.add(candidates[index]);
        lines.add("take " + candidates[index] + " at index " + index + " again");
        traceWalk(candidates, target, index, sum + candidates[index], current, lines);
        current.remove(current.size() - 1);
        lines.add("skip " + candidates[index] + " at index " + index);
        traceWalk(candidates, target, index + 1, sum, current, lines);
    }
}
