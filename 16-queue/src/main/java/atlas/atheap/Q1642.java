package atlas.atheap;

import java.util.PriorityQueue;

/**
 * 1642. Furthest Building You Can Reach: the climbs paid with ladders are held in a min heap, so the smallest
 * of them can be swapped to bricks whenever a cheaper climb arrives and the heap is over its ladder count.
 */
public final class Q1642 {
    public int furthestBuilding(int[] heights, int bricks, int ladders) {
        PriorityQueue<Integer> laddersUsed = new PriorityQueue<>();
        for (int i = 0; i + 1 < heights.length; i++) {
            int climb = heights[i + 1] - heights[i];
            if (climb <= 0) {
                continue;
            }
            laddersUsed.add(climb);
            if (laddersUsed.size() > ladders) {
                bricks -= laddersUsed.poll();
            }
            if (bricks < 0) {
                return i;
            }
        }
        return heights.length - 1;
    }
}
