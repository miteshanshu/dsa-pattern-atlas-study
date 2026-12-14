package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.*;
import org.junit.jupiter.api.Test;

class RangeRotationsTest {
  private interface Change {
    void apply(int[] a, int lo, int hi, long k);
  }

  private static final Change[] METHODS = {
    RangeRotations::bySteps, RangeRotations::byReversals, RangeRotations::byCycles
  };

  private static int normalized(long k, int n) {
    return n == 0 ? 0 : BigInteger.valueOf(k).mod(BigInteger.valueOf(n)).intValueExact();
  }

  private static int[] oracle(int[] a, int lo, int hi, long k) {
    List<Integer> list = new ArrayList<>();
    for (int i = lo; i < hi; i++) list.add(a[i]);
    Collections.rotate(list, normalized(k, list.size()));
    return list.stream().mapToInt(Integer::intValue).toArray();
  }

  private static void verify(int[] a, int lo, int hi, long k) {
    int[] before = a.clone();
    int[] result = RangeRotations.copiedRange(a, lo, hi, k);
    assertArrayEquals(oracle(a, lo, hi, k), result);
    assertNotSame(a, result);
    assertArrayEquals(before, a);
    int[] expected = a.clone();
    System.arraycopy(result, 0, expected, lo, result.length);
    for (Change method : METHODS) {
      int[] copy = a.clone();
      method.apply(copy, lo, hi, k);
      assertArrayEquals(expected, copy);
    }
  }

  @Test
  void allSmallArraysAndRanges() {
    int cases = 0;
    for (int n = 0, limit = 1; n <= 7; n++, limit *= 3) {
      for (int encoded = 0; encoded < limit; encoded++) {
        int[] a = new int[n];
        int x = encoded;
        for (int i = 0; i < n; i++) {
          a[i] = x % 3 - 1;
          x /= 3;
        }
        for (int lo = 0; lo <= n; lo++)
          for (int hi = lo; hi <= n; hi++)
            for (long k : new long[] {-9, -1, 0, 1, 2, 8, Long.MIN_VALUE, Long.MAX_VALUE})
              verify(a, lo, hi, k);
        cases++;
      }
    }
    assertEquals(3280, cases);
  }

  @Test
  void seededFullWidthPayloadsAndDistances() {
    Random r = new Random(620061);
    for (int t = 0; t < 3000; t++) {
      int[] a = r.ints(r.nextInt(30)).toArray();
      int lo = r.nextInt(a.length + 1);
      int hi = lo + r.nextInt(a.length - lo + 1);
      verify(a, lo, hi, r.nextLong());
    }
  }

  @Test
  void emptyIntervalsHaveFreshResults() {
    int[] a = {3, 4};
    for (int at = 0; at <= 2; at++) {
      verify(a, at, at, Long.MIN_VALUE);
      assertNotSame(
          RangeRotations.copiedRange(a, at, at, 0), RangeRotations.copiedRange(a, at, at, 0));
    }
  }

  @Test
  void singletonAcceptsEveryDistance() {
    for (long k : new long[] {Long.MIN_VALUE, -1, 0, 1, Long.MAX_VALUE})
      verify(new int[] {Integer.MIN_VALUE}, 0, 1, k);
  }

  @Test
  void everyGcdCycleMustFinish() {
    for (int n : new int[] {6, 12, 20, 35})
      for (int k = 1; k < n; k++) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = i;
        verify(a, 0, n, k);
      }
  }

  @Test
  void normalizationWithoutAllocatingHugeArrays() {
    assertEquals(0, RangeRotations.step(Long.MIN_VALUE, 0));
    assertThrows(IllegalArgumentException.class, () -> RangeRotations.step(0, -1));
    Random r = new Random(6007);
    for (int i = 0; i < 5000; i++) {
      int n = 1 + r.nextInt(Integer.MAX_VALUE - 1);
      long k = r.nextLong();
      assertEquals(normalized(k, n), RangeRotations.step(k, n));
    }
    assertEquals(
        normalized(Long.MIN_VALUE, Integer.MAX_VALUE),
        RangeRotations.step(Long.MIN_VALUE, Integer.MAX_VALUE));
  }

  @Test
  void invalidRangesRejectBeforeAnyWrite() {
    for (Change method : METHODS)
      for (int[] bounds :
          new int[][] {{-1, 2}, {2, 1}, {0, 4}, {Integer.MIN_VALUE, Integer.MAX_VALUE}}) {
        int[] a = {1, 2, 3};
        assertThrows(
            IndexOutOfBoundsException.class, () -> method.apply(a, bounds[0], bounds[1], 2));
        assertArrayEquals(new int[] {1, 2, 3}, a);
      }
    assertThrows(
        IndexOutOfBoundsException.class, () -> RangeRotations.copiedRange(new int[2], 0, 3, 1));
  }

  @Test
  void nullIsNotAnEmptyRange() {
    assertThrows(NullPointerException.class, () -> RangeRotations.copiedRange(null, 0, 0, 0));
    for (Change method : METHODS)
      assertThrows(NullPointerException.class, () -> method.apply(null, 0, 0, 0));
  }

  @Test
  void largeRangeUsesOnlyLinearMethods() {
    int[] a = new int[200000];
    for (int i = 0; i < a.length; i++) a[i] = i;
    int[] expected = a.clone();
    int[] rotated = oracle(a, 1, a.length - 1, Long.MIN_VALUE);
    System.arraycopy(rotated, 0, expected, 1, rotated.length);
    for (Change method : new Change[] {RangeRotations::byReversals, RangeRotations::byCycles}) {
      int[] copy = a.clone();
      method.apply(copy, 1, a.length - 1, Long.MIN_VALUE);
      assertArrayEquals(expected, copy);
    }
  }

  @Test
  void inverseDoesNotNegateMinimumLong() {
    int[] a = {0, 1, 2, 3, 4, 5, 6};
    for (long k : new long[] {Long.MIN_VALUE, Long.MAX_VALUE, -8, 2}) {
      int[] copy = a.clone();
      RangeRotations.byCycles(copy, 0, copy.length, k);
      int inverse = (copy.length - normalized(k, copy.length)) % copy.length;
      RangeRotations.byReversals(copy, 0, copy.length, inverse);
      assertArrayEquals(a, copy);
    }
  }

  @Test
  void compositionUsesBoundedNormalizedOffsets() {
    Random r = new Random(6008);
    int[] a = {4, 3, 2, 1, 0, -1, -2};
    for (int i = 0; i < 1000; i++) {
      long first = r.nextLong(), second = r.nextLong();
      int[] copy = a.clone();
      RangeRotations.byCycles(copy, 1, 6, first);
      RangeRotations.byReversals(copy, 1, 6, second);
      long combined =
          BigInteger.valueOf(first)
              .add(BigInteger.valueOf(second))
              .mod(BigInteger.valueOf(5))
              .longValueExact();
      int[] expected = a.clone();
      System.arraycopy(oracle(a, 1, 6, combined), 0, expected, 1, 5);
      assertArrayEquals(expected, copy);
    }
  }

  @Test
  void aliasAndOutsidePositionsStayExplicit() {
    int[] a = {Integer.MIN_VALUE, 1, 2, 3, 4, Integer.MAX_VALUE};
    int[] alias = a;
    RangeRotations.byCycles(a, 1, 5, 1);
    assertSame(a, alias);
    assertArrayEquals(new int[] {Integer.MIN_VALUE, 4, 1, 2, 3, Integer.MAX_VALUE}, alias);
    assertArrayEquals(new int[] {1, 2, 3, 4}, RangeRotations.copiedRange(alias, 1, 5, -1));
  }
}
