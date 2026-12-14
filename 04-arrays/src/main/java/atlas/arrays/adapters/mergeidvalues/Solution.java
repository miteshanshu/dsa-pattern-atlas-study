package atlas.arrays.adapters.mergeidvalues;

/** Ordinary-instance judge adapter. IdValueMerge is an explicit dependency. */
public class Solution {
  public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
    return atlas.arrays.IdValueMerge.combine(nums1, nums2);
  }
}
