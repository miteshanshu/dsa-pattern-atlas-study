package atlas.expand;

import java.util.Arrays;

/** The lesson and both practice problems, printed. */
public final class ExpandDemo {
    private ExpandDemo() {
    }

    public static void main(String[] args) {
        int[] heights = new int[1024];
        for (int i = 0; i < heights.length; i++) {
            heights[i] = i * 3;
        }
        int found = Expand.firstAtLeast(heights, 1500);
        System.out.println("first at least 1500: " + found);
        long step = Expand.firstTrue(k -> (long) k * (k + 1) / 2 >= 500000, 1000000);
        System.out.println("first triangular past 500000: " + step);
        System.out.println("q2563 first: " + Q2563.countFairPairs(new int[] {0, 1, 7, 4, 4, 5}, 3, 6));
        System.out.println("q2563 second: " + Q2563.countFairPairs(new int[] {1, 7, 9, 2, 5}, 11, 11));
        System.out.println("q2563 third: " + Q2563.countFairPairs(new int[] {0, 0, 0, 0, 0, 0}, 0, 0));
        System.out.println("q2070 first: " + Arrays.toString(Q2070.maximumBeauty(
                new int[][] {{1, 2}, {3, 2}, {2, 4}, {5, 6}, {3, 5}}, new int[] {1, 2, 3, 4, 5, 6})));
        System.out.println("q2070 second: " + Arrays.toString(Q2070.maximumBeauty(
                new int[][] {{1, 2}, {1, 2}, {1, 3}, {1, 4}}, new int[] {1})));
        System.out.println("q2070 third: " + Arrays.toString(Q2070.maximumBeauty(
                new int[][] {{10, 1000}}, new int[] {5})));
    }
}
