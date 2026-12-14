package atlas.athp;

import java.util.Arrays;
import java.util.PriorityQueue;

/** LeetCode 1942. The Number of the Smallest Unoccupied Chair. */
public final class Q1942 {

    private Q1942() {
    }

    /**
     * Returns the chair the target friend sits on when every friend takes the smallest free chair and
     * chairs are freed at the moment their friend leaves.
     *
     * <p>The reading is the row's two frontiers: friends are met in order of arrival, a min heap keyed
     * by leaving time frees the chairs whose friend has left before the next arrival, and a second min
     * heap of free chair numbers gives the smallest one in a single read.</p>
     */
    public static int smallestChair(int[][] times, int targetFriend) {
        int[][] order = new int[times.length][3];
        for (int i = 0; i < times.length; i++) {
            order[i][0] = times[i][0];
            order[i][1] = times[i][1];
            order[i][2] = i;
        }
        Arrays.sort(order, (one, other) -> Integer.compare(one[0], other[0]));
        PriorityQueue<int[]> leaving = new PriorityQueue<>((one, other) -> {
            if (one[0] != other[0]) {
                return Integer.compare(one[0], other[0]);
            }
            return Integer.compare(one[1], other[1]);
        });
        PriorityQueue<Integer> free = new PriorityQueue<>();
        int nextChair = 0;
        for (int[] friend : order) {
            while (!leaving.isEmpty() && leaving.peek()[0] <= friend[0]) {
                free.add(leaving.poll()[1]);
            }
            int chair;
            if (!free.isEmpty()) {
                chair = free.poll();
            } else {
                chair = nextChair;
                nextChair++;
            }
            if (friend[2] == targetFriend) {
                return chair;
            }
            leaving.add(new int[] {friend[1], chair});
        }
        return -1;
    }
}
