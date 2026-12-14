package atlas.athp;

import java.util.PriorityQueue;

/** LeetCode 1642. Furthest Building You Can Reach. */
public final class Q1642 {

    private Q1642() {
    }

    /**
     * The furthest building index reachable with the given bricks and ladders.
     *
     * <p>A climb has to be paid for, by a ladder or by bricks, so the ladders are worth most on the
     * largest climbs. A min heap keeps the climbs the ladders have been promised to, and when it
     * holds more than there are ladders the smallest of them is paid for with bricks instead. When
     * the bricks run out, the journey stops at the building before the climb that could not be paid.</p>
     */
    public static int furthestBuilding(int[] heights, int bricks, int ladders) {
        PriorityQueue<Integer> climbs = new PriorityQueue<>();
        for (int i = 0; i + 1 < heights.length; i++) {
            int climb = heights[i + 1] - heights[i];
            if (climb <= 0) {
                continue;
            }
            climbs.add(climb);
            if (climbs.size() > ladders) {
                bricks -= climbs.poll();
                if (bricks < 0) {
                    return i;
                }
            }
        }
        return heights.length - 1;
    }
}
