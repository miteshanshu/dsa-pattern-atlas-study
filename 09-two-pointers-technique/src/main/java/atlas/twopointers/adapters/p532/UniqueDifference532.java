package atlas.twopointers.adapters.p532;

import java.util.Arrays;

public final class UniqueDifference532 {
    public int findPairs(int[] nums, int k) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int left = 0, right = 1, count = 0;
        while (right < a.length) {
            if (right <= left) {
                right = left + 1;
                continue;
            }
            long gap = (long) a[right] - a[left];
            if (gap < k) right++;
            else {
                if (gap == k) count++;
                int old = a[left];
                while (left < a.length && a[left] == old) left++;
            }
        }
        return count;
    }
}
