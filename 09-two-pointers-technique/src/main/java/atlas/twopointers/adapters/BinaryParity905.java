package atlas.twopointers.adapters;

public final class BinaryParity905 {
    public int[] sortArrayByParity(int[] nums) {
        int left = 0, right = nums.length;
        while (left < right) {
            if ((nums[left] & 1) == 0) left++;
            else {
                int saved = nums[left];
                nums[left] = nums[--right];
                nums[right] = saved;
            }
        }
        return nums;
    }
}
