package atlas.atrapping;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * The water held between bars, three ways: the per cell scan of both walls, the decreasing stack of open basins, and the
 * two pointers that walk inward from the ends.
 */
public final class TrappingRainWater {
    private TrappingRainWater() {
    }

    /** The direct read: every cell asks the tallest bar to its left and to its right, and holds the lower of the two. */
    public static TrapResult brute(int[] heights) {
        int n = heights.length;
        long water = 0;
        int reads = 0;
        for (int i = 0; i < n; i++) {
            int leftMax = 0;
            for (int j = i; j >= 0; j--) {
                reads++;
                leftMax = Math.max(leftMax, heights[j]);
            }
            int rightMax = 0;
            for (int j = i; j < n; j++) {
                reads++;
                rightMax = Math.max(rightMax, heights[j]);
            }
            water += Math.min(leftMax, rightMax) - heights[i];
        }
        return new TrapResult(water, reads, 0, 0);
    }

    /**
     * The decreasing stack: a bar lower than the top opens a basin, and a taller bar closes it, so every closed basin
     * adds the water between the two walls and the floor that was popped.
     */
    public static TrapResult stack(int[] heights) {
        int n = heights.length;
        Deque<Integer> open = new ArrayDeque<>();
        long water = 0;
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        for (int i = 0; i < n; i++) {
            reads++;
            while (!open.isEmpty() && heights[i] > heights[open.peek()]) {
                int floor = open.pop();
                pops++;
                if (open.isEmpty()) {
                    break;
                }
                int left = open.peek();
                int width = i - left - 1;
                int depth = Math.min(heights[i], heights[left]) - heights[floor];
                water += (long) width * depth;
            }
            open.push(i);
            pushes++;
        }
        return new TrapResult(water, reads, pushes, pops);
    }

    /** The two pointers: the shorter wall decides how much the current cell holds, so the taller side waits. */
    public static TrapResult twoPointers(int[] heights) {
        int left = 0;
        int right = heights.length - 1;
        int leftMax = 0;
        int rightMax = 0;
        long water = 0;
        int reads = 0;
        while (left < right) {
            reads++;
            if (heights[left] <= heights[right]) {
                leftMax = Math.max(leftMax, heights[left]);
                water += leftMax - heights[left];
                left++;
            } else {
                rightMax = Math.max(rightMax, heights[right]);
                water += rightMax - heights[right];
                right--;
            }
        }
        return new TrapResult(water, reads, 0, 0);
    }
}
