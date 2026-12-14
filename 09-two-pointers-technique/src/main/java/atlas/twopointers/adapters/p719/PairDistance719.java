package atlas.twopointers.adapters.p719;

import java.util.Arrays;

public final class PairDistance719 {
    public int smallestDistancePair(int[] nums, int k) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int low = 0, high = a[a.length - 1] - a[0];
        while (low < high) {
            int middle = low + (high - low) / 2;
            long count = 0;
            int left = 0;
            for (int right = 0; right < a.length; right++) {
                while ((long) a[right] - a[left] > middle) left++;
                count += right - left;
            }
            if (count >= k) high = middle;
            else low = middle + 1;
        }
        return low;
    }
}
