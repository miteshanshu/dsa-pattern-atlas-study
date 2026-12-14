package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Random;
import java.util.function.ToIntFunction;
import org.junit.jupiter.api.Test;

class MaximumSubarrayPracticeTest {
  private static final java.util.List<ToIntFunction<int[]>> LINEAR =
      java.util.List.of(
          MaximumSubarrayPractice::byRunningSums, MaximumSubarrayPractice::byKadane,
          MaximumSubarrayPractice::byMinimumPrefix, MaximumSubarrayPractice::byDivideAndConquer);

  // Materialize the cycle once, then copy/reduce only bounded-length ranges.
  private static long circularOracle(int[] a) {
    int[] doubled = new int[a.length * 2];
    for (int i = 0; i < doubled.length; i++) doubled[i] = a[i % a.length];
    BigInteger best = null;
    for (int start = 0; start < a.length; start++) {
      for (int length = 1; length <= a.length; length++) {
        BigInteger sum =
            Arrays.stream(Arrays.copyOfRange(doubled, start, start + length))
                .mapToObj(BigInteger::valueOf)
                .reduce(BigInteger.ZERO, BigInteger::add);
        if (best == null || sum.compareTo(best) > 0) best = sum;
      }
    }
    return best.longValueExact();
  }

  private static long linearOracle(int[] a) {
    BigInteger best = null;
    for (int start = 0; start < a.length; start++) {
      for (int end = start + 1; end <= a.length; end++) {
        BigInteger sum =
            Arrays.stream(Arrays.copyOfRange(a, start, end))
                .mapToObj(BigInteger::valueOf)
                .reduce(BigInteger.ZERO, BigInteger::add);
        if (best == null || sum.compareTo(best) > 0) best = sum;
      }
    }
    return best.longValueExact();
  }

  @Test
  void allOfficialExamplesForLinearPractice() {
    int[][] inputs = {{-2, 1, -3, 4, -1, 2, 1, -5, 4}, {1}, {5, 4, -1, 7, 8}};
    int[] outputs = {6, 1, 23};
    for (int i = 0; i < inputs.length; i++) {
      for (var method : LINEAR) assertEquals(outputs[i], method.applyAsInt(inputs[i]));
    }
  }

  @Test
  void allOfficialExamplesForCircularPractice() {
    int[][] inputs = {{1, -2, 3, -2}, {5, -3, 5}, {-3, -2, -3}};
    int[] outputs = {3, 10, -2};
    for (int i = 0; i < inputs.length; i++) {
      assertEquals(outputs[i], CircularMaximums.byEnumeration(inputs[i]));
      assertEquals(outputs[i], CircularMaximums.byComplement(inputs[i]));
      assertEquals(outputs[i], CircularMaximums.forOfficialPractice(inputs[i]));
    }
  }

  @Test
  void exhaustiveCircularAndLinearThroughLengthSeven() {
    int[] alphabet = {-2, 0, 3};
    int cases = 1;
    for (int length = 1; length <= 7; length++) {
      cases *= 3;
      for (int mask = 0; mask < cases; mask++) {
        int[] a = new int[length];
        int digits = mask;
        for (int i = 0; i < length; i++) {
          a[i] = alphabet[digits % 3];
          digits /= 3;
        }
        long expected = circularOracle(a);
        int[] copy = a.clone();
        assertEquals(expected, CircularMaximums.byEnumeration(a));
        assertEquals(expected, CircularMaximums.byComplement(a));
        assertEquals(expected, CircularMaximums.forOfficialPractice(a));
        long straight = linearOracle(a);
        for (var method : LINEAR) assertEquals(straight, method.applyAsInt(a));
        assertArrayEquals(copy, a);
      }
    }
  }

  @Test
  void seededFullIntCircularSumsUseWiderArithmetic() {
    Random random = new Random(0x434952434C45L);
    for (int trial = 0; trial < 1500; trial++) {
      int[] a = random.ints(1 + random.nextInt(13)).toArray();
      long expected = circularOracle(a);
      assertEquals(expected, CircularMaximums.byEnumeration(a));
      assertEquals(expected, CircularMaximums.byComplement(a));
    }
  }

  @Test
  void seededOfficialLinearDomainForEveryApproach() {
    Random random = new Random(53);
    for (int trial = 0; trial < 1000; trial++) {
      int[] a = random.ints(1 + random.nextInt(20), -10000, 10001).toArray();
      long expected = linearOracle(a);
      for (var method : LINEAR) assertEquals(expected, method.applyAsInt(a));
    }
  }

  @Test
  void emptyComplementCannotWin() {
    for (int[] a : new int[][] {{-5}, {-9, -2, -8}, {0}, {0, -2, 0}, {2}, {2, 2}}) {
      assertEquals(circularOracle(a), CircularMaximums.byComplement(a));
    }
  }

  @Test
  void wideningAndNarrowingAreExplicit() {
    int[] twoMax = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    assertEquals(4294967294L, CircularMaximums.byComplement(twoMax));
    assertEquals(4294967294L, CircularMaximums.byEnumeration(twoMax));
    for (var method : LINEAR) {
      assertThrows(ArithmeticException.class, () -> method.applyAsInt(twoMax));
    }
    assertThrows(ArithmeticException.class, () -> CircularMaximums.forOfficialPractice(twoMax));
    int[] extremes = {Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE};
    assertEquals(circularOracle(extremes), CircularMaximums.byComplement(extremes));
  }

  @Test
  void validationForPracticesAndCircularMethods() {
    for (var method : LINEAR) {
      assertThrows(NullPointerException.class, () -> method.applyAsInt(null));
      assertThrows(IllegalArgumentException.class, () -> method.applyAsInt(new int[0]));
    }
    assertThrows(NullPointerException.class, () -> CircularMaximums.byEnumeration(null));
    assertThrows(NullPointerException.class, () -> CircularMaximums.byComplement(null));
    assertThrows(IllegalArgumentException.class, () -> CircularMaximums.byEnumeration(new int[0]));
    assertThrows(IllegalArgumentException.class, () -> CircularMaximums.byComplement(new int[0]));
    assertThrows(NullPointerException.class, () -> CircularMaximums.forOfficialPractice(null));
    assertThrows(
        IllegalArgumentException.class, () -> CircularMaximums.forOfficialPractice(new int[0]));
  }

  @Test
  void officialMaximumShapes() {
    int[] linear = new int[100000];
    Arrays.fill(linear, 10000);
    assertEquals(1000000000, MaximumSubarrayPractice.byKadane(linear));
    assertEquals(1000000000, MaximumSubarrayPractice.byMinimumPrefix(linear));
    assertEquals(1000000000, MaximumSubarrayPractice.byDivideAndConquer(linear));
    int[] circle = new int[30000];
    Arrays.fill(circle, 30000);
    assertEquals(900000000, CircularMaximums.forOfficialPractice(circle));
    Arrays.fill(circle, -30000);
    assertEquals(-30000, CircularMaximums.forOfficialPractice(circle));
    Arrays.fill(circle, 30000);
    circle[15000] = -30000;
    assertEquals(899970000, CircularMaximums.forOfficialPractice(circle));
  }
}
