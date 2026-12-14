package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class TargetSubarraysTest {
  private static long oracle(int[] a, long target) {
    long count = 0;
    for (int left = 0; left < a.length; left++) {
      for (int right = left; right < a.length; right++) {
        BigInteger sum = BigInteger.ZERO;
        for (int i = left; i <= right; i++) sum = sum.add(BigInteger.valueOf(a[i]));
        if (sum.equals(BigInteger.valueOf(target))) count++;
      }
    }
    return count;
  }

  private static void check(int[] a, long target) {
    int[] before = a.clone();
    long expected = oracle(a, target);
    assertEquals(expected, TargetSubarrays.byRescanning(a, target));
    assertEquals(expected, TargetSubarrays.byRunningSums(a, target));
    assertEquals(expected, TargetSubarrays.byPrefixPairs(a, target));
    assertEquals(expected, TargetSubarrays.byPrefixFrequencies(a, target));
    assertArrayEquals(before, a);
  }

  @Test
  void officialExamples() {
    assertEquals(2, SubarraySumPractice.byRunningSums(new int[] {1, 1, 1}, 2));
    assertEquals(2, SubarraySumPractice.byPrefixFrequencies(new int[] {1, 1, 1}, 2));
    assertEquals(2, SubarraySumPractice.byRunningSums(new int[] {1, 2, 3}, 3));
    assertEquals(2, SubarraySumPractice.byPrefixFrequencies(new int[] {1, 2, 3}, 3));
  }

  @Test
  void emptyAndSingletons() {
    for (int[] a : new int[][] {{}, {0}, {1}, {-1}, {Integer.MIN_VALUE}})
      for (long k : new long[] {0, 1, -1, Integer.MIN_VALUE, Long.MIN_VALUE, Long.MAX_VALUE})
        check(a, k);
  }

  @Test
  void repeatedPrefixesNeedFrequency() {
    check(new int[] {0, 0, 0, 0}, 0);
    check(new int[] {1, -1, 1, -1}, 0);
    assertEquals(10, TargetSubarrays.byPrefixFrequencies(new int[] {0, 0, 0, 0}, 0));
  }

  @Test
  void initialBoundaryAndQueryOrder() {
    check(new int[] {3}, 3);
    check(new int[] {3}, 0);
    check(new int[] {0}, 0);
    assertEquals(1, TargetSubarrays.byPrefixFrequencies(new int[] {0}, 0));
  }

  @Test
  void signedWindowCounterexamples() {
    check(new int[] {3, -2}, 1);
    check(new int[] {-1, -1, 1}, 0);
    check(new int[] {1, -1, 0}, 0);
    check(new int[] {2, -3, 2, 1, -2}, 1);
  }

  @Test
  void longPrefixAndDifference() {
    for (int[] a :
        new int[][] {
          {Integer.MAX_VALUE, 1},
          {Integer.MIN_VALUE, -1},
          {Integer.MAX_VALUE, Integer.MAX_VALUE, -1},
          {Integer.MIN_VALUE, Integer.MAX_VALUE, 1}
        })
      for (long k :
          new long[] {
            2147483648L, -2147483649L, 4294967293L, 0, -1, Long.MIN_VALUE, Long.MAX_VALUE
          }) check(a, k);
  }

  @Test
  void exhaustiveSmallSignedArrays() {
    int cases = 0;
    for (int n = 0; n <= 6; n++) {
      int combinations = 1;
      for (int i = 0; i < n; i++) combinations *= 3;
      for (int mask = 0; mask < combinations; mask++) {
        int[] a = new int[n];
        int rest = mask;
        for (int i = 0; i < n; i++) {
          a[i] = rest % 3 - 1;
          rest /= 3;
        }
        for (int k = -3; k <= 3; k++) check(a, k);
        cases++;
      }
    }
    assertEquals(1093, cases);
  }

  @Test
  void randomFullIntArraysAndLongTargets() {
    Random random = new Random(413560L);
    for (int trial = 0; trial < 1500; trial++) {
      int[] a = new int[random.nextInt(9)];
      for (int i = 0; i < a.length; i++) a[i] = random.nextInt();
      long k = random.nextLong();
      if (a.length > 0 && trial % 2 == 0) {
        int l = random.nextInt(a.length), r = l + random.nextInt(a.length - l);
        k = 0;
        for (int i = l; i <= r; i++) k += a[i];
      }
      check(a, k);
    }
  }

  @Test
  void countBeyondIntAndCheckedPracticeReturn() {
    int[] a = new int[65536];
    assertEquals(2147516416L, TargetSubarrays.byPrefixFrequencies(a, 0));
    assertThrows(ArithmeticException.class, () -> SubarraySumPractice.byPrefixFrequencies(a, 0));
  }

  @Test
  void officialMaximumShapes() {
    int[] a = new int[20000];
    assertEquals(200010000, SubarraySumPractice.byPrefixFrequencies(a, 0));
    Arrays.fill(a, 1000);
    assertEquals(10001, SubarraySumPractice.byPrefixFrequencies(a, 10000000));
    int[] cses = new int[200000];
    Arrays.fill(cses, 1000000000);
    assertEquals(199999, TargetSubarrays.byPrefixFrequencies(cses, 2000000000L));
  }

  @Test
  void nullRejectedByEveryEntry() {
    assertThrows(NullPointerException.class, () -> TargetSubarrays.byRescanning(null, 0));
    assertThrows(NullPointerException.class, () -> TargetSubarrays.byRunningSums(null, 0));
    assertThrows(NullPointerException.class, () -> TargetSubarrays.byPrefixPairs(null, 0));
    assertThrows(
        NullPointerException.class,
        () -> TargetSubarrays.byPrefixFrequencies(null, Long.MAX_VALUE));
    assertThrows(NullPointerException.class, () -> SubarraySumPractice.byRunningSums(null, 0));
    assertThrows(
        NullPointerException.class, () -> SubarraySumPractice.byPrefixFrequencies(null, 0));
  }
}
