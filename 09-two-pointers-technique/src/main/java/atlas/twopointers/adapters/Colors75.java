package atlas.twopointers.adapters;

public final class Colors75 {
    public void sortColors(int[] nums) {
        int low = 0, mid = 0, high = nums.length - 1;
        while (mid <= high) {
            if (nums[mid] == 0) {
                int saved = nums[low]; nums[low++] = nums[mid]; nums[mid++] = saved;
            } else if (nums[mid] == 2) {
                int saved = nums[mid]; nums[mid] = nums[high]; nums[high--] = saved;
            } else mid++;
        }
    }
}
