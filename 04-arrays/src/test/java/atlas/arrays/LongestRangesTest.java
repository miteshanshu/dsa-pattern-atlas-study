package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class LongestRangesTest {
  private static LongestTargetRanges.Range oracle(int[] a, long target) {
    int begin = 0, finish = 0;
    for (int start = 0; start < a.length; start++) {
      for (int end = start + 1; end <= a.length; end++) {
        BigInteger sum = BigInteger.ZERO;
        for (int i = start; i < end; i++) sum = sum.add(BigInteger.valueOf(a[i]));
        if (sum.equals(BigInteger.valueOf(target)) && end - start > finish - begin) {
          begin = start;
          finish = end;
        }
      }
    }
    return new LongestTargetRanges.Range(begin, finish);
  }

  private static void check(int[] a, long target) {
    int[] before = a.clone();
    var expected = oracle(a, target);
    assertEquals(expected, LongestTargetRanges.byRunningSums(a, target));
    assertEquals(expected, LongestTargetRanges.byPrefixPairs(a, target));
    assertEquals(expected, LongestTargetRanges.byEarliestPrefix(a, target));
    if (Arrays.stream(a).allMatch(v -> v >= 0)) {
      assertEquals(expected, LongestTargetRanges.byNonnegativeWindow(a, target));
    }
    assertArrayEquals(before, a);
  }

  private static int balancedOracle(int[] a) {
    int best = 0;
    for (int start = 0; start < a.length; start++) {
      for (int end = start + 1; end <= a.length; end++) {
        int zeros = 0, ones = 0;
        for (int i = start; i < end; i++) {
          if (a[i] == 0) zeros++;
          else ones++;
        }
        if (zeros == ones) best = Math.max(best, end - start);
      }
    }
    return best;
  }

  private static int budgetOracle(int[] a, int k) {
    int best = 0;
    for (int start = 0; start < a.length; start++) {
      for (int end = start + 1; end <= a.length; end++) {
        int zeros = 0;
        for (int i = start; i < end; i++) if (a[i] == 0) zeros++;
        if (zeros <= k) best = Math.max(best, end - start);
      }
    }
    return best;
  }

  @Test
  void coreExamples() {
    check(new int[] {1, -1, 5, -2, 3}, 3);
    check(new int[] {10, 5, 2, 7, 1, -10}, 15);
    check(new int[] {-5, 8, -14, 2, 4, 12}, -5);
    check(new int[] {10, -10, 20, 30}, 5);
    assertEquals(
        new LongestTargetRanges.Range(0, 4),
        LongestTargetRanges.byEarliestPrefix(new int[] {1, -1, 5, -2, 3}, 3));
  }

  @Test
  void repeatedPrefixMustKeepEarliestBoundary() {
    for (int[] a : new int[][] {{0, 0, 0, 0}, {1, -1, 1, -1}, {2, -2, 3, 0, 0}}) {
      check(a, 0);
      check(a, 3);
    }
    assertEquals(4, LongestTargetRanges.byEarliestPrefix(new int[] {0, 0, 0, 0}, 0).length());
  }

  @Test
  void equalityMustKeepLeadingZerosInWindow() {
    for (int[] a : new int[][] {{0, 0, 0}, {0, 1, 0, 2, 0}, {3, 0, 0}, {2, 0, 0, 1}}) {
      for (int k = 0; k <= 6; k++) check(a, k);
    }
  }

  @Test
  void signedWindowsWouldDiscardRecoverablePrefixes() {
    check(new int[] {3, -2}, 1);
    check(new int[] {4, -1, -1, 2}, 2);
    check(new int[] {-2, 3, -1, 1}, 1);
    assertThrows(
        IllegalArgumentException.class,
        () -> LongestTargetRanges.byNonnegativeWindow(new int[] {3, -2}, 1));
  }

  @Test
  void emptyNoMatchAndSingletons() {
    for (int[] a : new int[][] {{}, {0}, {1}, {-1}, {Integer.MIN_VALUE}}) {
      for (long k : new long[] {-1, 0, 1, Integer.MIN_VALUE, Long.MIN_VALUE, Long.MAX_VALUE})
        check(a, k);
    }
  }

  @Test
  void equalLengthTiesChooseEarlierStart() {
    check(new int[] {2, 1, 7, 1, 2}, 3);
    check(new int[] {0, 1, 8, 0, 1}, 1);
    assertEquals(
        new LongestTargetRanges.Range(0, 2),
        LongestTargetRanges.byEarliestPrefix(new int[] {2, 1, 7, 1, 2}, 3));
  }

  @Test
  void fullIntValuesAndLongTargets() {
    for (int[] a :
        new int[][] {
          {Integer.MAX_VALUE, Integer.MAX_VALUE, -1},
          {Integer.MIN_VALUE, Integer.MIN_VALUE, 1},
          {Integer.MIN_VALUE, Integer.MAX_VALUE, 1, 0},
          {Integer.MAX_VALUE, 1, 0}
        }) {
      for (long k :
          new long[] {
            Long.MIN_VALUE,
            Long.MAX_VALUE,
            -4294967296L,
            4294967294L,
            Integer.MIN_VALUE,
            Integer.MAX_VALUE,
            -1,
            0,
            1,
            2147483648L
          }) check(a, k);
    }
  }

  @Test
  void exhaustiveSignedArrays() {
    for (int n = 0; n <= 6; n++) {
      int count = (int) Math.pow(3, n);
      for (int code = 0; code < count; code++) {
        int[] a = new int[n];
        int remaining = code;
        for (int i = 0; i < n; i++) {
          a[i] = remaining % 3 - 1;
          remaining /= 3;
        }
        for (int k = -3; k <= 3; k++) check(a, k);
      }
    }
  }

  @Test
  void exhaustiveNonnegativeArrays() {
    for (int n = 0; n <= 6; n++) {
      int count = (int) Math.pow(3, n);
      for (int code = 0; code < count; code++) {
        int[] a = new int[n];
        int remaining = code;
        for (int i = 0; i < n; i++) {
          a[i] = remaining % 3;
          remaining /= 3;
        }
        for (int k = -1; k <= 6; k++) check(a, k);
      }
    }
  }

  @Test
  void seededExtremeArrays() {
    Random random = new Random(4142026);
    for (int trial = 0; trial < 700; trial++) {
      int[] a = new int[random.nextInt(10)];
      for (int i = 0; i < a.length; i++) a[i] = random.nextInt();
      long k = random.nextBoolean() ? random.nextLong() : random.nextInt();
      if (a.length > 0 && trial % 3 == 0) {
        int left = random.nextInt(a.length), right = left + random.nextInt(a.length - left);
        k = 0;
        for (int i = left; i <= right; i++) k += a[i];
      }
      check(a, k);
    }
  }

  @Test
  void officialBalancedExamples() {
    int[][] examples = {{0, 1}, {0, 1, 0}, {0, 1, 1, 1, 1, 1, 0, 0, 0}};
    int[] results = {2, 2, 6};
    for (int i = 0; i < examples.length; i++) {
      assertEquals(results[i], BalancedBinaryRanges.byRunningBalance(examples[i]));
      assertEquals(results[i], BalancedBinaryRanges.byEarliestBalance(examples[i]));
    }
  }

  @Test
  void officialBudgetExamples() {
    int[][] examples = {
      {1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0}, {0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1}
    };
    for (int i = 0; i < examples.length; i++) {
      int expected = i == 0 ? 6 : 10;
      assertEquals(expected, ZeroBudgetWindows.byRunningZeroCounts(examples[i], i + 2));
      assertEquals(expected, ZeroBudgetWindows.byWindow(examples[i], i + 2));
    }
  }

  @Test
  void exhaustiveBinaryPracticesAndInputPreservation() {
    for (int n = 0; n <= 8; n++) {
      for (int mask = 0; mask < 1 << n; mask++) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = mask >>> i & 1;
        int[] before = a.clone();
        int expected = balancedOracle(a);
        assertEquals(expected, BalancedBinaryRanges.byRunningBalance(a));
        assertEquals(expected, BalancedBinaryRanges.byEarliestBalance(a));
        for (int k = 0; k <= n + 1; k++) {
          int result = budgetOracle(a, k);
          assertEquals(result, ZeroBudgetWindows.byRunningZeroCounts(a, k));
          assertEquals(result, ZeroBudgetWindows.byWindow(a, k));
        }
        assertArrayEquals(before, a);
      }
    }
  }

  @Test
  void limitsStayLinearForOptimizedMethods() {
    int[] zeros = new int[100_000];
    int[] ones = new int[100_000];
    Arrays.fill(ones, 1);
    assertEquals(100_000, LongestTargetRanges.byEarliestPrefix(zeros, 0).length());
    assertEquals(100_000, LongestTargetRanges.byNonnegativeWindow(zeros, 0).length());
    assertEquals(0, BalancedBinaryRanges.byEarliestBalance(zeros));
    int[] balanced = new int[100_000];
    Arrays.fill(balanced, 50_000, 100_000, 1);
    assertEquals(100_000, BalancedBinaryRanges.byEarliestBalance(balanced));
    assertEquals(100_000, ZeroBudgetWindows.byWindow(ones, 0));
    assertEquals(50_000, ZeroBudgetWindows.byWindow(zeros, 50_000));
    assertEquals(100_000, ZeroBudgetWindows.byWindow(zeros, Integer.MAX_VALUE));
    Arrays.fill(ones, Integer.MAX_VALUE);
    assertEquals(100_000, LongestTargetRanges.byEarliestPrefix(ones, 214748364700000L).length());
    assertEquals(100_000, LongestTargetRanges.byNonnegativeWindow(ones, 214748364700000L).length());
  }

  @Test
  void completeDomainValidationBeforeShortcuts() {
    for (int[] a : new int[][] {{0, 1, -1}, {1, 0, 2}}) {
      assertThrows(IllegalArgumentException.class, () -> BalancedBinaryRanges.byRunningBalance(a));
      assertThrows(IllegalArgumentException.class, () -> BalancedBinaryRanges.byEarliestBalance(a));
      assertThrows(
          IllegalArgumentException.class, () -> ZeroBudgetWindows.byRunningZeroCounts(a, 0));
      assertThrows(
          IllegalArgumentException.class, () -> ZeroBudgetWindows.byWindow(a, Integer.MAX_VALUE));
    }
    assertThrows(
        IllegalArgumentException.class,
        () -> LongestTargetRanges.byNonnegativeWindow(new int[] {0, -1}, Long.MIN_VALUE));
    assertThrows(
        IllegalArgumentException.class, () -> ZeroBudgetWindows.byWindow(new int[] {}, -1));
    assertThrows(
        IllegalArgumentException.class,
        () -> ZeroBudgetWindows.byRunningZeroCounts(new int[] {}, -1));
  }

  @Test
  void nullsRejectedByEveryMethod() {
    assertThrows(NullPointerException.class, () -> LongestTargetRanges.byRunningSums(null, 0));
    assertThrows(NullPointerException.class, () -> LongestTargetRanges.byPrefixPairs(null, 0));
    assertThrows(NullPointerException.class, () -> LongestTargetRanges.byEarliestPrefix(null, 0));
    assertThrows(
        NullPointerException.class, () -> LongestTargetRanges.byNonnegativeWindow(null, 0));
    assertThrows(NullPointerException.class, () -> BalancedBinaryRanges.byRunningBalance(null));
    assertThrows(NullPointerException.class, () -> BalancedBinaryRanges.byEarliestBalance(null));
    assertThrows(NullPointerException.class, () -> ZeroBudgetWindows.byRunningZeroCounts(null, 0));
    assertThrows(NullPointerException.class, () -> ZeroBudgetWindows.byWindow(null, 0));
  }
}
