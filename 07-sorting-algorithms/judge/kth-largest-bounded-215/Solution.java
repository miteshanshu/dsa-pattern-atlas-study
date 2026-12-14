class Solution {
    public int findKthLargest(int[] nums, int k) {
        int[] frequency = new int[20001];
        for (int value : nums) frequency[value + 10000]++;
        for (int bucket = frequency.length - 1; bucket >= 0; bucket--) {
            k -= frequency[bucket];
            if (k <= 0) return bucket - 10000;
        }
        throw new IllegalArgumentException("rank outside input");
    }
}
