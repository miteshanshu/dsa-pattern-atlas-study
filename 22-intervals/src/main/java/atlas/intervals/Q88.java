package atlas.intervals;

/** LeetCode 88 Merge Sorted Array: fill from the back so the two pointers never overwrite a value still to be read. */
public final class Q88 {

    private Q88() {
    }

    /** Merges nums2 into the first m places of nums1, which has room for all of it. */
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int write = m + n - 1;
        int left = m - 1;
        int right = n - 1;
        while (right >= 0) {
            if (left >= 0 && nums1[left] > nums2[right]) {
                nums1[write--] = nums1[left--];
            } else {
                nums1[write--] = nums2[right--];
            }
        }
    }
}
