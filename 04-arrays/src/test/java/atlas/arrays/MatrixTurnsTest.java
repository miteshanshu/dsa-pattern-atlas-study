package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class MatrixTurnsTest {
  private static int[][] copy(int[][] input) {
    return Arrays.stream(input).map(row -> row == null ? null : row.clone()).toArray(int[][]::new);
  }

  /** Independent destination-first oracle: read one old column bottom to top. */
  private static int[][] oracle(int[][] input) {
    int rows = input.length, columns = rows == 0 ? 0 : input[0].length;
    int[][] answer = new int[columns][rows];
    for (int outRow = 0; outRow < columns; outRow++) {
      for (int outColumn = 0; outColumn < rows; outColumn++) {
        answer[outRow][outColumn] = input[rows - 1 - outColumn][outRow];
      }
    }
    return answer;
  }

  private static void same(int[][] expected, int[][] actual) {
    assertEquals(expected.length, actual.length);
    for (int row = 0; row < expected.length; row++) assertArrayEquals(expected[row], actual[row]);
  }

  private static void both(int[][] input) {
    int[][] expected = oracle(input), a = copy(input), b = copy(input);
    int[][] aRows = a.clone(), bRows = b.clone();
    MatrixTurns.transposeReverseClockwise(a);
    MatrixTurns.layersClockwise(b);
    same(expected, a);
    same(expected, b);
    for (int row = 0; row < input.length; row++) {
      assertSame(aRows[row], a[row]);
      assertSame(bRows[row], b[row]);
    }
  }

  @Test
  void allBinarySquaresThroughThreeMatchDestinationOracle() {
    for (int n = 0; n <= 3; n++) {
      for (int mask = 0; mask < (1 << (n * n)); mask++) {
        int[][] input = new int[n][n];
        for (int r = 0; r < n; r++)
          for (int c = 0; c < n; c++) input[r][c] = (mask >>> (r * n + c)) & 1;
        both(input);
      }
    }
  }

  @Test
  void seededFullIntSquaresOddEvenAndExtremes() {
    Random random = new Random(42848);
    for (int test = 0; test < 1200; test++) {
      int n = random.nextInt(31);
      int[][] input = new int[n][n];
      for (int[] row : input) for (int c = 0; c < n; c++) row[c] = random.nextInt();
      both(input);
    }
    both(new int[][] {{Integer.MIN_VALUE, Integer.MAX_VALUE}, {0, -1}});
  }

  @Test
  void fourTurnsRestoreAndSingleTurnKeepsOddCenter() {
    for (int n = 0; n < 26; n++) {
      int[][] input = new int[n][n];
      for (int r = 0; r < n; r++) for (int c = 0; c < n; c++) input[r][c] = r * n + c;
      int[][] a = copy(input), b = copy(input);
      for (int turn = 0; turn < 4; turn++) {
        MatrixTurns.layersClockwise(a);
        MatrixTurns.transposeReverseClockwise(b);
      }
      same(input, a);
      same(input, b);
      if (n % 2 == 1) {
        MatrixTurns.layersClockwise(a);
        assertEquals(input[n / 2][n / 2], a[n / 2][n / 2]);
      }
    }
  }

  @Test
  void allInvalidInPlaceShapesRejectBeforeAnyWrite() {
    for (int method = 0; method < 2; method++) {
      final int choice = method;
      assertThrows(NullPointerException.class, () -> turn(null, choice));
      for (int[][] bad :
          new int[][][] {{{1, 2}, {3}}, {{1, 2}, null}, {{1, 2, 3}, {4, 5, 6}}, {{}, {}}}) {
        int[][] before = copy(bad);
        assertThrows(RuntimeException.class, () -> turn(bad, choice));
        same(before, bad);
      }
      int[] shared = {1, 2, 3};
      int[][] aliased = {shared, new int[] {4, 5, 6}, shared};
      int[][] before = copy(aliased);
      assertThrows(IllegalArgumentException.class, () -> turn(aliased, choice));
      same(before, aliased);
      assertSame(aliased[0], aliased[2]);
    }
  }

  private static void turn(int[][] matrix, int method) {
    if (method == 0) MatrixTurns.layersClockwise(matrix);
    else MatrixTurns.transposeReverseClockwise(matrix);
  }

  @Test
  void rectangularCopyOwnershipAndZeroAreaRepresentation() {
    for (int rows = 0; rows <= 20; rows++)
      for (int cols = 0; cols <= 20; cols++) {
        int[][] input = new int[rows][cols];
        for (int r = 0; r < rows; r++) for (int c = 0; c < cols; c++) input[r][c] = r * 100 + c;
        int[][] before = copy(input), answer = MatrixTurns.clockwiseCopy(input);
        same(oracle(input), answer);
        same(before, input);
        assertNotSame(input, answer);
        for (int i = 0; i < answer.length; i++) {
          for (int[] row : input) assertNotSame(row, answer[i]);
          for (int j = 0; j < i; j++) assertNotSame(answer[i], answer[j]);
        }
      }
    assertEquals(0, MatrixTurns.clockwiseCopy(new int[3][0]).length);
    int[] shared = {1, 2};
    same(new int[][] {{1, 1}, {2, 2}}, MatrixTurns.clockwiseCopy(new int[][] {shared, shared}));
  }

  @Test
  void signedTurnsIncludeMinValueAndAlwaysReturnFreshSquare() {
    int[][] input = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
    for (int count :
        new int[] {
          Integer.MIN_VALUE, -101, -4, -3, -2, -1, 0, 1, 2, 3, 4, 101, Integer.MAX_VALUE
        }) {
      int[][] expected = copy(input);
      int normalized = (int) (((long) count % 4 + 4) % 4);
      for (int k = 0; k < normalized; k++) expected = oracle(expected);
      int[][] actual = MatrixTurns.turnedCopy(input, count);
      same(expected, actual);
      assertNotSame(input, actual);
      for (int[] row : actual) for (int[] original : input) assertNotSame(row, original);
    }
    same(new int[][] {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}, input);
  }

  @Test
  void official48ExamplesPassBothAlgorithmsAndInstanceAdapter() {
    int[][] first = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
    both(first);
    new atlas.arrays.rotatesquare.Solution().rotate(first);
    same(new int[][] {{7, 4, 1}, {8, 5, 2}, {9, 6, 3}}, first);
    int[][] second = {{5, 1, 9, 11}, {2, 4, 8, 10}, {13, 3, 6, 7}, {15, 14, 12, 16}};
    both(second);
    new atlas.arrays.rotatesquare.Solution().rotate(second);
    same(new int[][] {{15, 13, 2, 5}, {14, 3, 4, 1}, {12, 6, 8, 9}, {16, 7, 10, 11}}, second);
  }

  @Test
  void allSmallBinaryPairsMatchRepeatedFreshRotationOracle() {
    for (int a = 0; a < 16; a++)
      for (int b = 0; b < 16; b++) {
        int[][] left = {{a & 1, (a >>> 1) & 1}, {(a >>> 2) & 1, (a >>> 3) & 1}};
        int[][] right = {{b & 1, (b >>> 1) & 1}, {(b >>> 2) & 1, (b >>> 3) & 1}};
        boolean expected = false;
        int[][] current = copy(left);
        for (int k = 0; k < 4; k++) {
          expected |= Arrays.deepEquals(current, right);
          current = oracle(current);
        }
        assertEquals(expected, RotationalEquality.matches(left, right));
      }
  }

  @Test
  void seededRotationEqualityIsReadOnlyAndAcceptsEveryOrientation() {
    Random random = new Random(188648);
    for (int test = 0; test < 600; test++) {
      int n = random.nextInt(15);
      int[][] left = new int[n][n];
      for (int[] row : left) for (int c = 0; c < n; c++) row[c] = random.nextInt();
      int[][] before = copy(left), current = copy(left);
      for (int k = 0; k < 4; k++) {
        int[][] targetBefore = copy(current);
        assertTrue(RotationalEquality.matches(left, current));
        same(before, left);
        same(targetBefore, current);
        current = oracle(current);
      }
      if (n > 0) {
        int[][] changed = copy(left);
        changed[0][0] ^= 1;
        assertFalse(RotationalEquality.matches(left, changed));
      }
    }
    assertFalse(
        RotationalEquality.matches(new int[][] {{1, 2}, {3, 4}}, new int[][] {{1, 2}, {4, 3}}));
    assertFalse(RotationalEquality.matches(new int[0][0], new int[1][1]));
  }

  @Test
  void official1886ExamplesAndOrdinaryInstanceSignature() {
    var solution = new atlas.arrays.rotationmatch.Solution();
    assertTrue(solution.findRotation(new int[][] {{0, 1}, {1, 0}}, new int[][] {{1, 0}, {0, 1}}));
    assertFalse(solution.findRotation(new int[][] {{0, 1}, {1, 1}}, new int[][] {{1, 0}, {0, 1}}));
    assertTrue(
        solution.findRotation(
            new int[][] {{0, 0, 0}, {0, 1, 0}, {1, 1, 1}},
            new int[][] {{1, 1, 1}, {0, 1, 0}, {0, 0, 0}}));
  }

  @Test
  void readOnlyMethodsValidateAllRowsAndPermitAliasedInputRows() {
    assertThrows(NullPointerException.class, () -> MatrixTurns.clockwiseCopy(null));
    assertThrows(
        NullPointerException.class, () -> MatrixTurns.clockwiseCopy(new int[][] {{1}, null}));
    assertThrows(
        IllegalArgumentException.class, () -> MatrixTurns.clockwiseCopy(new int[][] {{1}, {2, 3}}));
    assertThrows(
        IllegalArgumentException.class, () -> MatrixTurns.turnedCopy(new int[][] {{1, 2}}, 0));
    assertThrows(NullPointerException.class, () -> RotationalEquality.matches(new int[0][0], null));
    assertThrows(
        IllegalArgumentException.class,
        () -> RotationalEquality.matches(new int[1][1], new int[][] {{1, 2}}));
    int[] shared = {7, 7};
    int[][] alias = {shared, shared};
    assertTrue(RotationalEquality.matches(alias, alias));
    same(new int[][] {{7, 7}, {7, 7}}, MatrixTurns.turnedCopy(alias, 1));
  }
}
