package atlas.sorting.nativeadapters;

public class Ideal775 {
    public boolean isIdealPermutation(int[] nums) {
        int olderMaximum = Integer.MIN_VALUE;
        for (int right = 2; right < nums.length; right++) {
            olderMaximum = Math.max(olderMaximum, nums[right - 2]);
            if (olderMaximum > nums[right]) return false;
        }
        return true;
    }
}
