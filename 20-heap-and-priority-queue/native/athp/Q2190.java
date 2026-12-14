package atlas.athp;

import java.util.HashMap;
import java.util.Map;

/** LeetCode 2190. Most Frequent Number Following Key In an Array. */
public final class Q2190 {

    private Q2190() {
    }

    /**
     * The value that most often comes straight after the key.
     *
     * <p>One pass counts how often each value follows the key, and the answer is the value with the
     * largest count. A heap is not needed for the largest of a map of counts, because one comparison
     * per entry keeps the best so far, which is the reading a later row of this chapter separates out.
     */
    public static int mostFrequent(int[] nums, int key) {
        Map<Integer, Integer> followers = new HashMap<>();
        for (int i = 0; i + 1 < nums.length; i++) {
            if (nums[i] == key) {
                followers.merge(nums[i + 1], 1, Integer::sum);
            }
        }
        int best = -1;
        int bestCount = 0;
        for (Map.Entry<Integer, Integer> entry : followers.entrySet()) {
            if (entry.getValue() > bestCount) {
                best = entry.getKey();
                bestCount = entry.getValue();
            }
        }
        return best;
    }
}
