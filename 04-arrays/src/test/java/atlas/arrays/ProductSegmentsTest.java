package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ProductSegmentsTest {
  @Test
  void signChangesNeedBothOldStates() {
    assertSegment(new int[] {-2, 3, -4}, 24, 0, 3);
    assertSegment(new int[] {2, 3, -2, 4}, 6, 0, 2);
    assertSegment(new int[] {-2, 0, -1}, 0, 0, 2);
    assertSegment(new int[] {-3}, -3, 0, 1);
    assertSegment(new int[] {0}, 0, 0, 1);
  }

  @Test
  void witnessTiesIncludeZeroPrefixesNotOnlyExtremeProducts() {
    assertSegment(new int[] {2, 3, 0}, 6, 0, 2);
    assertSegment(new int[] {-1, 0}, 0, 0, 2);
    assertSegment(new int[] {-1, -1, 0}, 1, 0, 2);
    assertSegment(new int[] {0, 0, -1}, 0, 0, 1);
    assertSegment(new int[] {1, 2, 1}, 2, 0, 2);
  }

  @Test
  void exhaustiveFiveValuesMatchIndependentWitnessOracle() {
    for (int length = 1; length <= 7; length++) {
      int count = 1;
      for (int i = 0; i < length; i++) count *= 5;
      for (int code = 0; code < count; code++) {
        int[] values = new int[length];
        int remaining = code;
        for (int i = 0; i < length; i++) {
          values[i] = remaining % 5 - 2;
          remaining /= 5;
        }
        assertEquals(oracle(values), ProductSegments.maximum(values), Arrays.toString(values));
        assertEquals(oracle(values).product(), ProductSegments.prefixSuffix(values));
        assertEquals(oracle(values), ProductSegments.bruteForce(values));
        assertEquals(
            oracle(values).product().longValueExact(), ProductSegments.maximumCheckedLong(values));
      }
    }
  }

  @Test
  void randomFullIntProductsRemainExactAndInputIsReadOnly() {
    Random random = new Random(250425);
    for (int trial = 0; trial < 1200; trial++) {
      int[] values = new int[1 + random.nextInt(12)];
      for (int i = 0; i < values.length; i++) values[i] = random.nextInt();
      if (trial % 3 == 0) values[random.nextInt(values.length)] = 0;
      int[] saved = values.clone();
      ProductSegments.Segment expected = oracle(values);
      assertEquals(expected, ProductSegments.maximum(values));
      assertEquals(expected, ProductSegments.bruteForce(values));
      assertEquals(expected.product(), ProductSegments.prefixSuffix(values));
      assertArrayEquals(saved, values);
    }
  }

  @Test
  void exactProductsCanExceedLongAndCheckedVariantThrows() {
    int[] values = {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE};
    assertEquals(
        BigInteger.valueOf(Integer.MAX_VALUE).pow(3), ProductSegments.maximum(values).product());
    assertThrows(ArithmeticException.class, () -> ProductSegments.maximumCheckedLong(values));
    int[] negativeMiddle = {
      0, 10, 10, 10, 10, 10, 10, 10, 10, 10, -10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 0
    };
    assertEquals(BigInteger.TEN.pow(9), ProductSegments.maximum(negativeMiddle).product());
    assertThrows(
        ArithmeticException.class, () -> ProductSegments.maximumCheckedLong(negativeMiddle));
  }

  @Test
  void longStructuredInputsDoNotRequireGrowingArithmetic() {
    int[] values = new int[100000];
    Arrays.fill(values, -1);
    assertSegment(values, 1, 0, 2);
    assertEquals(1, ProductSegments.maximumCheckedLong(values));
    assertEquals(BigInteger.ONE, ProductSegments.prefixSuffix(values));
  }

  @Test
  void nonemptyAndNullContractsAreExplicit() {
    assertThrows(NullPointerException.class, () -> ProductSegments.maximum(null));
    assertThrows(IllegalArgumentException.class, () -> ProductSegments.maximum(new int[0]));
    assertThrows(NullPointerException.class, () -> ProductSegments.bruteForce(null));
    assertThrows(IllegalArgumentException.class, () -> ProductSegments.bruteForce(new int[0]));
    assertThrows(NullPointerException.class, () -> ProductSegments.prefixSuffix(null));
    assertThrows(IllegalArgumentException.class, () -> ProductSegments.prefixSuffix(new int[0]));
    assertThrows(NullPointerException.class, () -> ProductSegments.maximumCheckedLong(null));
    assertThrows(
        IllegalArgumentException.class, () -> ProductSegments.maximumCheckedLong(new int[0]));
    assertThrows(NullPointerException.class, () -> new ProductSegments.Segment(null, 0, 1));
    assertThrows(
        IllegalArgumentException.class, () -> new ProductSegments.Segment(BigInteger.ONE, 1, 1));
  }

  @Test
  void officialPositiveLengthsNeedSignsNotMagnitude() {
    assertEquals(4, ProductPractice.longestPositive(new int[] {1, -2, -3, 4}));
    assertEquals(3, ProductPractice.longestPositive(new int[] {0, 1, -2, -3, -4}));
    assertEquals(2, ProductPractice.longestPositive(new int[] {-1, -2, -3, 0, 1}));
    assertEquals(0, ProductPractice.longestPositive(new int[0]));
    assertThrows(NullPointerException.class, () -> ProductPractice.longestPositive(null));
  }

  @Test
  void randomLengthsMatchSignEnumeration() {
    Random random = new Random(1567);
    for (int t = 0; t < 2000; t++) {
      int[] values = new int[random.nextInt(20)];
      for (int i = 0; i < values.length; i++) values[i] = random.nextInt(5) - 2;
      int best = 0;
      for (int start = 0; start < values.length; start++) {
        int sign = 1;
        for (int end = start; end < values.length; end++) {
          sign *= Integer.signum(values[end]);
          if (sign > 0) best = Math.max(best, end - start + 1);
        }
      }
      assertEquals(best, ProductPractice.longestPositive(values));
    }
  }

  @Test
  void threeNumbersAreNotRequiredToBeContiguous() {
    assertEquals(BigInteger.valueOf(-6), ProductPractice.maximumThree(new int[] {1, 2, -3}));
    assertEquals(BigInteger.valueOf(24), ProductPractice.maximumThree(new int[] {1, 2, 3, 4}));
    assertEquals(BigInteger.valueOf(-6), ProductPractice.maximumThree(new int[] {-1, -2, -3}));
    assertEquals(BigInteger.valueOf(500), ProductPractice.maximumThree(new int[] {-10, 4, -10, 5}));
    assertEquals(
        BigInteger.valueOf(Integer.MIN_VALUE)
            .pow(2)
            .multiply(BigInteger.valueOf(Integer.MAX_VALUE)),
        ProductPractice.maximumThree(
            new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE}));
    assertThrows(NullPointerException.class, () -> ProductPractice.maximumThree(null));
    assertThrows(IllegalArgumentException.class, () -> ProductPractice.maximumThree(new int[2]));
  }

  @Test
  void randomTriplesMatchCubicEnumerationWithoutMutation() {
    Random random = new Random(628);
    for (int trial = 0; trial < 1200; trial++) {
      int[] values = new int[3 + random.nextInt(10)];
      for (int i = 0; i < values.length; i++) values[i] = random.nextInt();
      int[] saved = values.clone();
      BigInteger best = null;
      for (int a = 0; a < values.length; a++)
        for (int b = a + 1; b < values.length; b++)
          for (int c = b + 1; c < values.length; c++) {
            BigInteger product =
                BigInteger.valueOf(values[a])
                    .multiply(BigInteger.valueOf(values[b]))
                    .multiply(BigInteger.valueOf(values[c]));
            if (best == null || product.compareTo(best) > 0) best = product;
          }
      assertEquals(best, ProductPractice.maximumThree(values));
      assertArrayEquals(saved, values);
    }
  }

  private static void assertSegment(int[] values, long product, int from, int end) {
    assertEquals(
        new ProductSegments.Segment(BigInteger.valueOf(product), from, end),
        ProductSegments.maximum(values));
  }

  private static ProductSegments.Segment oracle(int[] values) {
    BigInteger best = null;
    int left = -1;
    int right = -1;
    for (int start = 0; start < values.length; start++) {
      for (int end = start + 1; end <= values.length; end++) {
        // Recompute each interval independently rather than using the DP or its comparator.
        BigInteger product = BigInteger.ONE;
        for (int i = start; i < end; i++) product = product.multiply(BigInteger.valueOf(values[i]));
        if (best == null || product.compareTo(best) > 0) {
          best = product;
          left = start;
          right = end;
        }
      }
    }
    return new ProductSegments.Segment(best, left, right);
  }
}
