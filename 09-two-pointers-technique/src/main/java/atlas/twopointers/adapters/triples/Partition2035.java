package atlas.twopointers.adapters.triples;

import java.util.Arrays;

public final class Partition2035 {
    public int minimumDifference(int[] nums) {
        int n = nums.length/2, total = 0;
        for (int x : nums) total += x;
        int[][] left = buckets(nums, 0, n), right = buckets(nums, n, n);
        long best = Long.MAX_VALUE;
        for (int used = 0; used <= n; used++) {
            int[] a = left[used], b = right[n-used];
            Arrays.sort(a);
            Arrays.sort(b);
            int low = 0, high = b.length-1;
            while (low < a.length && high >= 0) {
                long twiceChosen = 2L*(a[low]+b[high]);
                best = Math.min(best, Math.abs(twiceChosen-total));
                if (twiceChosen == total) return 0;
                if (twiceChosen < total) low++;
                else high--;
            }
        }
        return (int) best;
    }

    private int[][] buckets(int[] nums, int offset, int n) {
        int limit = 1 << n;
        int[] sizes = new int[n+1];
        for (int mask = 0; mask < limit; mask++) sizes[Integer.bitCount(mask)]++;
        int[][] out = new int[n+1][];
        for (int k = 0; k <= n; k++) out[k] = new int[sizes[k]];
        Arrays.fill(sizes, 0);
        int[] sums = new int[limit];
        for (int mask = 0; mask < limit; mask++) {
            if (mask != 0) {
                int bit = Integer.numberOfTrailingZeros(mask);
                sums[mask] = sums[mask & (mask-1)] + nums[offset+bit];
            }
            int count = Integer.bitCount(mask);
            out[count][sizes[count]++] = sums[mask];
        }
        return out;
    }
}
