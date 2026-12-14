package atlas.twopointers.adapters.sortedpair;

import java.util.Arrays;

public final class ClosestSubsequence1755 {
    public int minAbsDifference(int[] nums, int goal) {
        int middle = nums.length / 2;
        long[] leftSums = sums(nums, 0, middle);
        long[] rightSums = sums(nums, middle, nums.length);
        Arrays.sort(leftSums);
        Arrays.sort(rightSums);
        int left = 0, right = rightSums.length - 1;
        long best = Math.abs((long) goal);
        while (left < leftSums.length && right >= 0) {
            long sum = leftSums[left] + rightSums[right];
            best = Math.min(best, Math.abs(sum - goal));
            if (sum == goal) return 0;
            if (sum < goal) left++;
            else right--;
        }
        return Math.toIntExact(best);
    }

    private long[] sums(int[] nums, int start, int end) {
        long[] result = new long[1 << (end - start)];
        int used = 1;
        for (int i = start; i < end; i++) {
            for (int j = 0; j < used; j++) result[used + j] = result[j] + nums[i];
            used *= 2;
        }
        return result;
    }
}
