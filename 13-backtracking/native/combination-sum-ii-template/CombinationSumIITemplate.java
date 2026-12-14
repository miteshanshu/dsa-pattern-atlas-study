import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Template: sort the candidates, then take them in order, skipping a value that was already tried
 * at the same position of the answer, and move forward after every take so no candidate is used twice.
 */
public final class CombinationSumIITemplate {
    /** The largest target the answer building accepts. */
    public static final int MAX_TARGET = 40;
    /** The largest number of candidates the answer building accepts. */
    public static final int MAX_CANDIDATES = 10;

    private CombinationSumIITemplate() { }

    /** Every distinct combination that sums to the target, with each candidate used at most once. */
    public static List<List<Integer>> all(int[] candidates, int target) {
        if (candidates == null || candidates.length > MAX_CANDIDATES || target < 0 || target > MAX_TARGET) {
            throw new IllegalArgumentException("candidates are required and the target must be in range");
        }
        int[] values = candidates.clone();
        Arrays.sort(values);
        List<List<Integer>> out = new ArrayList<>();
        walk(values, target, 0, new ArrayList<>(), out);
        return out;
    }

    private static void walk(int[] values, int target, int start, List<Integer> current, List<List<Integer>> out) {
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
            walk(values, target - values[i], i + 1, current, out);
            current.remove(current.size() - 1);
        }
    }

    /** The number of distinct answers, counted one group of equal values at a time. */
    public static long count(int[] candidates, int target) {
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
                for (int amount = take * value; amount <= target; amount++) {
                    next[amount] += ways[amount - take * value];
                }
            }
            ways = next;
            start = end;
        }
        return ways[target];
    }
}
