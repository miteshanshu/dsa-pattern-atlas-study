package atlas.arrays.spiralexpand;

import atlas.arrays.ExpandingSpiral;

/** Ordinary instance judge adapter for current problem885. */
public class Solution {
  public int[][] spiralMatrixIII(int rows, int cols, int rStart, int cStart) {
    return ExpandingSpiral.coordinates(rows, cols, rStart, cStart);
  }
}
