package atlas.arrays.rotatesquare;

import atlas.arrays.MatrixTurns;

/** Ordinary official 48 instance signature. Standalone submission needs its helper. */
public class Solution {
  public void rotate(int[][] matrix) {
    MatrixTurns.transposeReverseClockwise(matrix);
  }
}
