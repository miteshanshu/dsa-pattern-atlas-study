package atlas.previousgreater;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem 1130, Minimum Cost Tree From Leaf Values.
 * A decreasing stack holds the leaves still waiting for a greater leaf to their right; each leaf that is popped is
 * charged the product of itself and the smaller of its two neighbours, which is the previous greater rule read as a
 * cost.
 */
public final class Q1130 {
    private Q1130() {
    }

    public static int mctFromLeafValues(int[] arr) {
        Deque<Integer> waiting = new ArrayDeque<>();
        waiting.push(Integer.MAX_VALUE);
        int total = 0;
        for (int value : arr) {
            while (waiting.peek() <= value) {
                int middle = waiting.pop();
                total += middle * Math.min(waiting.peek(), value);
            }
            waiting.push(value);
        }
        while (waiting.size() > 2) {
            int middle = waiting.pop();
            total += middle * waiting.peek();
        }
        return total;
    }
}
