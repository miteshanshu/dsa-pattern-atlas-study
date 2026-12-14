package atlas.sorting.adapters.multiway88;

public class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int a = m - 1, b = n - 1, write = m + n - 1;
        while (b >= 0) {
            if (a >= 0 && nums1[a] > nums2[b]) nums1[write--] = nums1[a--];
            else nums1[write--] = nums2[b--];
        }
    }
}
