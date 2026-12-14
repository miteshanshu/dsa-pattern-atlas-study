package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class ArrayRangeEditsTest {
  @Test
  void insertsOrderedBlocksWithoutChangingCapacityOrExternalInput() {
    int[] a = {2, 8, 10, 77, 88, 99, 123}, block = {4, 6};
    assertEquals(5, ArrayRangeEdits.insertBlock(a, 3, 1, block));
    assertArrayEquals(new int[] {2, 4, 6, 8, 10, 99, 123}, a);
    assertArrayEquals(new int[] {4, 6}, block);
  }

  @Test
  void everySmallGapAndBlockLengthMatchesList() {
    for (int n = 0; n <= 40; n++)
      for (int gap = 0; gap <= n; gap++)
        for (int length = 0; length <= 5; length++) {
          int[] a = new int[n + length + 2];
          Arrays.fill(a, 333);
          List<Integer> oracle = new ArrayList<>();
          for (int i = 0; i < n; i++) {
            a[i] = i - 20;
            oracle.add(a[i]);
          }
          int[] block = new int[length];
          for (int i = 0; i < length; i++) block[i] = 100 + i;
          for (int i = 0; i < length; i++) oracle.add(gap + i, block[i]);
          int[] original = Arrays.copyOf(a, n);
          int[] fresh = ArrayRangeEdits.insertedCopy(original, gap, block);
          assertArrayEquals(Arrays.copyOf(a, n), original);
          assertEquals(n + length, ArrayRangeEdits.insertBlock(a, n, gap, block));
          assertArrayEquals(
              oracle.stream().mapToInt(Integer::intValue).toArray(), Arrays.copyOf(a, n + length));
          assertArrayEquals(fresh, Arrays.copyOf(a, n + length));
          assertEquals(333, a[n + length]);
          assertEquals(333, a[n + length + 1]);
        }
  }

  @Test
  void everySmallErasureIntervalMatchesListAndClearsExactlyVacatedRange() {
    for (int n = 0; n <= 40; n++)
      for (int from = 0; from <= n; from++)
        for (int to = from; to <= n; to++) {
          int[] a = new int[n + 2];
          Arrays.fill(a, 444);
          List<Integer> oracle = new ArrayList<>();
          for (int i = 0; i < n; i++) {
            a[i] = i - 20;
            oracle.add(a[i]);
          }
          oracle.subList(from, to).clear();
          int k = ArrayRangeEdits.eraseInterval(a, n, from, to);
          assertEquals(oracle.size(), k);
          assertArrayEquals(
              oracle.stream().mapToInt(Integer::intValue).toArray(), Arrays.copyOf(a, k));
          for (int i = k; i < n; i++) assertEquals(0, a[i]);
          assertEquals(444, a[n]);
          assertEquals(444, a[n + 1]);
        }
  }

  @Test
  void mixedEditsMatchIndependentList() {
    Random random = new Random(40262026);
    int[] a = new int[80];
    int size = 0;
    List<Integer> oracle = new ArrayList<>();
    for (int step = 0; step < 6000; step++) {
      if (random.nextBoolean()) {
        int length = random.nextInt(Math.min(5, a.length - size) + 1),
            gap = random.nextInt(size + 1);
        int[] block = new int[length];
        for (int i = 0; i < length; i++) {
          block[i] = random.nextInt();
          oracle.add(gap + i, block[i]);
        }
        size = ArrayRangeEdits.insertBlock(a, size, gap, block);
      } else {
        int from = random.nextInt(size + 1), to = from + random.nextInt(size - from + 1);
        oracle.subList(from, to).clear();
        size = ArrayRangeEdits.eraseInterval(a, size, from, to);
      }
      assertEquals(oracle.size(), size);
      assertArrayEquals(
          oracle.stream().mapToInt(Integer::intValue).toArray(), Arrays.copyOf(a, size));
    }
  }

  @Test
  void invalidInsertionFailsBeforeAnyWrite() {
    int[] a = {4, 8, 12, 17};
    int[] old = a.clone();
    assertThrows(
        IllegalArgumentException.class, () -> ArrayRangeEdits.insertBlock(a, -1, 0, new int[] {1}));
    assertThrows(
        IllegalArgumentException.class, () -> ArrayRangeEdits.insertBlock(a, 5, 0, new int[] {1}));
    assertThrows(
        IndexOutOfBoundsException.class,
        () -> ArrayRangeEdits.insertBlock(a, 3, -1, new int[] {1}));
    assertThrows(
        IndexOutOfBoundsException.class, () -> ArrayRangeEdits.insertBlock(a, 3, 4, new int[] {1}));
    assertThrows(
        IllegalStateException.class, () -> ArrayRangeEdits.insertBlock(a, 3, 1, new int[] {1, 2}));
    assertThrows(
        IllegalStateException.class, () -> ArrayRangeEdits.insertBlock(a, 4, 4, new int[] {1}));
    assertArrayEquals(old, a);
  }

  @Test
  void aliasPolicyIsExplicitAndNonmutating() {
    int[] a = {2, 3, 77, 88};
    int[] before = a.clone();
    assertThrows(IllegalArgumentException.class, () -> ArrayRangeEdits.insertBlock(a, 0, 0, a));
    assertArrayEquals(before, a);
    int[] empty = {};
    assertThrows(
        IllegalArgumentException.class, () -> ArrayRangeEdits.insertBlock(empty, 0, 0, empty));
    assertArrayEquals(
        new int[] {2, 3, 2, 3, 77, 88, 77, 88}, ArrayRangeEdits.insertedCopy(a, 2, a));
    assertArrayEquals(before, a);
  }

  @Test
  void invalidErasureFailsBeforeAnyWrite() {
    int[] a = {2, 4, 6, 8};
    int[] old = a.clone();
    assertThrows(IndexOutOfBoundsException.class, () -> ArrayRangeEdits.eraseInterval(a, 3, -1, 1));
    assertThrows(IndexOutOfBoundsException.class, () -> ArrayRangeEdits.eraseInterval(a, 3, 2, 1));
    assertThrows(IndexOutOfBoundsException.class, () -> ArrayRangeEdits.eraseInterval(a, 3, 0, 4));
    assertThrows(IllegalArgumentException.class, () -> ArrayRangeEdits.eraseInterval(a, 5, 0, 0));
    assertArrayEquals(old, a);
  }

  @Test
  void nullArgumentsAreRejected() {
    assertThrows(
        NullPointerException.class, () -> ArrayRangeEdits.insertBlock(null, 0, 0, new int[0]));
    assertThrows(
        NullPointerException.class, () -> ArrayRangeEdits.insertBlock(new int[0], 0, 0, null));
    assertThrows(
        NullPointerException.class, () -> ArrayRangeEdits.insertedCopy(null, 0, new int[0]));
    assertThrows(
        NullPointerException.class, () -> ArrayRangeEdits.insertedCopy(new int[0], 0, null));
    assertThrows(NullPointerException.class, () -> ArrayRangeEdits.eraseInterval(null, 0, 0, 0));
  }

  @Test
  void emptyEditsAndFreshCopiesHaveDifferentOwnership() {
    int[] a = {2, 4, 99};
    assertEquals(2, ArrayRangeEdits.insertBlock(a, 2, 1, new int[0]));
    assertEquals(2, ArrayRangeEdits.eraseInterval(a, 2, 2, 2));
    assertArrayEquals(new int[] {2, 4, 99}, a);
    int[] copy = ArrayRangeEdits.insertedCopy(a, 3, new int[0]);
    assertNotSame(a, copy);
    assertArrayEquals(a, copy);
    copy[0] = 7;
    assertEquals(2, a[0]);
    assertArrayEquals(new int[] {6}, ArrayRangeEdits.insertedCopy(new int[0], 0, new int[] {6}));
    assertThrows(
        IndexOutOfBoundsException.class, () -> ArrayRangeEdits.insertedCopy(a, 4, new int[0]));
  }

  @Test
  void signedExtremaAreDataNotEmptyMarkers() {
    int[] a = {Integer.MIN_VALUE, Integer.MAX_VALUE, 123};
    assertEquals(3, ArrayRangeEdits.insertBlock(a, 2, 1, new int[] {0}));
    assertArrayEquals(new int[] {Integer.MIN_VALUE, 0, Integer.MAX_VALUE}, a);
    assertEquals(0, ArrayRangeEdits.eraseInterval(a, 3, 0, 3));
    assertArrayEquals(new int[] {0, 0, 0}, a);
  }
}
