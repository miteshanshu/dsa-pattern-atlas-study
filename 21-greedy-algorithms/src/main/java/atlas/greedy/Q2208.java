package atlas.greedy;

import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * Halves the largest number until the sum has dropped by half, in the fewest operations.
 *
 * <p>Halving a larger number removes more than halving a smaller one, and the numbers only ever get smaller,
 * so taking the largest each time is the choice that removes the most per operation. The heap keeps the
 * largest on top and the loop stops as soon as the removed total reaches half of the original sum.</p>
 */
public final class Q2208 {

    private Q2208() {
    }

    /** The fewest operations that halve the array's sum. */
    public static int halveArray(int[] nums) {
        PriorityQueue<Double> heap = new PriorityQueue<>(Comparator.reverseOrder());
        double sum = 0;
        for (int value : nums) {
            heap.add((double) value);
            sum += value;
        }
        double target = sum / 2;
        double removed = 0;
        int steps = 0;
        while (removed < target) {
            double top = heap.poll();
            double half = top / 2;
            removed += half;
            heap.add(half);
            steps++;
        }
        return steps;
    }

    /**
     * The fewest operations by trying every order of choices.
     *
     * <p>The search keeps the multiset of current values and asks, for each operation count, whether some
     * order of that many halvings reaches the target. It explores breadth first, so the first count that
     * works is the fewest, and it is only usable on small arrays.</p>
     */
    public static int brute(int[] nums) {
        java.util.Set<String> seen = new java.util.HashSet<>();
        java.util.ArrayDeque<double[]> queue = new java.util.ArrayDeque<>();
        double sum = 0;
        double[] start = new double[nums.length];
        for (int at = 0; at < nums.length; at++) {
            start[at] = nums[at];
            sum += nums[at];
        }
        java.util.Arrays.sort(start);
        queue.add(start);
        seen.add(key(start));
        int steps = 0;
        while (!queue.isEmpty()) {
            int layer = queue.size();
            for (int at = 0; at < layer; at++) {
                double[] state = queue.poll();
                double total = 0;
                for (double value : state) {
                    total += value;
                }
                if (total * 2 <= sum + 1e-9) {
                    return steps;
                }
                for (int pick = 0; pick < state.length; pick++) {
                    double[] next = state.clone();
                    next[pick] = next[pick] / 2;
                    java.util.Arrays.sort(next);
                    if (seen.add(key(next))) {
                        queue.add(next);
                    }
                }
            }
            steps++;
        }
        return -1;
    }

    private static String key(double[] state) {
        StringBuilder text = new StringBuilder();
        for (double value : state) {
            text.append(Math.round(value * 1e6)).append(',');
        }
        return text.toString();
    }
}
