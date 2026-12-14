package atlas.athistogram;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * The largest rectangle in a histogram, two ways: the expansion that measures every bar, and the increasing stack that
 * closes a bar only when a shorter one arrives.
 */
public final class LargestRectangle {
    private LargestRectangle() {
    }

    /** The direct expansion: from each bar, read outward while the neighbours are at least as tall. */
    public static RectResult brute(int[] heights) {
        int n = heights.length;
        long largest = 0;
        int reads = 0;
        for (int i = 0; i < n; i++) {
            int left = i;
            while (left > 0) {
                reads++;
                if (heights[left - 1] < heights[i]) {
                    break;
                }
                left--;
            }
            int right = i;
            while (right < n - 1) {
                reads++;
                if (heights[right + 1] < heights[i]) {
                    break;
                }
                right++;
            }
            largest = Math.max(largest, (long) heights[i] * (right - left + 1));
        }
        return new RectResult(largest, reads, 0, 0);
    }

    /**
     * The increasing stack: bars increase from the bottom to the top, and a shorter bar closes every taller one, which
     * gives each closed bar its width. A zero bar at the end closes whatever is left.
     */
    public static RectResult stack(int[] heights) {
        int n = heights.length;
        Deque<Integer> open = new ArrayDeque<>();
        long largest = 0;
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        for (int i = 0; i <= n; i++) {
            int height = i == n ? 0 : heights[i];
            reads++;
            while (!open.isEmpty() && heights[open.peek()] >= height) {
                int bar = open.pop();
                pops++;
                int left = open.isEmpty() ? 0 : open.peek() + 1;
                largest = Math.max(largest, (long) heights[bar] * (i - left));
            }
            if (i < n) {
                open.push(i);
                pushes++;
            }
        }
        return new RectResult(largest, reads, pushes, pops);
    }
}
