package atlas.arrays.adapters.maxproduct;

/** Ordinary-instance adapter for the verified official signature. */
public class Solution {
  public int maxProduct(int[] nums) {
    return Math.toIntExact(atlas.arrays.ProductSegments.maximumCheckedLong(nums));
  }
}
