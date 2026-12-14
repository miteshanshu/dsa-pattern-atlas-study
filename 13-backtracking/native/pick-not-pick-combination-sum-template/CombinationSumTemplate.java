import java.util.ArrayList;
import java.util.List;

/**
 * Template: pick or not pick over the candidates of a target sum.
 * At one index the recursion either takes the candidate or leaves it out, and the answer is kept when the sum hits the target.
 */
public final class CombinationSumTemplate {
    /** The largest target the answer building accepts. */
    public static final int MAX_TARGET = 60;

    private CombinationSumTemplate() { }

    /** Every combination that sums to the target, with the reuse rule deciding whether an index may be taken again. */
    public static List<List<Integer>> all(int[] candidates, int target, boolean reuse) {
        if (candidates == null || target < 0 || target > MAX_TARGET) {
            throw new IllegalArgumentException("candidates are required and the target must be in range");
        }
        List<List<Integer>> out = new ArrayList<>();
        walk(candidates, target, 0, 0, new ArrayList<>(), out, reuse);
        return out;
    }

    private static void walk(int[] candidates, int target, int index, int sum, List<Integer> current, List<List<Integer>> out, boolean reuse) {
        if (sum == target) {
            out.add(new ArrayList<>(current));
            return;
        }
        if (index == candidates.length || sum > target) {
            return;
        }
        current.add(candidates[index]);
        walk(candidates, target, reuse ? index : index + 1, sum + candidates[index], current, out, reuse);
        current.remove(current.size() - 1);
        walk(candidates, target, index + 1, sum, current, out, reuse);
    }

    /** The number of combinations that sum to the target with reuse, counted without building any of them. */
    public static long count(int[] candidates, int target) {
        if (candidates == null || target < 0) {
            throw new IllegalArgumentException("candidates are required and the target must not be negative");
        }
        long[] ways = new long[target + 1];
        ways[0] = 1;
        for (int candidate : candidates) {
            for (int amount = candidate; amount <= target; amount++) {
                ways[amount] += ways[amount - candidate];
            }
        }
        return ways[target];
    }
}
