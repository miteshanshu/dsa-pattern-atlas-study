package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class DuplicateDetectionTest {
  @Test
  void emptyAndSingleton() {
    for (int[] a : new int[][] {{}, {0}, {3}}) {
      assertFalse(DuplicateDetection.byPairs(a));
      assertFalse(DuplicateDetection.bySet(a));
      assertFalse(DuplicateDetection.byFrequency(a, 4));
    }
    assertFalse(DuplicateDetection.byFrequency(new int[0], 0));
  }

  @Test
  void official217Examples() {
    check(new int[] {1, 2, 3, 1}, true);
    check(new int[] {1, 2, 3, 4}, false);
    check(new int[] {1, 1, 1, 3, 3, 4, 3, 2, 4, 2}, true);
  }

  @Test
  void repeatedValuesNeedNotBeAdjacent() {
    check(new int[] {4, 2, 3, 4}, true);
  }

  @Test
  void everyIntIncludingSignedExtrema() {
    check(new int[] {Integer.MIN_VALUE, 0, Integer.MAX_VALUE}, false);
    check(new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE}, true);
  }

  @Test
  void denseCountIncludesZeroAndLastValue() {
    assertTrue(DuplicateDetection.byFrequency(new int[] {0, 3, 0}, 4));
    assertTrue(DuplicateDetection.byFrequency(new int[] {0, 3, 3}, 4));
    assertFalse(DuplicateDetection.byFrequency(new int[] {0, 3, 2, 1}, 4));
  }

  @Test
  void invalidDenseInputIsNotHiddenByEarlierDuplicate() {
    assertThrows(
        IllegalArgumentException.class,
        () -> DuplicateDetection.byFrequency(new int[] {1, 1, 4}, 4));
    assertThrows(
        IllegalArgumentException.class,
        () -> DuplicateDetection.byFrequency(new int[] {1, 1, -1}, 4));
    assertThrows(
        IllegalArgumentException.class, () -> DuplicateDetection.byFrequency(new int[0], -1));
    assertThrows(
        IllegalArgumentException.class, () -> DuplicateDetection.byFrequency(new int[] {0}, 0));
  }

  @Test
  void exhaustiveDenseArrays() {
    int checked = 0;
    for (int length = 0; length <= 8; length++) {
      int total = 1;
      for (int i = 0; i < length; i++) total *= 4;
      for (int code = 0; code < total; code++) {
        int rest = code;
        int[] a = new int[length];
        for (int i = 0; i < length; i++) {
          a[i] = rest % 4;
          rest /= 4;
        }
        boolean expected = sortedOracle(a);
        int[] before = a.clone();
        assertEquals(expected, DuplicateDetection.byPairs(a));
        assertEquals(expected, DuplicateDetection.bySet(a));
        assertEquals(expected, DuplicateDetection.byFrequency(a, 4));
        assertArrayEquals(before, a);
        checked++;
      }
    }
    assertEquals(87381, checked);
  }

  @Test
  void seededFullIntArrays() {
    Random r = new Random(410);
    for (int k = 0; k < 2500; k++) {
      int[] a = new int[r.nextInt(100)];
      for (int i = 0; i < a.length; i++) a[i] = r.nextInt();
      if (a.length > 1 && k % 2 == 0) a[a.length - 1] = a[0];
      check(a, sortedOracle(a));
    }
  }

  @Test
  void officialMaximumSetInput() {
    int[] a = new int[100000];
    for (int i = 0; i < a.length; i++) a[i] = i;
    assertFalse(DuplicateDetection.bySet(a));
    a[a.length - 1] = 0;
    assertTrue(DuplicateDetection.bySet(a));
  }

  @Test
  void nullsRejected() {
    assertThrows(NullPointerException.class, () -> DuplicateDetection.byPairs(null));
    assertThrows(NullPointerException.class, () -> DuplicateDetection.bySet(null));
    assertThrows(NullPointerException.class, () -> DuplicateDetection.byFrequency(null, 0));
  }

  private static void check(int[] a, boolean expected) {
    int[] before = a.clone();
    assertEquals(expected, DuplicateDetection.byPairs(a));
    assertEquals(expected, DuplicateDetection.bySet(a));
    assertArrayEquals(before, a);
  }

  private static boolean sortedOracle(int[] a) {
    int[] b = a.clone();
    Arrays.sort(b);
    for (int i = 1; i < b.length; i++) if (b[i] == b[i - 1]) return true;
    return false;
  }
}
