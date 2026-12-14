package atlas.sorting.nativeadapters;

public class WaveParity922 {
    public int[] sortArrayByParityII(int[] nums) {
        int odd = 1;
        for (int even = 0; even < nums.length; even += 2) {
            if ((nums[even] & 1) != 0) {
                while ((nums[odd] & 1) != 0) odd += 2;
                int held = nums[even]; nums[even] = nums[odd]; nums[odd] = held;
            }
        }
        return nums;
    }
}
