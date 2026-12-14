package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.*;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;
import org.junit.jupiter.api.Test;

class RankedProductPracticeTest {
  private static final List<ToLongFunction<int[]>> LONG_METHODS =
      List.of(RankedProductPractice::byAllPairsLong, RankedProductPractice::maxProductLong);
  private static final List<ToIntFunction<int[]>> INT_METHODS =
      List.of(RankedProductPractice::byAllPairs, RankedProductPractice::maxProduct);

  @Test
  void allOfficialExamples() {
    for (var method : LONG_METHODS) {
      assertEquals(12L, method.applyAsLong(new int[] {3, 4, 5, 2}));
      assertEquals(16L, method.applyAsLong(new int[] {1, 5, 4, 5}));
      assertEquals(12L, method.applyAsLong(new int[] {3, 7}));
    }
    check(new int[] {3, 4, 5, 2});
    check(new int[] {1, 5, 4, 5});
    check(new int[] {3, 7});
  }

  @Test
  void equalValuesAtDifferentIndicesBothContribute() {
    check(new int[] {5, 5, 4});
    check(new int[] {1, 1});
    check(new int[] {3, 3});
    for (var method : INT_METHODS) assertEquals(16, method.applyAsInt(new int[] {5, 5, 4}));
  }

  @Test
  void signedExtensionNeedsBothEndPairs() {
    check(new int[] {-10, -9, 5, 6});
    for (var method : LONG_METHODS)
      assertEquals(110L, method.applyAsLong(new int[] {-10, -9, 5, 6}));
  }

  @Test
  void negativeAnswersCannotBeReplacedByZeroSeed() {
    check(new int[] {0, 2});
    check(new int[] {-1, 3});
    check(new int[] {1, Integer.MIN_VALUE});
    for (var method : INT_METHODS) assertEquals(-1, method.applyAsInt(new int[] {0, 2}));
  }

  @Test
  void endpointProductsWidenBeforeSubtractingAndMultiplying() {
    for (int[] values :
        new int[][] {
          {Integer.MIN_VALUE, Integer.MIN_VALUE},
          {Integer.MAX_VALUE, Integer.MAX_VALUE},
          {Integer.MIN_VALUE, Integer.MAX_VALUE},
          {Integer.MIN_VALUE, Integer.MAX_VALUE, 1, 0}
        }) check(values);
  }

  @Test
  void checkedAdaptersHonorExactIntBoundaries() {
    for (int[] values :
        new int[][] {
          {46341, 46341}, {46342, 46342}, {-46340, 46342}, {0, -2147483646}, {2, -2147483647}
        }) check(values);
    for (var method : INT_METHODS) {
      assertEquals(Integer.MAX_VALUE, method.applyAsInt(new int[] {0, -2147483646}));
      assertEquals(Integer.MIN_VALUE, method.applyAsInt(new int[] {2, -2147483647}));
    }
  }

  @Test
  void nullAndShortInputsReject() {
    for (var method : LONG_METHODS) {
      assertThrows(NullPointerException.class, () -> method.applyAsLong(null));
      assertThrows(IllegalArgumentException.class, () -> method.applyAsLong(new int[0]));
      assertThrows(IllegalArgumentException.class, () -> method.applyAsLong(new int[] {3}));
    }
    for (var method : INT_METHODS) {
      assertThrows(NullPointerException.class, () -> method.applyAsInt(null));
      assertThrows(IllegalArgumentException.class, () -> method.applyAsInt(new int[0]));
      assertThrows(IllegalArgumentException.class, () -> method.applyAsInt(new int[] {3}));
    }
  }

  @Test
  void exhaustiveFiveValueArraysThroughLengthSix() {
    int[] alphabet = {-3, -1, 0, 1, 3};
    int cases = 25;
    for (int length = 2; length <= 6; length++) {
      for (int code = 0; code < cases; code++) {
        int[] values = new int[length];
        int digits = code;
        for (int i = 0; i < length; i++) {
          values[i] = alphabet[digits % 5];
          digits /= 5;
        }
        check(values);
      }
      cases *= 5;
    }
  }

  @Test
  void seededFullIntInputs() {
    Random random = new Random(14641574L);
    for (int trial = 0; trial < 2000; trial++) {
      int[] values = new int[2 + random.nextInt(19)];
      for (int i = 0; i < values.length; i++)
        values[i] =
            i % 11 == 0 ? Integer.MIN_VALUE : i % 13 == 0 ? Integer.MAX_VALUE : random.nextInt();
      check(values);
    }
  }

  @Test
  void seededOfficialPositiveInputs() {
    Random random = new Random(15741464L);
    for (int trial = 0; trial < 1000; trial++) {
      int[] values = new int[2 + random.nextInt(31)];
      for (int i = 0; i < values.length; i++) values[i] = 1 + random.nextInt(1000);
      check(values);
    }
  }

  @Test
  void everyApproachReceivesOfficialMaximumSizeAndValues() {
    int[] values = new int[500];
    for (int i = 0; i < values.length; i++) values[i] = i + 1;
    check(values);
    values[0] = 1000;
    values[499] = 1000;
    check(values);
    Arrays.fill(values, 1000);
    check(values);
    Arrays.fill(values, 1);
    check(values);
  }

  @Test
  void largeSignedCourseCaseForLinearMethods() {
    int[] values = new int[100000];
    Arrays.fill(values, 1);
    values[0] = Integer.MIN_VALUE;
    values[1] = Integer.MIN_VALUE;
    values[2] = Integer.MAX_VALUE;
    values[3] = Integer.MAX_VALUE;
    int[] before = values.clone();
    long expected =
        BigInteger.valueOf(Integer.MIN_VALUE).subtract(BigInteger.ONE).pow(2).longValueExact();
    assertEquals(expected, RankedProductPractice.maxProductLong(values));
    assertThrows(ArithmeticException.class, () -> RankedProductPractice.maxProduct(values));
    assertArrayEquals(before, values);
  }

  private static void check(int[] values) {
    int[] before = values.clone();
    BigInteger expected = oracle(values);
    for (var method : LONG_METHODS) {
      assertEquals(expected.longValueExact(), method.applyAsLong(values));
      assertArrayEquals(before, values);
    }
    for (var method : INT_METHODS) {
      if (expected.compareTo(BigInteger.valueOf(Integer.MIN_VALUE)) < 0
          || expected.compareTo(BigInteger.valueOf(Integer.MAX_VALUE)) > 0)
        assertThrows(ArithmeticException.class, () -> method.applyAsInt(values));
      else assertEquals(expected.intValueExact(), method.applyAsInt(values));
      assertArrayEquals(before, values);
    }
  }

  private static BigInteger oracle(int[] values) {
    BigInteger best = null;
    for (int i = 0; i < values.length; i++)
      for (int j = i + 1; j < values.length; j++) {
        BigInteger candidate =
            BigInteger.valueOf(values[i])
                .subtract(BigInteger.ONE)
                .multiply(BigInteger.valueOf(values[j]).subtract(BigInteger.ONE));
        if (best == null || candidate.compareTo(best) > 0) best = candidate;
      }
    return Objects.requireNonNull(best);
  }
}
