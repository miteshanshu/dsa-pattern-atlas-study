package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class ZeroCompactionTest {
  @Test
  void exampleRangeKeepsBothSentinels() {
    check(new int[] {90, 0, 4, 0, 2, 7, 0, 80}, 1, 7);
  }

  @Test
  void zeroFreeAllZeroAndSingleton() {
    for (int[] a : new int[][] {{}, {0}, {7}, {0, 0, 0}, {4, 2, 7}, {4, 2, 0, 0}, {0, 4, 0, 2}})
      checkAllRanges(a);
  }

  @Test
  void fullIntPayloadsAreOnlyComparedWithZero() {
    checkAllRanges(new int[] {Integer.MIN_VALUE, 0, Integer.MAX_VALUE, -1, 0, Integer.MIN_VALUE});
  }

  @Test
  void everyEmptyBoundaryIsLegalAndCopyIsFresh() {
    int[] a = {0, 2, 0};
    for (int i = 0; i <= a.length; i++) {
      int[] out = ZeroCompaction.copiedRange(a, i, i);
      assertEquals(0, out.length);
      assertNotSame(out, ZeroCompaction.copiedRange(a, i, i));
      assertEquals(i, ZeroCompaction.byOverwrite(a, i, i));
      assertEquals(i, ZeroCompaction.bySwapping(a, i, i));
      assertEquals(i, ZeroCompaction.byShifting(a, i, i));
    }
    assertArrayEquals(new int[] {0, 2, 0}, a);
  }

  @Test
  void rejectedRangesLeaveAllInputUnchanged() {
    for (int[] range :
        new int[][] {
          {-1, 2},
          {0, 4},
          {2, 1},
          {4, 4},
          {0, -1},
          {Integer.MIN_VALUE, Integer.MAX_VALUE},
          {Integer.MAX_VALUE, Integer.MAX_VALUE}
        }) {
      int[] a = {0, 4, 0};
      assertThrows(
          IndexOutOfBoundsException.class, () -> ZeroCompaction.byOverwrite(a, range[0], range[1]));
      assertThrows(
          IndexOutOfBoundsException.class, () -> ZeroCompaction.bySwapping(a, range[0], range[1]));
      assertThrows(
          IndexOutOfBoundsException.class, () -> ZeroCompaction.byShifting(a, range[0], range[1]));
      assertThrows(
          IndexOutOfBoundsException.class, () -> ZeroCompaction.copiedRange(a, range[0], range[1]));
      assertArrayEquals(new int[] {0, 4, 0}, a);
    }
  }

  @Test
  void nullRejectsAtEveryEntry() {
    assertThrows(NullPointerException.class, () -> ZeroCompaction.byOverwrite(null, 0, 0));
    assertThrows(NullPointerException.class, () -> ZeroCompaction.bySwapping(null, 0, 0));
    assertThrows(NullPointerException.class, () -> ZeroCompaction.byShifting(null, 0, 0));
    assertThrows(NullPointerException.class, () -> ZeroCompaction.copiedRange(null, 0, 0));
  }

  @Test
  void copiedRangeDoesNotShareStorageOrWriteInput() {
    int[] a = {8, 0, 3, 0, 4, 9};
    int[] out = ZeroCompaction.copiedRange(a, 1, 5);
    assertArrayEquals(new int[] {3, 4, 0, 0}, out);
    out[0] = 17;
    assertArrayEquals(new int[] {8, 0, 3, 0, 4, 9}, a);
    a[2] = -8;
    assertArrayEquals(new int[] {17, 4, 0, 0}, out);
  }

  @Test
  void aliasesSeeInPlaceWritesAndBoundaryIsAbsolute() {
    int[] a = {9, 0, 4, 0, 2, 8};
    int[] alias = a;
    assertEquals(3, ZeroCompaction.byOverwrite(a, 1, 5));
    assertSame(a, alias);
    assertArrayEquals(new int[] {9, 4, 2, 0, 0, 8}, alias);
    assertEquals(3, ZeroCompaction.bySwapping(a, 1, 5));
  }

  @Test
  void exhaustiveTernaryInputsAndEveryRange() {
    int cases = 1, checked = 0;
    for (int n = 0; n <= 7; n++) {
      for (int code = 0; code < cases; code++) {
        int[] a = new int[n];
        int digits = code;
        for (int i = 0; i < n; i++) {
          a[i] = digits % 3 - 1;
          digits /= 3;
        }
        checkAllRanges(a);
        checked++;
      }
      cases *= 3;
    }
    assertEquals(3280, checked);
  }

  @Test
  void seededPayloadsAndRandomRanges() {
    Random r = new Random(4072026);
    for (int turn = 0; turn < 3000; turn++) {
      int[] a = new int[r.nextInt(90)];
      for (int i = 0; i < a.length; i++) a[i] = r.nextInt(3) == 0 ? 0 : r.nextInt();
      int from = r.nextInt(a.length + 1), to = from + r.nextInt(a.length - from + 1);
      check(a, from, to);
    }
  }

  @Test
  void largeLinearPathsAndFreshOutputHaveSameStableOrder() {
    int[] a = new int[200000];
    for (int i = 0; i < a.length; i++) a[i] = i % 3 == 0 ? 0 : i + 1;
    int[] expected = oracle(a, 0, a.length), copy = ZeroCompaction.copiedRange(a, 0, a.length);
    assertArrayEquals(expected, copy);
    int[] b = a.clone(), c = a.clone();
    ZeroCompaction.byOverwrite(b, 0, b.length);
    ZeroCompaction.bySwapping(c, 0, c.length);
    assertArrayEquals(expected, b);
    assertArrayEquals(expected, c);
  }

  @Test
  void prefixOnlyAndOppositeEndSwappingAreInsufficient() {
    int[] a = {0, 1, 2};
    ZeroCompaction.bySwapping(a, 0, a.length);
    assertArrayEquals(new int[] {1, 2, 0}, a);
    assertFalse(Arrays.equals(a, new int[] {2, 1, 0}));
    int[] b = {0, 1, 0, 3, 12};
    ZeroCompaction.byOverwrite(b, 0, b.length);
    assertArrayEquals(new int[] {1, 3, 12, 0, 0}, b);
    assertFalse(Arrays.equals(b, new int[] {1, 3, 12, 3, 12}));
  }

  private static void checkAllRanges(int[] a) {
    for (int from = 0; from <= a.length; from++)
      for (int to = from; to <= a.length; to++) check(a, from, to);
  }

  private static int[] oracle(int[] a, int from, int to) {
    List<Integer> kept = new ArrayList<>();
    for (int i = from; i < to; i++) if (a[i] != 0) kept.add(a[i]);
    int[] out = new int[to - from];
    for (int i = 0; i < kept.size(); i++) out[i] = kept.get(i);
    return out;
  }

  private static void check(int[] original, int from, int to) {
    int[] snapshot = original.clone(),
        selected = oracle(original, from, to),
        expected = original.clone();
    System.arraycopy(selected, 0, expected, from, selected.length);
    int count = 0;
    for (int i = from; i < to; i++) if (original[i] != 0) count++;
    int boundary = from + count;
    int[] a = original.clone(), b = original.clone(), c = original.clone();
    assertEquals(boundary, ZeroCompaction.byOverwrite(a, from, to));
    assertEquals(boundary, ZeroCompaction.bySwapping(b, from, to));
    assertEquals(boundary, ZeroCompaction.byShifting(c, from, to));
    assertArrayEquals(expected, a);
    assertArrayEquals(expected, b);
    assertArrayEquals(expected, c);
    assertEquals(boundary, ZeroCompaction.byOverwrite(a, from, to));
    assertArrayEquals(expected, a);
    int[] copy = ZeroCompaction.copiedRange(original, from, to);
    assertArrayEquals(selected, copy);
    assertNotSame(original, copy);
    assertArrayEquals(snapshot, original);
  }
}
