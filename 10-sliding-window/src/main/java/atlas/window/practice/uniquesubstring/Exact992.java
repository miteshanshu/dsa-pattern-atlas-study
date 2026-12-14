package atlas.window.practice.uniquesubstring;

import java.util.HashMap;
import java.util.Map;

public class Exact992 {
    public int subarraysWithKDistinct(int[] nums, int k) {
        Map<Integer, Integer> wide = new HashMap<>();
        Map<Integer, Integer> narrow = new HashMap<>();
        int leftK = 0, leftFewer = 0;
        long total = 0;
        for (int right = 0; right < nums.length; right++) {
            wide.merge(nums[right], 1, Integer::sum);
            narrow.merge(nums[right], 1, Integer::sum);
            while (wide.size() > k) remove(wide, nums[leftK++]);
            while (narrow.size() >= k) remove(narrow, nums[leftFewer++]);
            // Valid starts for exactly k are [leftK, leftFewer).
            total += leftFewer - leftK;
        }
        return Math.toIntExact(total);
    }

    private void remove(Map<Integer, Integer> counts, int value) {
        int remaining = counts.get(value) - 1;
        if (remaining == 0) counts.remove(value);
        else counts.put(value, remaining);
    }
}
