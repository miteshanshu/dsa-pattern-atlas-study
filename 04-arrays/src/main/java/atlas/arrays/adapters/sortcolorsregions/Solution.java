package atlas.arrays.adapters.sortcolorsregions;

import atlas.arrays.ThreeRegionPartition;

/** Ordinary-instance adapter. Compile with the linked atlas helper. */
public class Solution {
  public void sortColors(int[] nums) {
    ThreeRegionPartition.sortColorsPromised(nums);
  }
}
