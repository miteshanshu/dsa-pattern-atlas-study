package atlas.twopointers.adapters;

public final class PositivePrefix41 {
    public int firstMissingPositive(int[] nums) {
        int left = 0, right = nums.length;
        while (left < right) {
            if (nums[left] > 0) left++;
            else {
                int saved = nums[left];
                nums[left] = nums[--right];
                nums[right] = saved;
            }
        }
        int positives = left;
        for (int i = 0; i < positives; i++) {
            // Only initially positive values enter this prefix, never MIN_VALUE or zero.
            int value = nums[i] < 0 ? -nums[i] : nums[i];
            if (value <= positives && nums[value - 1] > 0) nums[value - 1] = -nums[value - 1];
        }
        for (int i = 0; i < positives; i++) if (nums[i] > 0) return i + 1;
        return positives + 1;
    }
}
