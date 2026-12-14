package atlas.twopointers.adapters.p2006;

import java.util.Arrays;

public final class CountDifference2006 {
    public int countKDifference(int[] nums, int k) {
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
            else if (gap > k) left++;
            else {
                int lEnd = left + 1, rEnd = right + 1;
                while (lEnd < a.length && a[lEnd] == a[left]) lEnd++;
                while (rEnd < a.length && a[rEnd] == a[right]) rEnd++;
                count += (lEnd - left) * (rEnd - right);
                left = lEnd;
                right = rEnd;
            }
        }
        return count;
    }
}
