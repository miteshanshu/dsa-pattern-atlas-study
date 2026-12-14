class Solution {
    public long countSubarrays(int[] nums, long k) {
        int left = 0;
        long sum = 0, total = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum * ((long) right - left + 1) >= k) sum -= nums[left++];
            total += (long) right - left + 1;
        }
        return total;
    }
}
