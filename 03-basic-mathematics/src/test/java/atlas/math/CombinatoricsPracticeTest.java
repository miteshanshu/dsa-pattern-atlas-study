package atlas.math;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.List;
import org.junit.jupiter.api.Test;

class CombinatoricsPracticeTest {
  @Test
  void pascalOfficialExamplesMatchBothApproaches() {
    List<List<Integer>> five =
        List.of(
            List.of(1),
            List.of(1, 1),
            List.of(1, 2, 1),
            List.of(1, 3, 3, 1),
            List.of(1, 4, 6, 4, 1));
    assertEquals(five, CombinatoricsPractice.pascalByAddition(5));
    assertEquals(five, CombinatoricsPractice.pascalByCombinations(5));
    assertEquals(List.of(List.of(1)), CombinatoricsPractice.pascalByAddition(1));
    assertEquals(List.of(List.of(1)), CombinatoricsPractice.pascalByCombinations(1));
  }

  @Test
  void allOfficialPascalSizesAgreeAndRespectRowsAndSums() {
    for (int n = 1; n <= 30; n++) {
      List<List<Integer>> rows = CombinatoricsPractice.pascalByAddition(n);
      assertEquals(rows, CombinatoricsPractice.pascalByCombinations(n));
      assertEquals(n, rows.size());
      for (int r = 0; r < n; r++) {
        assertEquals(r + 1, rows.get(r).size());
        long sum = 0;
        for (int c = 0; c <= r; c++) {
          int value = rows.get(r).get(c);
          sum += value;
          assertEquals(value, rows.get(r).get(r - c));
        }
        assertEquals(1L << r, sum);
      }
    }
  }

  @Test
  void pascalReturnsIndependentMutableRowsAndIndependentCalls() {
    List<List<Integer>> first = CombinatoricsPractice.pascalByAddition(5);
    List<List<Integer>> other = CombinatoricsPractice.pascalByAddition(5);
    first.get(0).set(0, 99);
    assertEquals(1, first.get(1).get(0));
    assertEquals(1, other.get(0).get(0));
    first.get(4).set(2, 99);
    assertEquals(6, other.get(4).get(2));
    List<List<Integer>> formula = CombinatoricsPractice.pascalByCombinations(5);
    formula.get(0).set(0, 99);
    assertEquals(1, formula.get(1).get(0));
  }

  @Test
  void pascalMaximumEntryFitsIntButNotEveryFutureRowWould() {
    List<Integer> last = CombinatoricsPractice.pascalByAddition(30).get(29);
    assertEquals(77558760, last.get(14));
    assertEquals(77558760, last.get(15));
  }

  @Test
  void invalidPascalRowCountsAreRejected() {
    for (int n : new int[] {Integer.MIN_VALUE, -1, 0, 31, Integer.MAX_VALUE}) {
      assertThrows(IllegalArgumentException.class, () -> CombinatoricsPractice.pascalByAddition(n));
      assertThrows(
          IllegalArgumentException.class, () -> CombinatoricsPractice.pascalByCombinations(n));
    }
  }

  @Test
  void uniquePathsOfficialExamplesMatchBothApproaches() {
    assertEquals(28, CombinatoricsPractice.uniquePathsByCombinations(3, 7));
    assertEquals(28, CombinatoricsPractice.uniquePathsByGrid(3, 7));
    assertEquals(3, CombinatoricsPractice.uniquePathsByCombinations(3, 2));
    assertEquals(3, CombinatoricsPractice.uniquePathsByGrid(3, 2));
  }

  @Test
  void oneCellAndSingleAxisPathsHaveOneConstruction() {
    for (int n = 1; n <= 100; n++) {
      assertEquals(1, CombinatoricsPractice.uniquePathsByGrid(1, n));
      assertEquals(1, CombinatoricsPractice.uniquePathsByCombinations(n, 1));
      assertEquals(1, CombinatoricsPractice.uniquePathsByCombinations(1, n));
      assertEquals(1, CombinatoricsPractice.uniquePathsByGrid(n, 1));
    }
  }

  @Test
  void everyBoundedGridShapeChecksIndependentAdditiveOracleAndOverflowPolicy() {
    BigInteger[][] ways = new BigInteger[100][100];
    for (int r = 0; r < 100; r++)
      for (int c = 0; c < 100; c++) {
        ways[r][c] = (r == 0 || c == 0) ? BigInteger.ONE : ways[r - 1][c].add(ways[r][c - 1]);
        int m = r + 1, n = c + 1;
        if (ways[r][c].bitLength() <= 31) {
          int expected = ways[r][c].intValueExact();
          assertEquals(expected, CombinatoricsPractice.uniquePathsByCombinations(m, n));
          assertEquals(expected, CombinatoricsPractice.uniquePathsByGrid(m, n));
          assertEquals(expected, CombinatoricsPractice.uniquePathsByCombinations(n, m));
        } else {
          assertThrows(
              ArithmeticException.class,
              () -> CombinatoricsPractice.uniquePathsByCombinations(m, n));
          assertThrows(
              ArithmeticException.class, () -> CombinatoricsPractice.uniquePathsByGrid(m, n));
        }
      }
  }

  @Test
  void gridDimensionsDoNotAloneGuaranteeAnIntResult() {
    assertThrows(
        ArithmeticException.class, () -> CombinatoricsPractice.uniquePathsByCombinations(100, 100));
    assertThrows(
        ArithmeticException.class, () -> CombinatoricsPractice.uniquePathsByGrid(100, 100));
    assertEquals(100, CombinatoricsPractice.uniquePathsByCombinations(2, 100));
    assertEquals(100, CombinatoricsPractice.uniquePathsByGrid(100, 2));
  }

  @Test
  void invalidGridDimensionsFailBeforeAllocation() {
    for (int[] pair :
        new int[][] {{0, 1}, {1, 0}, {-1, 1}, {1, 101}, {101, 1}, {Integer.MAX_VALUE, 1}}) {
      int m = pair[0], n = pair[1];
      assertThrows(
          IllegalArgumentException.class,
          () -> CombinatoricsPractice.uniquePathsByCombinations(m, n));
      assertThrows(
          IllegalArgumentException.class, () -> CombinatoricsPractice.uniquePathsByGrid(m, n));
    }
  }
}
