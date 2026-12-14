package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;
import org.junit.jupiter.api.Test;

class CycleDuplicateTest {
  @Test
  void official287Examples() {
    assertEquals(2, CycleDuplicate.findRepeated(new int[] {1, 3, 4, 2, 2}));
    assertEquals(3, CycleDuplicate.findRepeated(new int[] {3, 1, 3, 4, 2}));
    assertEquals(3, CycleDuplicate.findRepeated(new int[] {3, 3, 3, 3, 3}));
  }

  @Test
  void minimalSelfLoop() {
    assertEquals(1, CycleDuplicate.findRepeated(new int[] {1, 1}));
  }

  @Test
  void meetingPointIsNotNecessarilyEntry() {
    // 0,1,3,2,4,2,... ; first meeting is 4, entry is 2.
    assertEquals(2, CycleDuplicate.findRepeated(new int[] {1, 3, 4, 2, 2}));
  }

  @Test
  void zeroAndOutOfRangeRejectedBeforeIndirectRead() {
    for (int[] a : new int[][] {{0, 1}, {1, 2}, {-1, 1}, {1, 1, 3}, {1, 1, 0}})
      assertThrows(IllegalArgumentException.class, () -> CycleDuplicate.findRepeated(a));
  }

  @Test
  void badLengthsAndNull() {
    assertThrows(NullPointerException.class, () -> CycleDuplicate.findRepeated(null));
    assertThrows(IllegalArgumentException.class, () -> CycleDuplicate.findRepeated(new int[0]));
    assertThrows(IllegalArgumentException.class, () -> CycleDuplicate.findRepeated(new int[] {1}));
  }

  @Test
  void exhaustiveAllConstrainedGraphsIncludingSeveralDuplicates() {
    int checked = 0;
    for (int n = 1; n <= 6; n++) {
      int total = 1;
      for (int i = 0; i <= n; i++) total *= n;
      for (int code = 0; code < total; code++) {
        int[] a = new int[n + 1];
        int rest = code;
        for (int i = 0; i < a.length; i++) {
          a[i] = 1 + rest % n;
          rest /= n;
        }
        int[] before = a.clone();
        int found = CycleDuplicate.findRepeated(a);
        int occurrences = 0;
        for (int x : a) if (x == found) occurrences++;
        assertTrue(occurrences >= 2);
        int baseline = CycleDuplicate.byPairs(a);
        int baselineCount = 0;
        for (int x : a) if (x == baseline) baselineCount++;
        assertTrue(baselineCount >= 2);
        assertArrayEquals(before, a);
        checked++;
      }
    }
    assertEquals(296675, checked);
  }

  @Test
  void seededUniqueRepeatedValueWithShuffles() {
    Random r = new Random(4287);
    for (int k = 0; k < 2500; k++) {
      int n = 1 + r.nextInt(100), duplicate = 1 + r.nextInt(n);
      int[] a = new int[n + 1];
      for (int i = 0; i < n; i++) a[i] = i + 1;
      a[n] = duplicate;
      for (int i = a.length - 1; i > 0; i--) {
        int j = r.nextInt(i + 1), v = a[i];
        a[i] = a[j];
        a[j] = v;
      }
      assertEquals(duplicate, CycleDuplicate.findRepeated(a));
      assertEquals(duplicate, CycleDuplicate.byPairs(a));
    }
  }

  @Test
  void officialMaximumLongTailAndCycle() {
    int n = 100000;
    int[] a = new int[n + 1];
    for (int i = 0; i < n; i++) a[i] = i + 1;
    a[n] = 50000;
    assertEquals(50000, CycleDuplicate.findRepeated(a));
    assertEquals(1, a[0]);
    assertEquals(50000, a[n]);
  }

  @Test
  void multipleCopiesOfOnlyRepeatedValue() {
    assertEquals(2, CycleDuplicate.findRepeated(new int[] {2, 2, 2, 2, 2}));
  }
}
