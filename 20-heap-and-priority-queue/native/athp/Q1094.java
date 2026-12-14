package atlas.athp;

import java.util.Arrays;
import java.util.PriorityQueue;

/** LeetCode 1094. Car Pooling. */
public final class Q1094 {

    private Q1094() {
    }

    /**
     * Returns whether every trip can be carried when passengers are dropped off before new ones are
     * picked up at the same place.
     *
     * <p>The reading is the row's: the trips are sorted by where they start, and a min heap keyed by
     * the place a trip ends and then by its count holds the trips still on board. Every trip that
     * ends at or before the next start is taken off the heap and its passengers leave the car before
     * the new ones are counted.</p>
     */
    public static boolean carPooling(int[][] trips, int capacity) {
        int[][] byStart = trips.clone();
        Arrays.sort(byStart, (one, other) -> Integer.compare(one[1], other[1]));
        PriorityQueue<int[]> onBoard = new PriorityQueue<>((one, other) -> {
            if (one[0] != other[0]) {
                return Integer.compare(one[0], other[0]);
            }
            return Integer.compare(one[1], other[1]);
        });
        int load = 0;
        for (int[] trip : byStart) {
            int from = trip[1];
            while (!onBoard.isEmpty() && onBoard.peek()[0] <= from) {
                load -= onBoard.poll()[1];
            }
            load += trip[0];
            if (load > capacity) {
                return false;
            }
            onBoard.add(new int[] {trip[2], trip[0]});
        }
        return true;
    }
}
