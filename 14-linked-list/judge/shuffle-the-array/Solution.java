class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] out = new int[2 * n];
        int at = 0;
        for (int i = 0; i < n; i++) {
            out[at++] = nums[i];
            out[at++] = nums[i + n];
        }
        return out;
    }
}
