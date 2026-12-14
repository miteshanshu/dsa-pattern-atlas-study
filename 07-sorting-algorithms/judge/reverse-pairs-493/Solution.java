class Solution {
    public int reversePairs(int[] nums) {
        return (int) count(nums, new int[nums.length], 0, nums.length);
    }
    private long count(int[] a, int[] buffer, int lo, int hi) {
        if (hi - lo < 2) return 0;
        int mid = lo + (hi - lo) / 2;
        long pairs = count(a, buffer, lo, mid) + count(a, buffer, mid, hi);
        int right = mid;
        for (int left = lo; left < mid; left++) {
            while (right < hi && (long) a[left] > 2L * a[right]) right++;
            pairs += right - mid;
        }
        System.arraycopy(a, lo, buffer, lo, hi - lo);
        int left = lo; right = mid;
        for (int out = lo; out < hi; out++) {
            if (left == mid) a[out] = buffer[right++];
            else if (right == hi) a[out] = buffer[left++];
            else if (buffer[left] <= buffer[right]) a[out] = buffer[left++];
            else a[out] = buffer[right++];
        }
        return pairs;
    }
}
