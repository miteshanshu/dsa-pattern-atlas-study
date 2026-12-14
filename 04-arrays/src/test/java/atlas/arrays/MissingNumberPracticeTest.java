package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class MissingNumberPracticeTest {
  private static void check(int[] input, int expected, boolean baseline) {
    int[] saved = input.clone();
    if (baseline) assertEquals(expected, MissingNumberPractice.byScanning(input));
    assertEquals(expected, MissingNumberPractice.missingNumber(input));
    assertEquals(expected, MissingNumberPractice.bySum(input));
    assertEquals(expected, MissingNumberPractice.checkedMissingNumber(input));
    assertArrayEquals(saved, input);
    int[] work = input.clone();
    assertEquals(expected, MissingNumberPractice.byCyclic(work));
    int[] before = input.clone();
    Arrays.sort(before);
    int[] sorted = work.clone();
    Arrays.sort(sorted);
    assertArrayEquals(before, sorted);
    for (int value : input) if (value < input.length) assertEquals(value, work[value]);
  }

  @Test
  void officialExamples() {
    check(new int[] {3, 0, 1}, 2, true);
    check(new int[] {0, 1}, 2, true);
    check(new int[] {9, 6, 4, 2, 3, 5, 7, 0, 1}, 8, true);
  }

  @Test
  void emptyCourseExtension() {
    check(new int[0], 0, true);
  }

  @Test
  void singletons() {
    check(new int[] {0}, 1, true);
    check(new int[] {1}, 0, true);
  }

  @Test
  void missingFirst() {
    check(new int[] {4, 3, 2, 1}, 0, true);
  }

  @Test
  void missingLast() {
    check(new int[] {3, 0, 2, 1}, 4, true);
  }

  @Test
  void alreadyPlacedInterior() {
    check(new int[] {0, 1, 4, 3}, 2, true);
  }

  @Test
  void allPermutationsThroughLengthSeven() {
    long[] count = {0};
    for (int n = 0; n <= 7; n++) {
      for (int missing = 0; missing <= n; missing++) {
        int[] a = new int[n];
        int write = 0;
        for (int value = 0; value <= n; value++) if (value != missing) a[write++] = value;
        permute(a, 0, missing, count);
      }
    }
    assertEquals(46233, count[0]);
  }

  private static void permute(int[] a, int start, int missing, long[] count) {
    if (start == a.length) {
      check(a, missing, true);
      count[0]++;
      return;
    }
    for (int i = start; i < a.length; i++) {
      int t = a[start];
      a[start] = a[i];
      a[i] = t;
      permute(a, start + 1, missing, count);
      t = a[start];
      a[start] = a[i];
      a[i] = t;
    }
  }

  @Test
  void seededShuffledDomains() {
    Random r = new Random(409268);
    for (int trial = 0; trial < 1500; trial++) {
      int n = r.nextInt(301), missing = r.nextInt(n + 1);
      int[] a = new int[n];
      int w = 0;
      for (int v = 0; v <= n; v++) if (v != missing) a[w++] = v;
      for (int i = n - 1; i > 0; i--) {
        int j = r.nextInt(i + 1), t = a[i];
        a[i] = a[j];
        a[j] = t;
      }
      check(a, missing, false);
    }
  }

  @Test
  void officialMaximum() {
    int n = 10000;
    int[] a = new int[n];
    for (int i = 0; i < n; i++) a[i] = i + 1;
    check(a, 0, false);
  }

  @Test
  void largeSumNeedsLongProduct() {
    int n = 200000;
    int[] a = new int[n];
    for (int i = 0; i < n; i++) a[i] = i;
    check(a, n, false);
  }

  @Test
  void invalidRangeRejectedBeforeCyclicWrites() {
    for (int[] a : new int[][] {{2, -1}, {1, 0, 4}, {Integer.MAX_VALUE}}) {
      int[] saved = a.clone();
      assertThrows(IllegalArgumentException.class, () -> MissingNumberPractice.byCyclic(a));
      assertArrayEquals(saved, a);
      assertThrows(IllegalArgumentException.class, () -> MissingNumberPractice.bySum(a));
      assertThrows(IllegalArgumentException.class, () -> MissingNumberPractice.missingNumber(a));
      assertThrows(IllegalArgumentException.class, () -> MissingNumberPractice.byScanning(a));
      assertThrows(
          IllegalArgumentException.class, () -> MissingNumberPractice.checkedMissingNumber(a));
    }
  }

  @Test
  void checkedValidatorRejectsOrdinaryAndSentinelDuplicates() {
    for (int[] a : new int[][] {{0, 0}, {2, 2}, {1, 1}, {0, 3, 3}}) {
      int[] saved = a.clone();
      assertThrows(
          IllegalArgumentException.class, () -> MissingNumberPractice.checkedMissingNumber(a));
      assertArrayEquals(saved, a);
    }
  }

  @Test
  void duplicateCollisionCanFollowEarlierSwap() {
    int[] a = {2, 2, 1};
    assertThrows(IllegalArgumentException.class, () -> MissingNumberPractice.byCyclic(a));
    assertArrayEquals(new int[] {2, 1, 2}, a);
  }

  @Test
  void checksumIsNotAUniqueValidator() {
    int[] invalid = {0, 0};
    assertEquals(3, MissingNumberPractice.missingNumber(invalid));
    assertEquals(3, MissingNumberPractice.bySum(invalid));
    assertThrows(
        IllegalArgumentException.class, () -> MissingNumberPractice.checkedMissingNumber(invalid));
  }

  @Test
  void nullRejectedByEveryMethod() {
    assertThrows(NullPointerException.class, () -> MissingNumberPractice.byScanning(null));
    assertThrows(NullPointerException.class, () -> MissingNumberPractice.missingNumber(null));
    assertThrows(NullPointerException.class, () -> MissingNumberPractice.bySum(null));
    assertThrows(NullPointerException.class, () -> MissingNumberPractice.byCyclic(null));
    assertThrows(
        NullPointerException.class, () -> MissingNumberPractice.checkedMissingNumber(null));
  }
}
