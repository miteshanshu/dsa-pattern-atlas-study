package atlas.greedy;

import java.util.Arrays;

/** LeetCode 452. Minimum Number of Arrows to Burst Balloons. */
public final class Q452 {

    private Q452() {
    }

    /**
     * Returns the fewest arrows that burst every balloon.
     *
     * @param points pairs of a start and an end, where an arrow inside the pair bursts it
     * @return the fewest arrows
     */
    public static int findMinArrowShots(int[][] points) {
        int[][] byEnd = points.clone();
        Arrays.sort(byEnd, (one, other) -> Integer.compare(one[1], other[1]));
        long lastPoint = Long.MIN_VALUE;
        int arrows = 0;
        for (int[] point : byEnd) {
            if (point[0] > lastPoint) {
                arrows++;
                lastPoint = point[1];
            }
        }
        return arrows;
    }
}
