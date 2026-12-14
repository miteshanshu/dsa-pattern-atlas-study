package atlas.twopointers.adapters.sortedpair;

import java.util.Arrays;
import java.util.List;

public final class CountBelow2824 {
    public int countPairs(List<Integer> nums, int target) {
        int[] sorted = new int[nums.size()];
        int used = 0;
        for (int value : nums) sorted[used++] = value;
        Arrays.sort(sorted);
        int left = 0, right = sorted.length - 1, count = 0;
        while (left < right) {
            long sum = (long) sorted[left] + sorted[right];
            if (sum < target) {
                count += right - left;
                left++;
            } else right--;
        }
        return count;
    }
}
