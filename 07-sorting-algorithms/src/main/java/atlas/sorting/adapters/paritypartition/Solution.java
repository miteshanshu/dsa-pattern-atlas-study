package atlas.sorting.adapters.paritypartition;

public class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int evenEnd = 0;
        for (int i = 0; i < nums.length; i++) {
            if ((nums[i] & 1) == 0) {
                int hold = nums[evenEnd]; nums[evenEnd++] = nums[i]; nums[i] = hold;
            }
        }
        return nums;
    }
}
