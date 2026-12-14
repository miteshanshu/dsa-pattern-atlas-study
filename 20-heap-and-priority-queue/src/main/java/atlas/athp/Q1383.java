package atlas.athp;

import java.util.Arrays;
import java.util.PriorityQueue;

/** LeetCode 1383. Maximum Performance of a Team. */
public final class Q1383 {

    private static final int MOD = 1_000_000_007;

    private Q1383() {
    }

    /**
     * Returns the largest performance of a team of at most k engineers, where performance is the sum
     * of the team's speeds times the smallest efficiency in the team.
     *
     * <p>The reading is the row's: the engineers are sorted by efficiency from the largest down, so
     * the engineer being considered is always the least efficient one in the team, and a min heap of
     * speeds keeps the k largest speeds seen so far, which is what the sum should be for that
     * efficiency.</p>
     */
    public static int maxPerformance(int n, int[] speed, int[] efficiency, int k) {
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (one, other) -> Integer.compare(efficiency[other], efficiency[one]));
        PriorityQueue<Integer> chosen = new PriorityQueue<>();
        long sum = 0;
        long best = 0;
        for (int index : order) {
            chosen.add(speed[index]);
            sum += speed[index];
            if (chosen.size() > k) {
                sum -= chosen.poll();
            }
            best = Math.max(best, sum * efficiency[index]);
        }
        return (int) (best % MOD);
    }
}
