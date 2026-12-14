package atlas.kthtwo;

/** Kth Smallest Product of Two Sorted Arrays: count products at or below a candidate. */
public final class Q2040 {

    private Q2040() {
    }

    public static long kthSmallestProduct(int[] nums1, int[] nums2, long k) {
        long low = -10_000_000_000L;
        long high = 10_000_000_000L;
        while (low < high) {
            long mid = low + (high - low) / 2;
            if (countAtMost(nums1, nums2, mid) >= k) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    /** How many products of one value from each array are at or below a candidate. */
    static long countAtMost(int[] a, int[] b, long x) {
        long count = 0;
        for (int value : a) {
            count += countRow(b, value, x);
        }
        return count;
    }

    private static long countRow(int[] b, int value, long x) {
        if (value == 0) {
            return x >= 0 ? b.length : 0;
        }
        if (value > 0) {
            int low = 0;
            int high = b.length;
            while (low < high) {
                int mid = low + (high - low) / 2;
                if ((long) b[mid] * value <= x) {
                    low = mid + 1;
                } else {
                    high = mid;
                }
            }
            return low;
        }
        int low = 0;
        int high = b.length;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if ((long) b[mid] * value <= x) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return b.length - low;
    }
}
