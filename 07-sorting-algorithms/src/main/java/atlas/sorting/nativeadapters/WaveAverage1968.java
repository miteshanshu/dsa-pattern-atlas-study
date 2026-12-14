package atlas.sorting.nativeadapters;

public class WaveAverage1968 {
    public int[] rearrangeArray(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            boolean upward = (i & 1) == 1;
            if (upward ? nums[i - 1] > nums[i] : nums[i - 1] < nums[i]) {
                int held = nums[i]; nums[i] = nums[i - 1]; nums[i - 1] = held;
            }
        }
        return nums;
    }
}
