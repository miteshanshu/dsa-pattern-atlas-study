package atlas.athp;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** LeetCode 1481. Least Number of Unique Integers after K Removals. */
public final class Q1481 {

    private Q1481() {
    }

    /**
     * The fewest distinct values that can be left after removing exactly k elements.
     *
     * <p>Removing a value costs one removal per copy of it, so the cheapest values to remove are the
     * ones with the fewest copies. Counting the values and placing each count in the bucket of its
     * own size puts those values in order without sorting anything: the buckets are then read from
     * the smallest count up, whole values are removed while the budget allows, and the count of
     * values left is the answer.</p>
     */
    public static int findLeastNumOfUniqueInts(int[] arr, int k) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : arr) {
            counts.merge(value, 1, Integer::sum);
        }
        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i <= arr.length; i++) {
            buckets.add(new ArrayList<>());
        }
        for (int count : counts.values()) {
            buckets.get(count).add(count);
        }
        int remaining = counts.size();
        int budget = k;
        for (int frequency = 1; frequency < buckets.size() && budget > 0; frequency++) {
            for (int ignored : buckets.get(frequency)) {
                if (budget < frequency) {
                    return remaining;
                }
                budget -= frequency;
                remaining--;
            }
        }
        return remaining;
    }
}
