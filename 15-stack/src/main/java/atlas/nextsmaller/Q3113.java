package atlas.nextsmaller;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem 3113, Find the Number of Subarrays Where Boundary Elements Are Maximum.
 * An increasing stack keeps, for every value still standing, how many equal values have been seen in a row with
 * nothing larger between them, because that count is how many subarrays end at the current position with it.
 */
public final class Q3113 {
    private Q3113() {
    }

    public static long numberOfSubarrays(int[] nums) {
        Deque<int[]> waiting = new ArrayDeque<>();
        long total = 0;
        for (int value : nums) {
            int run = 1;
            while (!waiting.isEmpty() && waiting.peek()[0] < value) {
                waiting.pop();
            }
            if (!waiting.isEmpty() && waiting.peek()[0] == value) {
                run = waiting.pop()[1] + 1;
            }
            waiting.push(new int[] {value, run});
            total += run;
        }
        return total;
    }
}
