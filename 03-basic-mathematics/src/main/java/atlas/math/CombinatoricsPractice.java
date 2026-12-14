package atlas.math;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Official problem bounds are checked; path counts outside int range fail explicitly. */
public final class CombinatoricsPractice {
  private CombinatoricsPractice() {}

  public static List<List<Integer>> pascalByCombinations(int numRows) {
    requireRows(numRows);
    List<List<Integer>> result = new ArrayList<>();
    for (int r = 0; r < numRows; r++) {
      List<Integer> row = new ArrayList<>();
      for (int c = 0; c <= r; c++) row.add(CombinatoricsCounts.combinations(r, c).intValueExact());
      result.add(row);
    }
    return result;
  }

  public static List<List<Integer>> pascalByAddition(int numRows) {
    requireRows(numRows);
    List<List<Integer>> result = new ArrayList<>();
    for (int r = 0; r < numRows; r++) {
      List<Integer> row = new ArrayList<>();
      row.add(1);
      for (int c = 1; c < r; c++) {
        List<Integer> previous = result.get(r - 1);
        row.add(Math.addExact(previous.get(c - 1), previous.get(c)));
      }
      if (r > 0) row.add(1);
      result.add(row);
    }
    return result;
  }

  public static int uniquePathsByCombinations(int m, int n) {
    requireGrid(m, n);
    return CombinatoricsCounts.combinations(m + n - 2, m - 1).intValueExact();
  }

  public static int uniquePathsByGrid(int m, int n) {
    requireGrid(m, n);
    int width = Math.min(m, n), height = Math.max(m, n);
    BigInteger[] ways = new BigInteger[width];
    Arrays.fill(ways, BigInteger.ONE);
    for (int r = 1; r < height; r++) {
      for (int c = 1; c < width; c++) ways[c] = ways[c].add(ways[c - 1]);
    }
    return ways[width - 1].intValueExact();
  }

  private static void requireRows(int numRows) {
    if (numRows < 1 || numRows > 30)
      throw new IllegalArgumentException("rows must be from 1 through 30");
  }

  private static void requireGrid(int m, int n) {
    if (m < 1 || m > 100 || n < 1 || n > 100) {
      throw new IllegalArgumentException("grid dimensions must be from 1 through 100");
    }
  }
}
