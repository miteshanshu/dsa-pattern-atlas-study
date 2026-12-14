package atlas.arrays.adapters.threesumclosest;

import atlas.arrays.ThreeSums;

public class Solution {
  public int threeSumClosest(int[] nums, int target) {
    return Math.toIntExact(ThreeSums.closestBySortingAndPointers(nums, target));
  }
}
