package atlas.sorting.adapters.colorpartition;

public class Solution {
    public void sortColors(int[] nums) {
        int low = 0, scan = 0, high = nums.length;
        while (scan < high) {
            if (nums[scan] == 0) swap(nums, low++, scan++);
            else if (nums[scan] == 2) swap(nums, scan, --high);
            else scan++;
        }
    }
    private void swap(int[] a, int i, int j) {
        int hold = a[i]; a[i] = a[j]; a[j] = hold;
    }
}
