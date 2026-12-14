package atlas.xorequalsk;

/** Standalone solution: for each query, the k below 2^maximumBit that maximizes the running XOR, removed from the end by the self-inverse. */
public final class MaxXorQueries {
    public int[] getMaximumXor(int[] nums, int maximumBit) {
        int mask = (1 << maximumBit) - 1;
        int total = 0;
        for (int v : nums) total ^= v;
        int[] answer = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            answer[i] = total ^ mask;
            total ^= nums[nums.length - 1 - i];
        }
        return answer;
    }
}
