package atlas.intervals;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

/** LeetCode 502 IPO: sort by the capital a project needs, then take the best profit the capital can reach. */
public final class Q502 {

    private Q502() {
    }

    /** The largest capital reachable after at most k projects, starting from w. */
    public static int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        int n = profits.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, Comparator.comparingInt(i -> capital[i]));
        PriorityQueue<Integer> affordable = new PriorityQueue<>(Comparator.reverseOrder());
        int next = 0;
        int capitalNow = w;
        for (int round = 0; round < k; round++) {
            while (next < n && capital[order[next]] <= capitalNow) {
                affordable.add(profits[order[next]]);
                next++;
            }
            if (affordable.isEmpty()) {
                break;
            }
            capitalNow += affordable.poll();
        }
        return capitalNow;
    }
}
