package atlas.sorting.adapters.frequencyarray;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class Solution {
    public int[] frequencySort(int[] nums) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : nums) counts.merge(value, 1, Integer::sum);
        List<Integer> keys = new ArrayList<>(counts.keySet());
        keys.sort((a, b) -> {
            int byCount = Integer.compare(counts.get(a), counts.get(b));
            return byCount != 0 ? byCount : Integer.compare(b, a);
        });
        int[] result = new int[nums.length];
        int next = 0;
        for (int key : keys)
            for (int i = 0; i < counts.get(key); i++) result[next++] = key;
        return result;
    }
}
