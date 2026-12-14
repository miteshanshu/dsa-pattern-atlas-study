package atlas.hashing.adapters.counttopk;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CountTopK347 {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frequency = new HashMap<>();
        for (int value : nums) frequency.put(value, frequency.getOrDefault(value, 0) + 1);
        List<List<Integer>> buckets = new ArrayList<>(nums.length + 1);
        for (int i = 0; i <= nums.length; i++) buckets.add(null);
        for (var entry : frequency.entrySet()) {
            int count = entry.getValue();
            if (buckets.get(count) == null) buckets.set(count, new ArrayList<>());
            buckets.get(count).add(entry.getKey());
        }
        int[] result = new int[k];
        int used = 0;
        for (int count = nums.length; count > 0 && used < k; count--) {
            List<Integer> group = buckets.get(count);
            if (group == null) continue;
            for (int value : group) {
                result[used++] = value;
                if (used == k) break;
            }
        }
        return result;
    }
}
