package atlas.twopointers.adapters.magnitudes;

import java.util.Arrays;

public class PairDistanceSolution {
    public int smallestDistancePair(int[] nums, int k) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int low = 0, high = sorted[sorted.length - 1] - sorted[0];
        while (low < high) {
            int middle = low + (high - low) / 2;
            long count = 0;
            int left = 0;
            for (int right = 0; right < sorted.length; right++) {
                while (sorted[right] - sorted[left] > middle) left++;
                count += right - left;
            }
            if (count >= k) high = middle;
            else low = middle + 1;
        }
        return low;
    }
}
