package atlas.arrays.adapters.productmatrix;

import atlas.arrays.ExcludingProducts;

/** Ordinary-instance official entry. Requires the retained atlas.arrays helper. */
public class Solution {
  public int[][] constructProductMatrix(int[][] grid) {
    return ExcludingProducts.matrixModulo12345(grid);
  }
}
