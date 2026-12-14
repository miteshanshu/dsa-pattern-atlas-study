class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int[] result = new int[nums.length];
        int write = 0;
        for (int item : nums) if (item < pivot) result[write++] = item;
        for (int item : nums) if (item == pivot) result[write++] = item;
        for (int item : nums) if (item > pivot) result[write++] = item;
        return result;
    }
}
