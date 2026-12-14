package atlas.arrays.adapters.foursumcount;

import atlas.arrays.FourSums;

/** Retained ordinary-instance adapter. Requires FourSums on the classpath. */
public class Solution {
  public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
    return Math.toIntExact(FourSums.countAcrossFourArrays(nums1, nums2, nums3, nums4, 0));
  }
}
