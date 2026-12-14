import java.util.ArrayList;
import java.util.List;

/**
 * Template: reuse of an element inside a combination.
 * The pick branch passes the same index again, so a candidate may be taken any number of times,
 * while the skip branch always moves forward so that every multiset is built once.
 */
public final class ReuseElementsTemplate {
    /** The largest target the answer building accepts. */
    public static final int MAX_TARGET = 60;

    private ReuseElementsTemplate() { }

    /** Every combination of the candidates that sums to the target, with every candidate usable many times. */
    public static List<List<Integer>> all(int[] candidates, int target) {
        if (candidates == null || target < 0 || target > MAX_TARGET) {
            throw new IllegalArgumentException("candidates are required and the target must be in range");
        }
        List<List<Integer>> out = new ArrayList<>();
        walk(candidates, target, 0, 0, new ArrayList<>(), out);
        return out;
    }

    private static void walk(int[] candidates, int target, int index, int sum, List<Integer> current, List<List<Integer>> out) {
        if (sum == target) {
            out.add(new ArrayList<>(current));
            return;
        }
        if (index == candidates.length || sum > target) {
            return;
        }
        current.add(candidates[index]);
        walk(candidates, target, index, sum + candidates[index], current, out);
        current.remove(current.size() - 1);
        walk(candidates, target, index + 1, sum, current, out);
    }

    /** The index the pick branch passes next: the same index when an element may be reused, the next one when not. */
    public static int nextIndex(int index, boolean reuse) {
        if (index < 0) {
            throw new IllegalArgumentException("index must not be negative");
        }
        return reuse ? index : index + 1;
    }

    /** The number of combinations with reuse, counted by the amount table instead of by building them. */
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
