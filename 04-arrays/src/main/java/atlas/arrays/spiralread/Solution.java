package atlas.arrays.spiralread;

import atlas.arrays.GridWalks;
import java.util.ArrayList;
import java.util.List;

/** Ordinary instance judge adapter for current problem54. */
public class Solution {
  public List<Integer> spiralOrder(int[][] matrix) {
    List<Integer> result = new ArrayList<>();
    for (int value : GridWalks.boundarySpiral(matrix)) result.add(value);
    return result;
  }
}
