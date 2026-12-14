package atlas.sorting.adapters.windowbuckets;
import java.util.HashMap;
import java.util.Map;
public class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        long width = (long) valueDiff + 1;
        Map<Long, Long> window = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            long value = nums[i], bucket = Math.floorDiv(value, width);
            if (window.containsKey(bucket)) return true;
            Long left = window.get(bucket - 1), right = window.get(bucket + 1);
            if (left != null && value - left <= valueDiff) return true;
            if (right != null && right - value <= valueDiff) return true;
            window.put(bucket, value);
            if (i >= indexDiff) window.remove(Math.floorDiv((long) nums[i - indexDiff], width));
        }
        return false;
    }
}
