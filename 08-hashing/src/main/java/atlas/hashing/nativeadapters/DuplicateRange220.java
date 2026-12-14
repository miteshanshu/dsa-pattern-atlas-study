package atlas.hashing.nativeadapters;

import java.util.HashMap;
import java.util.Map;

public class DuplicateRange220 {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        if (indexDiff <= 0 || valueDiff < 0) return false;
        long width = (long) valueDiff + 1;
        Map<Long, Long> active = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            long value = nums[i];
            long bucket = Math.floorDiv(value, width);
            if (active.containsKey(bucket)) return true;
            Long lower = active.get(bucket - 1);
            Long upper = active.get(bucket + 1);
            if (lower != null && value - lower <= valueDiff) return true;
            if (upper != null && upper - value <= valueDiff) return true;
            active.put(bucket, value);
            // Query first: distance exactly indexDiff is still allowed.
            if (i >= indexDiff) {
                active.remove(Math.floorDiv((long) nums[i - indexDiff], width));
            }
        }
        return false;
    }
}
