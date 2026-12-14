package atlas.math;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import org.junit.jupiter.api.Test;

class NumberTheoryPracticeTest {
  @Test
  void primeSetBitsOfficialExamples() {
    assertEquals(4, NumberTheoryPractice.countPrimeSetBits(6, 10));
    assertEquals(5, NumberTheoryPractice.countPrimeSetBits(10, 15));
  }

  @Test
  void primeSetBitsChecksThePopulationNotTheOriginalNumber() {
    assertEquals(0, NumberTheoryPractice.countPrimeSetBits(2, 2));
    assertEquals(1, NumberTheoryPractice.countPrimeSetBits(6, 6));
    assertEquals(0, NumberTheoryPractice.countPrimeSetBits(15, 15));
  }

  @Test
  void primeSetBitsBoundariesAndLargestSpan() {
    assertEquals(primeBitsOracle(1, 1), NumberTheoryPractice.countPrimeSetBits(1, 1));
    assertEquals(primeBitsOracle(1, 10_001), NumberTheoryPractice.countPrimeSetBits(1, 10_001));
    assertEquals(
        primeBitsOracle(990_000, 1_000_000),
        NumberTheoryPractice.countPrimeSetBits(990_000, 1_000_000));
  }

  @Test
  void primeSetBitsSeededStringAndDivisorCountOracle() {
    Random random = new Random(762);
    for (int trial = 0; trial < 300; trial++) {
      int left = 1 + random.nextInt(999_900);
      int right = Math.min(1_000_000, left + random.nextInt(100));
      assertEquals(
          primeBitsOracle(left, right), NumberTheoryPractice.countPrimeSetBits(left, right));
    }
  }

  @Test
  void primeSetBitsRejectsOutsidePublishedDomain() {
    assertThrows(
        IllegalArgumentException.class, () -> NumberTheoryPractice.countPrimeSetBits(0, 1));
    assertThrows(
        IllegalArgumentException.class, () -> NumberTheoryPractice.countPrimeSetBits(3, 2));
    assertThrows(
        IllegalArgumentException.class, () -> NumberTheoryPractice.countPrimeSetBits(1, 10_002));
    assertThrows(
        IllegalArgumentException.class,
        () -> NumberTheoryPractice.countPrimeSetBits(1_000_000, 1_000_001));
    assertThrows(
        IllegalArgumentException.class,
        () -> NumberTheoryPractice.countPrimeSetBits(Integer.MAX_VALUE, Integer.MIN_VALUE));
  }

  @Test
  void perfectNumbersKnownExamples() {
    for (int value : new int[] {6, 28, 496, 8128, 33_550_336})
      assertTrue(NumberTheoryPractice.checkPerfectNumber(value), "value=" + value);
    for (int value : new int[] {1, 2, 12, 16, 25, 36, 49, Integer.MAX_VALUE})
      assertFalse(NumberTheoryPractice.checkPerfectNumber(value), "value=" + value);
  }

  @Test
  void perfectNumbersExhaustiveProperDivisorOracle() {
    for (int value = 1; value <= 2500; value++) {
      long sum = 0;
      for (int divisor = 1; divisor < value; divisor++) if (value % divisor == 0) sum += divisor;
      assertEquals(sum == value, NumberTheoryPractice.checkPerfectNumber(value), "value=" + value);
    }
  }

  @Test
  void perfectNumberSumExceedsIntWithoutWrapping() {
    int value = 2_147_483_640;
    assertTrue(
        properDivisorSumByFactorization(value).compareTo(BigInteger.valueOf(Integer.MAX_VALUE))
            > 0);
    assertFalse(NumberTheoryPractice.checkPerfectNumber(value));
  }

  @Test
  void perfectNumbersRejectNonpositiveInputs() {
    assertThrows(IllegalArgumentException.class, () -> NumberTheoryPractice.checkPerfectNumber(0));
    assertThrows(IllegalArgumentException.class, () -> NumberTheoryPractice.checkPerfectNumber(-6));
  }

  @Test
  void commonFactorsOfficialExamplesAndCoprimes() {
    assertEquals(4, NumberTheoryPractice.commonFactors(12, 6));
    assertEquals(2, NumberTheoryPractice.commonFactors(25, 30));
    assertEquals(1, NumberTheoryPractice.commonFactors(17, 19));
    assertEquals(1, NumberTheoryPractice.commonFactors(1, Integer.MAX_VALUE));
  }

  @Test
  void commonFactorsExhaustiveDirectIntersectionOracle() {
    for (int first = 1; first <= 80; first++) {
      for (int second = 1; second <= 80; second++) {
        int expected = 0;
        for (int divisor = 1; divisor <= Math.min(first, second); divisor++)
          if (first % divisor == 0 && second % divisor == 0) expected++;
        assertEquals(expected, NumberTheoryPractice.commonFactors(first, second));
      }
    }
  }

  @Test
  void commonFactorsSquaresHaveOneUnpairedMiddle() {
    assertEquals(9, NumberTheoryPractice.commonFactors(36, 36));
    assertEquals(3, NumberTheoryPractice.commonFactors(49, 49));
    assertEquals(2, NumberTheoryPractice.commonFactors(Integer.MAX_VALUE, Integer.MAX_VALUE));
  }

  @Test
  void commonFactorsRejectNonpositiveInputs() {
    assertThrows(IllegalArgumentException.class, () -> NumberTheoryPractice.commonFactors(0, 3));
    assertThrows(IllegalArgumentException.class, () -> NumberTheoryPractice.commonFactors(3, -3));
    assertThrows(
        IllegalArgumentException.class,
        () -> NumberTheoryPractice.commonFactors(Integer.MIN_VALUE, 3));
  }

  @Test
  void smallestEvenMultipleOfficialExamples() {
    assertEquals(10, NumberTheoryPractice.smallestEvenMultiple(5));
    assertEquals(6, NumberTheoryPractice.smallestEvenMultiple(6));
    assertEquals(2, NumberTheoryPractice.smallestEvenMultiple(1));
  }

  @Test
  void smallestEvenMultipleExhaustivePublishedDomain() {
    for (int value = 1; value <= 150; value++) {
      int expected = value;
      while (expected % 2 != 0) expected += value;
      assertEquals(expected, NumberTheoryPractice.smallestEvenMultiple(value));
    }
  }

  @Test
  void smallestEvenMultipleCheckedIntBoundary() {
    assertEquals(2_147_483_646, NumberTheoryPractice.smallestEvenMultiple(2_147_483_646));
    assertEquals(2_147_483_646, NumberTheoryPractice.smallestEvenMultiple(1_073_741_823));
    assertThrows(
        ArithmeticException.class,
        () -> NumberTheoryPractice.smallestEvenMultiple(Integer.MAX_VALUE));
  }

  @Test
  void smallestEvenMultipleRejectsNonpositiveInputs() {
    assertThrows(
        IllegalArgumentException.class, () -> NumberTheoryPractice.smallestEvenMultiple(0));
    assertThrows(
        IllegalArgumentException.class, () -> NumberTheoryPractice.smallestEvenMultiple(-1));
  }

  @Test
  void distinctPrimeFactorsOfficialExamples() {
    assertFactorAnswers(4, new int[] {2, 4, 3, 7, 10, 6});
    assertFactorAnswers(1, new int[] {2, 4, 8, 16});
  }

  @Test
  void distinctPrimeFactorsMultiplicityIsNotDistinctness() {
    assertFactorAnswers(3, new int[] {72, 72, 125});
    assertFactorAnswers(1, new int[] {997, 997});
    assertFactorAnswers(3, new int[] {6, 10, 15});
    assertFactorAnswers(1, new int[] {2});
  }

  @Test
  void distinctPrimeFactorsSeededIndependentPrimeDivisibilityOracle() {
    Random random = new Random(2521);
    for (int trial = 0; trial < 400; trial++) {
      int[] values = new int[1 + random.nextInt(30)];
      for (int i = 0; i < values.length; i++) values[i] = 2 + random.nextInt(999);
      Set<Integer> expected = new HashSet<>();
      for (int candidate = 2; candidate <= 1000; candidate++) {
        if (!primeByDivisorCount(candidate)) continue;
        for (int value : values)
          if (value % candidate == 0) {
            expected.add(candidate);
            break;
          }
      }
      assertFactorAnswers(expected.size(), values);
    }
  }

  @Test
  void distinctPrimeFactorsAllPermittedValues() {
    int[] values = new int[999];
    int expected = 0;
    for (int value = 2; value <= 1000; value++) {
      values[value - 2] = value;
      if (primeByDivisorCount(value)) expected++;
    }
    assertFactorAnswers(expected, values);
  }

  @Test
  void distinctPrimeFactorsNeverBuildsOverflowingProduct() {
    int[] values = new int[10_000];
    Arrays.fill(values, 1000);
    assertFactorAnswers(2, values);
  }

  @Test
  void distinctPrimeFactorsDoesNotMutateInput() {
    int[] values = {1000, 999, 997, 2};
    int[] before = values.clone();
    NumberTheoryPractice.distinctPrimeFactorsTrial(values);
    assertArrayEquals(before, values);
    NumberTheoryPractice.distinctPrimeFactorsSpf(values);
    assertArrayEquals(before, values);
  }

  @Test
  void distinctPrimeFactorsRejectsInvalidArrayShapesAndValues() {
    for (int[] values : new int[][] {new int[0], new int[10_001], {1}, {1001}, {-2}}) {
      assertThrows(
          IllegalArgumentException.class,
          () -> NumberTheoryPractice.distinctPrimeFactorsTrial(values));
      assertThrows(
          IllegalArgumentException.class,
          () -> NumberTheoryPractice.distinctPrimeFactorsSpf(values));
    }
    assertThrows(
        NullPointerException.class, () -> NumberTheoryPractice.distinctPrimeFactorsTrial(null));
    assertThrows(
        NullPointerException.class, () -> NumberTheoryPractice.distinctPrimeFactorsSpf(null));
  }

  @Test
  void smallestEvenMultipleParityIndependentLongOracle() {
    Random random = new Random(2413);
    for (int trial = 0; trial < 5000; trial++) {
      int value = 1 + random.nextInt(Integer.MAX_VALUE);
      long expected = value % 2 == 0 ? value : 2L * value;
      if (expected > Integer.MAX_VALUE) {
        assertThrows(
            ArithmeticException.class,
            () -> NumberTheoryPractice.smallestEvenMultipleByParity(value));
      } else {
        assertEquals((int) expected, NumberTheoryPractice.smallestEvenMultipleByParity(value));
      }
    }
    for (int value = 1; value <= 150; value++)
      assertEquals(
          NumberTheoryPractice.smallestEvenMultiple(value),
          NumberTheoryPractice.smallestEvenMultipleByParity(value));
    assertEquals(2_147_483_646, NumberTheoryPractice.smallestEvenMultipleByParity(2_147_483_646));
    assertEquals(2_147_483_646, NumberTheoryPractice.smallestEvenMultipleByParity(1_073_741_823));
    assertThrows(
        ArithmeticException.class,
        () -> NumberTheoryPractice.smallestEvenMultipleByParity(Integer.MAX_VALUE));
  }

  @Test
  void smallestEvenMultipleParityRejectsNonpositiveInputs() {
    for (int value : new int[] {0, -1, Integer.MIN_VALUE})
      assertThrows(
          IllegalArgumentException.class,
          () -> NumberTheoryPractice.smallestEvenMultipleByParity(value));
  }

  private static void assertFactorAnswers(int expected, int[] values) {
    assertEquals(expected, NumberTheoryPractice.distinctPrimeFactorsTrial(values));
    assertEquals(expected, NumberTheoryPractice.distinctPrimeFactorsSpf(values));
  }

  private static int primeBitsOracle(int left, int right) {
    int result = 0;
    for (int value = left; value <= right; value++) {
      int count = (int) Integer.toBinaryString(value).chars().filter(c -> c == '1').count();
      if (primeByDivisorCount(count)) result++;
    }
    return result;
  }

  private static boolean primeByDivisorCount(int value) {
    int divisors = 0;
    for (int divisor = 1; divisor <= value; divisor++) if (value % divisor == 0) divisors++;
    return divisors == 2;
  }

  private static BigInteger properDivisorSumByFactorization(int value) {
    int remaining = value;
    BigInteger total = BigInteger.ONE;
    for (int prime = 2; (long) prime * prime <= remaining; prime++) {
      if (remaining % prime != 0) continue;
      BigInteger power = BigInteger.ONE, series = BigInteger.ONE;
      while (remaining % prime == 0) {
        power = power.multiply(BigInteger.valueOf(prime));
        series = series.add(power);
        remaining /= prime;
      }
      total = total.multiply(series);
    }
    if (remaining > 1) total = total.multiply(BigInteger.valueOf((long) remaining + 1));
    return total.subtract(BigInteger.valueOf(value));
  }
}
