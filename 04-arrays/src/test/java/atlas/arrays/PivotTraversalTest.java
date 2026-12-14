package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PivotTraversalTest {
  @Test
  void allOfficialExamplesReturnTheirLeftmostAnswer() {
    check(new int[] {1, 7, 3, 6, 5, 6}, 3);
    check(new int[] {1, 2, 3}, -1);
    check(new int[] {2, 1, -1}, 0);
  }

  @Test
  void emptyAndSingletonCourseInputsAreExplicit() {
    check(new int[0], -1);
    check(new int[] {8}, 0);
    check(new int[] {Integer.MIN_VALUE}, 0);
  }

  @Test
  void multiplePivotsReturnTheFirst() {
    check(new int[] {0, 0, 0}, 0);
    check(new int[] {1, -1, 0, 0}, 2);
  }

  @Test
  void bothArrayEdgesCanBeTheAnswer() {
    check(new int[] {2, 1, -1}, 0);
    check(new int[] {1, -1, 2}, 2);
  }

  @Test
  void negativeValuesDoNotNeedAnOrderingAssumption() {
    check(new int[] {2, -5, 3, 0}, 3);
    check(new int[] {-1, -1, -1, -1, -1}, 2);
  }

  @Test
  void wideTotalsDoNotWrapToFalseEquality() {
    check(
        new int[] {Integer.MAX_VALUE, Integer.MAX_VALUE, 0, Integer.MAX_VALUE, Integer.MAX_VALUE},
        2);
    check(
        new int[] {Integer.MIN_VALUE, Integer.MIN_VALUE, 7, Integer.MIN_VALUE, Integer.MIN_VALUE},
        2);
    check(new int[] {Integer.MAX_VALUE, 1, Integer.MIN_VALUE}, -1);
  }

  @Test
  void maximumOfficialLengthAndMagnitudeWork() {
    int[] values = new int[10000];
    Arrays.fill(values, 1000);
    int[] before = values.clone();
    assertEquals(-1, ArrayTraversalPatterns.pivotWithTotal(values));
    assertArrayEquals(before, values);
    values[9999] = -1000;
    assertEquals(exactOracle(values), ArrayTraversalPatterns.pivotWithTotal(values));
  }

  @Test
  void seededBothMethodsMatchAnIndependentBigIntegerOracle() {
    Random random = new Random(7240401);
    for (int trial = 0; trial < 6000; trial++) {
      int[] values = new int[random.nextInt(49)];
      for (int i = 0; i < values.length; i++)
        values[i] = trial % 2 == 0 ? random.nextInt(21) - 10 : random.nextInt();
      check(values, exactOracle(values));
    }
  }

  @Test
  void nullIsNotAnEmptyArray() {
    assertThrows(NullPointerException.class, () -> ArrayTraversalPatterns.pivotByRescan(null));
    assertThrows(NullPointerException.class, () -> ArrayTraversalPatterns.pivotWithTotal(null));
  }

  private static int exactOracle(int[] values) {
    BigInteger[] prefix = new BigInteger[values.length + 1];
    prefix[0] = BigInteger.ZERO;
    for (int i = 0; i < values.length; i++)
      prefix[i + 1] = prefix[i].add(BigInteger.valueOf(values[i]));
    for (int i = 0; i < values.length; i++)
      if (prefix[i].equals(prefix[values.length].subtract(prefix[i + 1]))) return i;
    return -1;
  }

  private static void check(int[] values, int expected) {
    int[] before = values.clone();
    assertEquals(expected, ArrayTraversalPatterns.pivotByRescan(values));
    assertEquals(expected, ArrayTraversalPatterns.pivotWithTotal(values));
    assertArrayEquals(before, values);
  }
}
