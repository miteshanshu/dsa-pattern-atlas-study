import java.util.HashMap;
import java.util.Map;

class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> last = new HashMap<>();
        for (int right = 0; right < nums.length; right++) {
            Integer previous = last.put(nums[right], right);
            if (previous != null && right - previous <= k) return true;
        }
        return false;
    }
}
