package atlas.athp;

import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

/** LeetCode 857. Minimum Cost to Hire K Workers. */
public final class Q857 {

    private Q857() {
    }

    /**
     * The least money that hires exactly k workers, where every worker is paid their own wage or the
     * same rate per unit of quality as the best paid one in the group.
     *
     * <p>Sorting by wage per unit of quality means the worker being considered sets the rate for the
     * group. A heap of the k largest qualities of the workers seen so far keeps the total quality as
     * small as it can be, and the largest quality leaves whenever a cheaper one arrives.</p>
     */
    public static double mincostToHireWorkers(int[] quality, int[] wage, int k) {
        int n = quality.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (x, y) -> Double.compare((double) wage[x] / quality[x], (double) wage[y] / quality[y]));
        PriorityQueue<Integer> chosen = new PriorityQueue<>(Collections.reverseOrder());
        double best = Double.MAX_VALUE;
        long totalQuality = 0;
        for (int i = 0; i < n; i++) {
            int at = order[i];
            chosen.add(quality[at]);
            totalQuality += quality[at];
            if (chosen.size() > k) {
                totalQuality -= chosen.poll();
            }
            if (chosen.size() == k) {
                double rate = (double) wage[at] / quality[at];
                best = Math.min(best, totalQuality * rate);
            }
        }
        return best;
    }
}
