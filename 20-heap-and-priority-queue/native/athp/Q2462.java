package atlas.athp;

import java.util.PriorityQueue;

/** LeetCode 2462. Total Cost to Hire K Workers. */
public final class Q2462 {

    private Q2462() {
    }

    /**
     * Returns the total cost of hiring k workers when each session may take only the cheapest of the
     * first or last candidates workers still available.
     *
     * <p>The reading is the row's frontier: two min heaps hold the candidates at the two ends, each
     * keyed by cost and then by index so the tie goes to the smaller index, and a session takes the
     * cheaper of the two fronts and refills that side from the workers between the ends.</p>
     */
    public static long totalCost(int[] costs, int k, int candidates) {
        PriorityQueue<int[]> front = new PriorityQueue<>((one, other) -> {
            if (one[0] != other[0]) {
                return Integer.compare(one[0], other[0]);
            }
            return Integer.compare(one[1], other[1]);
        });
        PriorityQueue<int[]> back = new PriorityQueue<>((one, other) -> {
            if (one[0] != other[0]) {
                return Integer.compare(one[0], other[0]);
            }
            return Integer.compare(one[1], other[1]);
        });
        int left = 0;
        int right = costs.length - 1;
        while (left <= right && front.size() < candidates) {
            front.add(new int[] {costs[left], left});
            left++;
        }
        while (right >= left && back.size() < candidates) {
            back.add(new int[] {costs[right], right});
            right--;
        }
        long total = 0;
        for (int hired = 0; hired < k; hired++) {
            boolean takeFront = back.isEmpty()
                    || (!front.isEmpty() && front.peek()[0] < back.peek()[0])
                    || (!front.isEmpty() && front.peek()[0] == back.peek()[0] && front.peek()[1] < back.peek()[1]);
            if (takeFront) {
                total += front.poll()[0];
                if (left <= right) {
                    front.add(new int[] {costs[left], left});
                    left++;
                }
            } else {
                total += back.poll()[0];
                if (right >= left) {
                    back.add(new int[] {costs[right], right});
                    right--;
                }
            }
        }
        return total;
    }
}
