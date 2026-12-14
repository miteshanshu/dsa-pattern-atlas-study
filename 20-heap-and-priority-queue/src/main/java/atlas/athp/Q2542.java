package atlas.athp;

import java.util.Arrays;
import java.util.PriorityQueue;

/** LeetCode 2542. Maximum Subsequence Score. */
public final class Q2542 {

    private Q2542() {
    }

    /**
     * The largest sum of a chosen subsequence of k values times the smallest of its paired values.
     *
     * <p>Sort the pairs by the second array downwards, so that the pair being considered is always the
     * smallest second value in the set. A min heap of the k largest first values keeps the sum as
     * large as it can be, and the smallest of the heap leaves as soon as a better value arrives.</p>
     */
    public static long maxScore(int[] nums1, int[] nums2, int k) {
        int n = nums1.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (x, y) -> nums2[y] - nums2[x]);
        PriorityQueue<Integer> chosen = new PriorityQueue<>();
        long sum = 0;
        long best = 0;
        for (int i = 0; i < n; i++) {
            int at = order[i];
            chosen.add(nums1[at]);
            sum += nums1[at];
            if (chosen.size() > k) {
                sum -= chosen.poll();
            }
            if (chosen.size() == k) {
                best = Math.max(best, sum * nums2[at]);
            }
        }
        return best;
    }
}
