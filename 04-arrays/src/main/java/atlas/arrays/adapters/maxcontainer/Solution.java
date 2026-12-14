package atlas.arrays.adapters.maxcontainer;

import atlas.arrays.WaterContainers;

/** Ordinary instance signature for the bounded official problem 11 contract. */
public class Solution {
  public int maxArea(int[] height) {
    return Math.toIntExact(WaterContainers.twoPointers(height).area());
  }
}
