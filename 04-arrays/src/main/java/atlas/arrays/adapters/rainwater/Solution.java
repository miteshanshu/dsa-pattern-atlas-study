package atlas.arrays.adapters.rainwater;

/** Ordinary instance judge entry; include the linked core dependency. */
public class Solution {
  public int trap(int[] height) {
    return Math.toIntExact(atlas.arrays.RainWater.twoPointers(height).volume());
  }
}
