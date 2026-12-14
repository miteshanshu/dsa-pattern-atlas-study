package atlas.athp;

import java.util.Arrays;
import java.util.PriorityQueue;

/** LeetCode 1851. Minimum Interval to Include Each Query. */
public final class Q1851 {

    private Q1851() {
    }

    /**
     * Returns, for every query, the size of the smallest interval that contains it, or minus one when
     * no interval does.
     *
     * <p>The reading is the row's: the intervals are sorted by their left end and the queries are
     * answered in increasing order, so a pointer pushes every interval whose left end has been
     * reached, and a min heap keyed by the interval's size and then by its right end holds the
     * intervals still open. Every interval that ends before the query is taken off the heap, which
     * leaves the smallest open interval at its front.</p>
     */
    public static int[] minInterval(int[][] intervals, int[] queries) {
        int n = intervals.length;
        int q = queries.length;
        int[][] byLeft = intervals.clone();
        Arrays.sort(byLeft, (one, other) -> Integer.compare(one[0], other[0]));
        Integer[] order = new Integer[q];
        for (int i = 0; i < q; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (one, other) -> Integer.compare(queries[one], queries[other]));
        PriorityQueue<int[]> open = new PriorityQueue<>((one, other) -> {
            if (one[0] != other[0]) {
                return Integer.compare(one[0], other[0]);
            }
            return Integer.compare(one[1], other[1]);
        });
        int[] answer = new int[q];
        int at = 0;
        for (int index : order) {
            int value = queries[index];
            while (at < n && byLeft[at][0] <= value) {
                open.add(new int[] {byLeft[at][1] - byLeft[at][0] + 1, byLeft[at][1]});
                at++;
            }
            while (!open.isEmpty() && open.peek()[1] < value) {
                open.poll();
            }
            answer[index] = open.isEmpty() ? -1 : open.peek()[0];
        }
        return answer;
    }
}
