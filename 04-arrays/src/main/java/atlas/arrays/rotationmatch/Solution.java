package atlas.arrays.rotationmatch;

import atlas.arrays.RotationalEquality;

/** Ordinary official 1886 instance signature. Standalone submission needs helpers. */
public class Solution {
  public boolean findRotation(int[][] mat, int[][] target) {
    return RotationalEquality.matches(mat, target);
  }
}
