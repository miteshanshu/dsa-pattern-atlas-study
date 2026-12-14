package atlas.athp;

import java.util.Arrays;
import java.util.PriorityQueue;

/** LeetCode 2406. Divide Intervals Into Minimum Number of Groups. */
public final class Q2406 {

    private Q2406() {
    }

    /**
     * The fewest groups the intervals can be split into so that no two in a group overlap.
     *
     * <p>Sorting by the left end means each interval arrives after every interval that could share
     * its group. A min heap of the right ends says which group frees up first: if that end is before
     * the new left end, the group can be reused, and otherwise the interval needs a new one.</p>
     */
    public static int minGroups(int[][] intervals) {
        Arrays.sort(intervals, (x, y) -> x[0] != y[0] ? x[0] - y[0] : x[1] - y[1]);
        PriorityQueue<Integer> ends = new PriorityQueue<>();
        for (int[] interval : intervals) {
            if (!ends.isEmpty() && ends.peek() < interval[0]) {
                ends.poll();
            }
            ends.add(interval[1]);
        }
        return ends.size();
    }
}
