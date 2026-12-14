class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int left = m - 1, right = n - 1, out = m + n - 1;
        while (right >= 0) {
            if (left >= 0 && nums1[left] > nums2[right]) {
                nums1[out--] = nums1[left--];
            } else {
                nums1[out--] = nums2[right--];
            }
        }
    }
}
