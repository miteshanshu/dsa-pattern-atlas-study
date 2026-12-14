package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class DistinctPrefixesTest {
  private interface Mutator {
    int apply(int[] a, int from, int to);
  }

  private static final Mutator[] ARBITRARY = {
    DistinctPrefixes::stableByPrefixScan, DistinctPrefixes::stableByHash
  };

  private static int[] expected(int[] a, int from, int to) {
    List<Integer> output = new ArrayList<>();
    for (int i = from; i < to; i++) {
      boolean found = false;
      for (int value : output)
        if (value == a[i]) {
          found = true;
          break;
        }
      if (!found) output.add(a[i]);
    }
    return output.stream().mapToInt(Integer::intValue).toArray();
  }

  private static void mutation(Mutator method, int[] original, int from, int to) {
    int[] a = original.clone();
    int[] answer = expected(original, from, to);
    int end = method.apply(a, from, to);
    assertEquals(from + answer.length, end);
    assertArrayEquals(answer, Arrays.copyOfRange(a, from, end));
    assertArrayEquals(Arrays.copyOfRange(original, 0, from), Arrays.copyOfRange(a, 0, from));
    assertArrayEquals(
        Arrays.copyOfRange(original, to, original.length), Arrays.copyOfRange(a, to, a.length));
  }

  @Test
  void everySmallArrayAndEveryRangeAgainstIndependentStableOracle() {
    for (int n = 0, ways = 1; n <= 7; n++, ways *= 3) {
      for (int code = 0; code < ways; code++) {
        int[] a = new int[n];
        int bits = code;
        for (int i = 0; i < n; i++) {
          a[i] = bits % 3 - 1;
          bits /= 3;
        }
        for (int from = 0; from <= n; from++)
          for (int to = from; to <= n; to++) {
            for (Mutator m : ARBITRARY) mutation(m, a, from, to);
            int[] copy = a.clone();
            assertArrayEquals(expected(a, from, to), DistinctPrefixes.stableCopy(a, from, to));
            assertArrayEquals(copy, a);
            int[] sorted = a.clone();
            Arrays.sort(sorted, from, to);
            mutation(DistinctPrefixes::sortedUnique, sorted, from, to);
          }
      }
    }
  }

  @Test
  void seededFullIntegerInputsAndRanges() {
    Random random = new Random(40823);
    for (int trial = 0; trial < 2000; trial++) {
      int[] a = new int[random.nextInt(90)];
      for (int i = 0; i < a.length; i++)
        a[i] = random.nextBoolean() ? random.nextInt(7) - 3 : random.nextInt();
      int from = random.nextInt(a.length + 1), to = from + random.nextInt(a.length - from + 1);
      for (Mutator m : ARBITRARY) mutation(m, a, from, to);
      assertArrayEquals(expected(a, from, to), DistinctPrefixes.stableCopy(a, from, to));
      Arrays.sort(a, from, to);
      mutation(DistinctPrefixes::sortedUnique, a, from, to);
    }
  }

  @Test
  void nullAndAllBadEndpointsFailBeforeWrites() {
    Mutator[] methods = {
      DistinctPrefixes::stableByPrefixScan,
      DistinctPrefixes::stableByHash,
      DistinctPrefixes::sortedUnique
    };
    for (Mutator m : methods) {
      assertThrows(NullPointerException.class, () -> m.apply(null, 0, 0));
      for (int[] range :
          new int[][] {{-1, 2}, {0, 4}, {2, 1}, {Integer.MIN_VALUE, 2}, {0, Integer.MAX_VALUE}}) {
        int[] a = {3, 1, 2}, before = a.clone();
        assertThrows(IndexOutOfBoundsException.class, () -> m.apply(a, range[0], range[1]));
        assertArrayEquals(before, a);
      }
    }
    assertThrows(NullPointerException.class, () -> DistinctPrefixes.stableCopy(null, 0, 0));
    int[] a = {3, 1, 2};
    assertThrows(IndexOutOfBoundsException.class, () -> DistinctPrefixes.stableCopy(a, 2, 1));
    assertArrayEquals(new int[] {3, 1, 2}, a);
  }

  @Test
  void descendingPairNearEndRejectsBeforeAnyCompaction() {
    for (int[] a : new int[][] {{1, 1, 2, 2, 0}, {Integer.MAX_VALUE, Integer.MIN_VALUE}, {2, 1}}) {
      int[] before = a.clone();
      assertThrows(
          IllegalArgumentException.class, () -> DistinctPrefixes.sortedUnique(a, 0, a.length));
      assertArrayEquals(before, a);
    }
  }

  @Test
  void onlySelectedRangeNeedsToBeSorted() {
    mutation(DistinctPrefixes::sortedUnique, new int[] {99, -3, -3, 1, 1, 4, -99}, 1, 6);
    assertEquals(2, DistinctPrefixes.sortedUnique(new int[] {9, 8, 7}, 2, 2));
  }

  @Test
  void separatedRepeatsRequireMembershipNotAdjacentRunComparison() {
    int[] a = {1, 2, 1};
    for (Mutator m : ARBITRARY) mutation(m, a, 0, a.length);
    assertArrayEquals(new int[] {1, 2}, DistinctPrefixes.stableCopy(a, 0, a.length));
  }

  @Test
  void fullSignedExtremesZeroAndStableFirstOrder() {
    int[] a = {
      Integer.MAX_VALUE, 0, Integer.MIN_VALUE, 0, Integer.MAX_VALUE, -1, Integer.MIN_VALUE
    };
    for (Mutator m : ARBITRARY) mutation(m, a, 0, a.length);
    assertArrayEquals(
        new int[] {Integer.MAX_VALUE, 0, Integer.MIN_VALUE, -1},
        DistinctPrefixes.stableCopy(a, 0, a.length));
  }

  @Test
  void returnedArraysAreFreshForEmptyAndNonemptyResults() {
    int[] a = {7, 7};
    int[] first = DistinctPrefixes.stableCopy(a, 0, 2),
        second = DistinctPrefixes.stableCopy(a, 0, 2);
    assertNotSame(a, first);
    assertNotSame(first, second);
    first[0] = 9;
    assertEquals(7, second[0]);
    assertArrayEquals(new int[] {7, 7}, a);
    assertNotSame(DistinctPrefixes.stableCopy(a, 1, 1), DistinctPrefixes.stableCopy(a, 1, 1));
  }

  @Test
  void aliasesSeeOnlyAllowedMutationAndEndIsAbsolute() {
    int[] a = {90, 4, 4, 2, 4, 80}, alias = a;
    assertEquals(3, DistinctPrefixes.stableByHash(a, 1, 5));
    assertEquals(4, alias[1]);
    assertEquals(2, alias[2]);
    assertEquals(90, alias[0]);
    assertEquals(80, alias[5]);
  }

  @Test
  void largeLinearHashAndSortedFixtures() {
    int n = 200000;
    int[] a = new int[n];
    for (int i = 0; i < n; i++) a[i] = i % 1000;
    assertEquals(1000, DistinctPrefixes.stableByHash(a, 0, n));
    for (int i = 0; i < 1000; i++) assertEquals(i, a[i]);
    for (int i = 0; i < n; i++) a[i] = i / 2;
    assertEquals(n / 2, DistinctPrefixes.sortedUnique(a, 0, n));
    for (int i = 0; i < n / 2; i++) assertEquals(i, a[i]);
  }
}
