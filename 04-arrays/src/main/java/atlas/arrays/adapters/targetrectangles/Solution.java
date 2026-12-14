package atlas.arrays.adapters.targetrectangles;

import atlas.arrays.TargetRectangles;

/** LeetCode1074 ordinary instance interface. Official constraints fit an int. */
public class Solution {
  public int numSubmatrixSumTarget(int[][] matrix, int target) {
    return Math.toIntExact(TargetRectangles.count(matrix, target));
  }
}
