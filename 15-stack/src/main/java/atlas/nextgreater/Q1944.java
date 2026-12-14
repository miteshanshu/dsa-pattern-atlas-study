package atlas.nextgreater;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem 1944, Number of Visible People in a Queue.
 * Walking from the right, each person sees every shorter person the stack still holds and then the first taller one,
 * because that taller person is the one who blocks the view past them.
 */
public final class Q1944 {
    private Q1944() {
    }

    public static int[] canSeePersonsCount(int[] heights) {
        int n = heights.length;
        int[] seen = new int[n];
        Deque<Integer> waiting = new ArrayDeque<>();
        for (int i = n - 1; i >= 0; i--) {
            int count = 0;
            while (!waiting.isEmpty() && heights[waiting.peek()] < heights[i]) {
                waiting.pop();
                count++;
            }
            if (!waiting.isEmpty()) {
                count++;
            }
            seen[i] = count;
            waiting.push(i);
        }
        return seen;
    }
}
