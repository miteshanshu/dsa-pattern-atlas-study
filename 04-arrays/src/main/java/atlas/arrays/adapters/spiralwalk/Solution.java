package atlas.arrays.adapters.spiralwalk;

/** Ordinary-instance adapter for the verified official signature. */
public class Solution {
  public java.util.List<Integer> spiralOrder(int[][] matrix) {
    return java.util.Arrays.stream(atlas.arrays.GridWalks.boundarySpiral(matrix)).boxed().toList();
  }
}
