package atlas.arrays.spiralgenerate;

import atlas.arrays.SpiralLayouts;

/** Ordinary instance judge adapter for current problem59. */
public class Solution {
  public int[][] generateMatrix(int n) {
    if (n < 1 || n > 20) throw new IllegalArgumentException("n must be in 1..20");
    return SpiralLayouts.numbered(n, n);
  }
}
