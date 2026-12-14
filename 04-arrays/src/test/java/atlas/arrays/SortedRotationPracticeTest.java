package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class SortedRotationPracticeTest {
  private static boolean oracle(int[] a) {
    int[] sorted = a.clone();
    Arrays.sort(sorted);
    List<Integer> list = new ArrayList<>();
    for (int v : sorted) list.add(v);
    for (int shift = 0; shift < a.length; shift++) {
      if (Arrays.equals(a, list.stream().mapToInt(Integer::intValue).toArray())) return true;
      Collections.rotate(list, 1);
    }
    return false;
  }

  private static void verify(int[] a) {
    int[] before = a.clone();
    boolean expected = oracle(a);
    assertEquals(expected, SortedRotationPractice.byEveryCut(a));
    assertEquals(expected, SortedRotationPractice.check(a));
    assertArrayEquals(before, a);
  }

  @Test
  void threeOfficialExamples() {
    verify(new int[] {3, 4, 5, 1, 2});
    verify(new int[] {2, 1, 3, 4});
    verify(new int[] {1, 2, 3});
    assertTrue(SortedRotationPractice.check(new int[] {3, 4, 5, 1, 2}));
    assertFalse(SortedRotationPractice.check(new int[] {2, 1, 3, 4}));
  }

  @Test
  void exhaustiveFivePayloadArrays() {
    int count = 0;
    for (int n = 1, limit = 5; n <= 7; n++, limit *= 5)
      for (int encoded = 0; encoded < limit; encoded++) {
        int[] a = new int[n];
        int x = encoded;
        for (int i = 0; i < n; i++) {
          a[i] = x % 5 - 2;
          x /= 5;
        }
        verify(a);
        count++;
      }
    assertEquals(97655, count);
  }

  @Test
  void seededFullIntInputs() {
    Random r = new Random(175206);
    for (int i = 0; i < 3000; i++) verify(r.ints(1 + r.nextInt(25)).toArray());
  }

  @Test
  void duplicatesAtTheCircularCut() {
    verify(new int[] {2, 1, 2, 2});
    verify(new int[] {1, 1, 1, 2, 1});
    verify(new int[] {2, 1, 3, 2});
  }

  @Test
  void allEqualHasNoStrictDrop() {
    for (int n = 1; n <= 30; n++) {
      int[] a = new int[n];
      Arrays.fill(a, Integer.MIN_VALUE);
      verify(a);
      assertTrue(SortedRotationPractice.check(a));
    }
  }

  @Test
  void alreadySortedStillHasAnAllowedWrapDrop() {
    verify(new int[] {-3, -2, -1, 0, 1});
    verify(new int[] {1, 1, 2, 3, 3});
  }

  @Test
  void twoPositionsDifferFromThreeDescending() {
    assertTrue(SortedRotationPractice.check(new int[] {2, 1}));
    assertFalse(SortedRotationPractice.check(new int[] {3, 2, 1}));
    verify(new int[] {2, 1});
    verify(new int[] {3, 2, 1});
  }

  @Test
  void comparisonsDoNotSubtractPayloads() {
    verify(new int[] {Integer.MAX_VALUE, Integer.MIN_VALUE, 0});
    verify(new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE, 0});
    verify(new int[] {Integer.MIN_VALUE});
  }

  @Test
  void officialMaximumLengthAndPayloads() {
    int[] a = new int[100];
    for (int i = 0; i < 100; i++) a[i] = i + 1;
    verify(a);
    int[] copy = a.clone();
    for (int i = 0; i < 100; i++) copy[(i + 37) % 100] = a[i];
    verify(copy);
  }

  @Test
  void largeCourseScanRemainsLinear() {
    int n = 200000;
    int[] a = new int[n];
    for (int i = 0; i < n; i++) a[(i + 12345) % n] = i;
    assertTrue(SortedRotationPractice.check(a));
    a[0] = Integer.MIN_VALUE;
    assertFalse(SortedRotationPractice.check(a));
  }

  @Test
  void nullAndEmptyAreDifferentFailures() {
    assertThrows(NullPointerException.class, () -> SortedRotationPractice.check(null));
    assertThrows(NullPointerException.class, () -> SortedRotationPractice.byEveryCut(null));
    assertThrows(IllegalArgumentException.class, () -> SortedRotationPractice.check(new int[0]));
    assertThrows(
        IllegalArgumentException.class, () -> SortedRotationPractice.byEveryCut(new int[0]));
  }

  @Test
  void recognitionNeverRearrangesTheInput() {
    for (int[] a :
        new int[][] {
          {3, 4, 1, 2}, {2, 1, 3, 4}, {4, 4, 4}, {Integer.MAX_VALUE, 0, Integer.MIN_VALUE}
        }) {
      int[] before = a.clone();
      SortedRotationPractice.check(a);
      SortedRotationPractice.byEveryCut(a);
      assertArrayEquals(before, a);
    }
  }
}
