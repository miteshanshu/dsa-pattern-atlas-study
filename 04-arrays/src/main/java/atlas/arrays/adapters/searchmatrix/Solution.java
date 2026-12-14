package atlas.arrays.adapters.searchmatrix;

/** Ordinary 74 interface. The statement guarantees a nonempty reading-order rectangle. */
public class Solution {
  public boolean searchMatrix(int[][] matrix, int target) {
    int columns = matrix[0].length;
    long low = 0, high = (long) matrix.length * columns;
    while (low < high) {
      long middle = low + (high - low) / 2;
      int value = matrix[(int) (middle / columns)][(int) (middle % columns)];
      if (value == target) return true;
      if (value < target) low = middle + 1;
      else high = middle;
    }
    return false;
  }
}
