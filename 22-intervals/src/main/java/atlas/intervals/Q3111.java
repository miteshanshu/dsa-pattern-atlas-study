package atlas.intervals;

import java.util.Arrays;

/** LeetCode 3111 Minimum Rectangles to Cover Points: cover every point with the fewest rectangles of width w. */
public final class Q3111 {

    private Q3111() {
    }

    /**
     * The fewest rectangles of width at most w that cover every point. The height never decides anything,
     * because a rectangle can always be tall enough, so only the x coordinate is read.
     */
    public static int minRectanglesToCoverPoints(int[][] points, int w) {
        int[] xs = new int[points.length];
        for (int i = 0; i < points.length; i++) {
            xs[i] = points[i][0];
        }
        Arrays.sort(xs);
        int rectangles = 0;
        int i = 0;
        while (i < xs.length) {
            rectangles++;
            int reach = xs[i] + w;
            while (i < xs.length && xs[i] <= reach) {
                i++;
            }
        }
        return rectangles;
    }
}
