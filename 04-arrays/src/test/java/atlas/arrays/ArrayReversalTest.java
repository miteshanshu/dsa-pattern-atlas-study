package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class ArrayReversalTest {
  @Test
  void wholeFreshCopyHasExactMirrorOrder() {
    check(new int[] {9, 2, 7, 4, 5});
  }

  @Test
  void evenOddAndRepeatedPayloads() {
    for (int[] a : new int[][] {{}, {4}, {3, 8}, {1, 2, 3}, {4, 4, 4, 4}, {2, 1, 2, 1}}) check(a);
  }

  @Test
  void everyIntPayloadIsSafeWithoutArithmeticSwapping() {
    check(new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE, -1, 0, Integer.MIN_VALUE});
  }

  @Test
  void aFreshEmptyAndSingletonAreStillSeparateObjects() {
    for (int[] a : new int[][] {{}, {7}}) {
      assertNotSame(a, ArrayReversal.reversedCopy(a));
      assertNotSame(ArrayReversal.reversedCopy(a), ArrayReversal.reversedCopy(a));
    }
  }

  @Test
  void returnedSlotsAndInputSlotsDoNotAlias() {
    int[] a = {3, 8, 1};
    int[] copy = ArrayReversal.reversedCopy(a);
    copy[0] = 99;
    assertArrayEquals(new int[] {3, 8, 1}, a);
    a[0] = -8;
    assertArrayEquals(new int[] {99, 8, 3}, copy);
  }

  @Test
  void subrangeMutationIsVisibleToAliasesAndLeavesOutsideUntouched() {
    int[] a = {9, 2, 7, 4, 5};
    int[] alias = a;
    ArrayReversal.reverseRangeInPlace(a, 1, 4);
    assertSame(a, alias);
    assertArrayEquals(new int[] {9, 4, 7, 2, 5}, alias);
    assertArrayEquals(new int[] {2, 7, 4}, ArrayReversal.copyReversedRange(a, 1, 4));
  }

  @Test
  void emptyRangesAtEveryBoundaryAreLegal() {
    int[] a = {5, 6, 7};
    for (int p = 0; p <= a.length; p++) {
      assertArrayEquals(new int[0], ArrayReversal.copyReversedRange(a, p, p));
      ArrayReversal.reverseRangeInPlace(a, p, p);
      assertArrayEquals(new int[] {5, 6, 7}, a);
    }
    ArrayReversal.reverseRangeInPlace(new int[0], 0, 0);
  }

  @Test
  void invalidCompleteRangesRejectBeforeAnyWrite() {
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
      int[] a = {1, 2, 3};
      assertThrows(
          IndexOutOfBoundsException.class,
          () -> ArrayReversal.reverseRangeInPlace(a, range[0], range[1]));
      assertArrayEquals(new int[] {1, 2, 3}, a);
      assertThrows(
          IndexOutOfBoundsException.class,
          () -> ArrayReversal.copyReversedRange(a, range[0], range[1]));
      assertArrayEquals(new int[] {1, 2, 3}, a);
    }
  }

  @Test
  void nullRejectsForEveryEntry() {
    assertThrows(NullPointerException.class, () -> ArrayReversal.reversedCopy(null));
    assertThrows(NullPointerException.class, () -> ArrayReversal.reverseInPlace(null));
    assertThrows(NullPointerException.class, () -> ArrayReversal.copyReversedRange(null, 0, 0));
    assertThrows(NullPointerException.class, () -> ArrayReversal.reverseRangeInPlace(null, 0, 0));
  }

  @Test
  void exhaustiveTernaryArraysAndAllRanges() {
    int cases = 1, checked = 0;
    for (int n = 0; n <= 7; n++) {
      for (int code = 0; code < cases; code++) {
        int[] a = new int[n];
        int digits = code;
        for (int i = 0; i < n; i++) {
          a[i] = digits % 3 - 1;
          digits /= 3;
        }
        check(a);
        for (int from = 0; from <= n; from++)
          for (int to = from; to <= n; to++) checkRange(a, from, to);
        checked++;
      }
      cases *= 3;
    }
    assertEquals(3280, checked);
  }

  @Test
  void seededFullIntRangesHaveIndependentExpectedResults() {
    Random random = new Random(4050101);
    for (int c = 0; c < 2000; c++) {
      int[] a = random.ints(random.nextInt(101)).toArray();
      check(a);
      int from = random.nextInt(a.length + 1), to = from + random.nextInt(a.length - from + 1);
      checkRange(a, from, to);
    }
  }

  @Test
  void largeLinearWholeAndInteriorCases() {
    int[] a = new int[200000];
    for (int i = 0; i < a.length; i++) a[i] = i;
    check(a);
    checkRange(a, 1, a.length - 2);
  }

  private static int[] oracle(int[] a, int from, int to) {
    List<Integer> list = new ArrayList<>();
    for (int i = from; i < to; i++) list.add(a[i]);
    Collections.reverse(list);
    return list.stream().mapToInt(Integer::intValue).toArray();
  }

  private static void check(int[] original) {
    int[] a = original.clone(), expected = oracle(a, 0, a.length);
    int[] copy = ArrayReversal.reversedCopy(a);
    assertNotSame(a, copy);
    assertArrayEquals(expected, copy);
    assertArrayEquals(original, a);
    ArrayReversal.reverseInPlace(a);
    assertArrayEquals(expected, a);
    ArrayReversal.reverseInPlace(a);
    assertArrayEquals(original, a);
  }

  private static void checkRange(int[] original, int from, int to) {
    int[] a = original.clone(),
        expectedRange = oracle(a, from, to),
        expectedWhole = original.clone();
    System.arraycopy(expectedRange, 0, expectedWhole, from, expectedRange.length);
    int[] copy = ArrayReversal.copyReversedRange(a, from, to);
    assertNotSame(a, copy);
    assertArrayEquals(expectedRange, copy);
    assertArrayEquals(original, a);
    ArrayReversal.reverseRangeInPlace(a, from, to);
    assertArrayEquals(expectedWhole, a);
    ArrayReversal.reverseRangeInPlace(a, from, to);
    assertArrayEquals(original, a);
  }
}
