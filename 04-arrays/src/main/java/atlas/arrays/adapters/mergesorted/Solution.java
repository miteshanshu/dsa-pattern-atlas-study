package atlas.arrays.adapters.mergesorted;

/** Ordinary-instance judge adapter. SortedArrayMerge is an explicit dependency. */
public class Solution {
  public void merge(int[] nums1, int m, int[] nums2, int n) {
    atlas.arrays.SortedArrayMerge.backward(nums1, m, nums2, n);
  }
}
