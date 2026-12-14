package atlas.arrays.adapters.parityregions;

import atlas.arrays.ThreeRegionPartition;

/** Ordinary-instance adapter. Compile with the linked atlas helper. */
public class Solution {
  public int[] sortArrayByParity(int[] nums) {
    return ThreeRegionPartition.evensFirst(nums);
  }
}
