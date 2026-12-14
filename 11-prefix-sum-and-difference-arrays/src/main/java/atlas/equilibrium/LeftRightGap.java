package atlas.equilibrium;

/** Standalone solution: the total once, then the right sum of each index is the total minus the left sum minus the value. */
public final class LeftRightGap {
    public int[] differences(int[] nums) {
        int total = 0;
        for (int v : nums) total += v;
        int[] answer = new int[nums.length];
        int left = 0;
        for (int i = 0; i < nums.length; i++) {
            int right = total - left - nums[i];
            answer[i] = Math.abs(left - right);
            left += nums[i];
        }
        return answer;
    }
}
