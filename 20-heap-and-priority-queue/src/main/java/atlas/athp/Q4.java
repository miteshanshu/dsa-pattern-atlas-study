package atlas.athp;

/** LeetCode 4. Median of Two Sorted Arrays. */
public final class Q4 {

    private Q4() {
    }

    /**
     * The median of two sorted arrays, found by walking their fronts.
     *
     * <p>The median is the middle value of the merged order, so the merge only has to reach that
     * place: two cursors walk the fronts of the arrays, the smaller front is taken, and the two
     * values around the middle are kept rather than the whole merged array. An even total takes the
     * mean of the two middle values.</p>
     */
    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int total = nums1.length + nums2.length;
        int wanted = total / 2;
        int i = 0;
        int j = 0;
        int previous = 0;
        int current = 0;
        for (int taken = 0; taken <= wanted; taken++) {
            previous = current;
            if (i < nums1.length && (j >= nums2.length || nums1[i] <= nums2[j])) {
                current = nums1[i++];
            } else {
                current = nums2[j++];
            }
        }
        if (total % 2 == 1) {
            return current;
        }
        return (previous + current) / 2.0;
    }
}
