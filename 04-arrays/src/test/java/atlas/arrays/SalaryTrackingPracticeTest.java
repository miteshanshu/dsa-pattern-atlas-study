package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class SalaryTrackingPracticeTest {
  private static double oracle(int[] values) {
    int[] sorted = values.clone();
    Arrays.sort(sorted);
    BigInteger sum = BigInteger.ZERO;
    for (int i = 1; i + 1 < sorted.length; i++) sum = sum.add(BigInteger.valueOf(sorted[i]));
    return new BigDecimal(sum)
        .divide(BigDecimal.valueOf(sorted.length - 2), MathContext.DECIMAL128)
        .doubleValue();
  }

  private static void check(int[] values) {
    int[] original = values.clone();
    double expected = oracle(values);
    assertEquals(expected, SalaryTrackingPractice.averageWithThreePasses(values), 1e-6);
    assertArrayEquals(original, values);
    assertEquals(expected, SalaryTrackingPractice.average(values), 1e-6);
    assertArrayEquals(original, values);
  }

  @Test
  void allOfficialExamples() {
    assertEquals(2500.0, SalaryTrackingPractice.average(new int[] {4000, 3000, 1000, 2000}), 1e-5);
    assertEquals(2000.0, SalaryTrackingPractice.average(new int[] {1000, 2000, 3000}), 1e-5);
    check(new int[] {4000, 3000, 1000, 2000});
    check(new int[] {1000, 2000, 3000});
  }

  @Test
  void duplicateCourseValuesRemoveOnlyOneOccurrenceEach() {
    check(new int[] {2, 2, 10, 10, 6});
    check(new int[] {2, 2, 2, 10, 6});
    assertEquals(10.0 / 3.0, SalaryTrackingPractice.average(new int[] {2, 2, 2, 10, 6}), 1e-6);
    check(new int[] {7, 7, 7, 7});
  }

  @Test
  void divisionKeepsTheFraction() {
    check(new int[] {1, 2, 3, 9});
    assertEquals(2.5, SalaryTrackingPractice.average(new int[] {1, 2, 3, 9}));
  }

  @Test
  void maximumIntCourseSalariesNeedAWideSum() {
    int[] values = new int[1000];
    Arrays.fill(values, Integer.MAX_VALUE);
    check(values);
  }

  @Test
  void rejectsNullAndTooShortInputs() {
    assertThrows(NullPointerException.class, () -> SalaryTrackingPractice.average(null));
    assertThrows(
        NullPointerException.class, () -> SalaryTrackingPractice.averageWithThreePasses(null));
    for (int n = 0; n < 3; n++) {
      int[] values = new int[n];
      Arrays.fill(values, 1);
      assertThrows(IllegalArgumentException.class, () -> SalaryTrackingPractice.average(values));
      assertThrows(
          IllegalArgumentException.class,
          () -> SalaryTrackingPractice.averageWithThreePasses(values));
    }
  }

  @Test
  void invalidSalariesNeverChangeTheInput() {
    for (int bad : new int[] {0, -1, Integer.MIN_VALUE}) {
      for (int index = 0; index < 4; index++) {
        int[] values = {1, 2, 3, 4};
        values[index] = bad;
        int[] original = values.clone();
        assertThrows(IllegalArgumentException.class, () -> SalaryTrackingPractice.average(values));
        assertArrayEquals(original, values);
        assertThrows(
            IllegalArgumentException.class,
            () -> SalaryTrackingPractice.averageWithThreePasses(values));
        assertArrayEquals(original, values);
      }
    }
  }

  @Test
  void exhaustiveSmallPositiveArraysMatchSortedBigDecimalOracle() {
    for (int n = 3; n <= 7; n++) {
      int combinations = 1;
      for (int i = 0; i < n; i++) combinations *= 3;
      for (int code = 0; code < combinations; code++) {
        int[] values = new int[n];
        int cursor = code;
        for (int i = 0; i < n; i++) {
          values[i] = 1 + cursor % 3;
          cursor /= 3;
        }
        check(values);
      }
    }
  }

  @Test
  void seededLargePositiveCasesMatchBigDecimalOracle() {
    Random random = new Random(149120261122L);
    for (int trial = 0; trial < 4000; trial++) {
      int[] values = new int[3 + random.nextInt(70)];
      for (int i = 0; i < values.length; i++) values[i] = random.nextInt(Integer.MAX_VALUE) + 1;
      check(values);
    }
  }

  @Test
  void officialMaximumLengthAndRangeForEveryMethod() {
    int[] values = new int[100];
    for (int i = 0; i < values.length; i++) values[i] = 1000 + i * 9999;
    values[99] = 1000000;
    check(values);
    for (int i = 0; i < values.length / 2; i++) {
      int saved = values[i];
      values[i] = values[99 - i];
      values[99 - i] = saved;
    }
    check(values);
  }
}
