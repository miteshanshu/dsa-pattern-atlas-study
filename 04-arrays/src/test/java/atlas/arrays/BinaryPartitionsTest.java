package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class BinaryPartitionsTest {
  @Test
  void inwardBoundaryAndPermutationAreSeparateChecks() {
    int[] a = {3, 1, 2, 4};
    assertEquals(2, BinaryPartitions.evensFirstInPlace(a));
    assertArrayEquals(new int[] {4, 2, 1, 3}, a);
    verifyPartition(a, 2, true);
    int[] b = {3, 5, 7, 2};
    assertEquals(1, BinaryPartitions.evensFirstInPlace(b));
    verifyPartition(b, 1, true);
  }

  @Test
  void sameDirectionKeepsSelectedEncounterOrderButNotTheOtherGroup() {
    int[] a = {1, 2, -1, -2};
    assertEquals(2, BinaryPartitions.negativesFirstInPlace(a));
    assertArrayEquals(new int[] {-1, -2, 1, 2}, a);
    int[] b = {1, -1, 2, -2};
    assertEquals(2, BinaryPartitions.negativesFirstInPlace(b));
    assertArrayEquals(new int[] {-1, -2, 2, 1}, b);
  }

  @Test
  void zeroAndNegativeParityUseExplicitPolicies() {
    int[] a = {Integer.MIN_VALUE, -3, -2, -1, 0, Integer.MAX_VALUE};
    assertEquals(3, BinaryPartitions.evensFirstInPlace(a));
    verifyPartition(a, 3, true);
    int[] b = {0, -1, Integer.MIN_VALUE, 0, 3};
    assertEquals(2, BinaryPartitions.negativesFirstInPlace(b));
    verifyPartition(b, 2, false);
    assertEquals(-1, -3 % 2);
    assertEquals(1, -3 & 1);
  }

  @Test
  void stableCopyDoesNotAliasAndKeepsBothGroups() {
    int[] a = {3, 1, 2, 4, -3, -2, 0};
    int[] before = a.clone();
    int[] result = BinaryPartitions.stableEvensFirstCopy(a);
    assertArrayEquals(new int[] {2, 4, -2, 0, 3, 1, -3}, result);
    assertArrayEquals(before, a);
    assertNotSame(a, result);
    result[0] = 99;
    assertArrayEquals(before, a);
  }

  @Test
  void emptySingletonAndOneGroupBoundariesAreValid() {
    assertEquals(0, BinaryPartitions.evensFirstInPlace(new int[0]));
    assertEquals(0, BinaryPartitions.evensFirstInPlace(new int[] {3}));
    assertEquals(1, BinaryPartitions.evensFirstInPlace(new int[] {0}));
    assertEquals(3, BinaryPartitions.evensFirstInPlace(new int[] {2, 4, 6}));
    assertEquals(0, BinaryPartitions.negativesFirstInPlace(new int[] {0, 1, 2}));
    assertEquals(2, BinaryPartitions.negativesFirstInPlace(new int[] {-1, -2}));
    int[] a = {};
    assertNotSame(a, BinaryPartitions.stableEvensFirstCopy(a));
  }

  @Test
  void exhaustiveShortInputsMatchIndependentFiltersAndSortedMultisets() {
    for (int n = 0; n <= 7; n++) {
      int count = (int) Math.pow(5, n);
      for (int state = 0; state < count; state++) {
        int[] a = new int[n];
        int code = state;
        for (int i = 0; i < n; i++) {
          a[i] = code % 5 - 2;
          code /= 5;
        }
        check(a);
      }
    }
  }

  @Test
  void seededFullIntInputsMatchIndependentOracles() {
    Random random = new Random(431905);
    for (int trial = 0; trial < 1500; trial++) {
      int[] a = new int[random.nextInt(90)];
      for (int i = 0; i < a.length; i++) a[i] = random.nextInt();
      check(a);
    }
  }

  @Test
  void stableAlternationKeepsEachSignSequenceAndInput() {
    int[] a = {3, 1, -2, -5, 2, -4};
    int[] before = a.clone();
    int[] result = StableSignAlternation.positiveFirstCopy(a);
    assertArrayEquals(new int[] {3, -2, 1, -5, 2, -4}, result);
    assertArrayEquals(before, a);
    assertNotSame(a, result);
    assertArrayEquals(
        new int[] {Integer.MAX_VALUE, Integer.MIN_VALUE},
        StableSignAlternation.positiveFirstCopy(new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE}));
    int[] empty = {};
    assertNotSame(empty, StableSignAlternation.positiveFirstCopy(empty));
  }

  @Test
  void invalidAlternationRejectsWithoutChangingInput() {
    for (int[] a : new int[][] {{1}, {1, 0}, {1, 2}, {-1, -2}, {1, -1, 2, 0}}) {
      int[] before = a.clone();
      assertThrows(
          IllegalArgumentException.class, () -> StableSignAlternation.positiveFirstCopy(a));
      assertArrayEquals(before, a);
    }
    assertThrows(NullPointerException.class, () -> BinaryPartitions.evensFirstInPlace(null));
    assertThrows(NullPointerException.class, () -> BinaryPartitions.negativesFirstInPlace(null));
    assertThrows(NullPointerException.class, () -> BinaryPartitions.stableEvensFirstCopy(null));
    assertThrows(NullPointerException.class, () -> StableSignAlternation.positiveFirstCopy(null));
  }

  @Test
  void seededBalancedSignsMatchTwoIndependentQueues() {
    Random random = new Random(2149);
    var adapter = new atlas.arrays.adapters.signarrange.Solution();
    for (int trial = 0; trial < 1200; trial++) {
      int half = random.nextInt(80);
      int[] a = new int[2 * half];
      for (int i = 0; i < half; i++) {
        a[i] = 1 + random.nextInt(Integer.MAX_VALUE - 1);
        a[i + half] = -1 - random.nextInt(Integer.MAX_VALUE);
      }
      for (int i = a.length - 1; i > 0; i--) {
        int j = random.nextInt(i + 1), held = a[i];
        a[i] = a[j];
        a[j] = held;
      }
      List<Integer> pos = new ArrayList<>(), neg = new ArrayList<>();
      for (int value : a)
        if (value > 0) pos.add(value);
        else neg.add(value);
      int[] expected = new int[a.length];
      for (int i = 0; i < half; i++) {
        expected[2 * i] = pos.get(i);
        expected[2 * i + 1] = neg.get(i);
      }
      int[] before = a.clone();
      assertArrayEquals(expected, StableSignAlternation.positiveFirstCopy(a));
      assertArrayEquals(expected, adapter.rearrangeArray(a));
      assertArrayEquals(before, a);
    }
  }

  @Test
  void fourOfficialExamplesAreCheckedByTheirActualOutputContracts() {
    var parity = new atlas.arrays.adapters.paritypartition.Solution();
    int[] a = {3, 1, 2, 4};
    assertSame(a, parity.sortArrayByParity(a));
    verifyPartition(a, 2, true);
    assertArrayEquals(new int[] {1, 2, 3, 4}, sorted(a));
    assertArrayEquals(new int[] {0}, parity.sortArrayByParity(new int[] {0}));
    var signs = new atlas.arrays.adapters.signarrange.Solution();
    assertArrayEquals(
        new int[] {3, -2, 1, -5, 2, -4}, signs.rearrangeArray(new int[] {3, 1, -2, -5, 2, -4}));
    assertArrayEquals(new int[] {1, -1}, signs.rearrangeArray(new int[] {-1, 1}));
  }

  @Test
  void largeGroupsStillPreservePermutationAndStableOrder() {
    int[] a = new int[200000];
    for (int i = 0; i < a.length; i++) a[i] = i % 2 == 0 ? i + 1 : -i;
    assertArrayEquals(a, StableSignAlternation.positiveFirstCopy(a));
    int[] b = a.clone();
    int boundary = BinaryPartitions.negativesFirstInPlace(b);
    assertEquals(100000, boundary);
    verifyPartition(b, boundary, false);
    assertArrayEquals(sorted(a), sorted(b));
  }

  private static void check(int[] original) {
    List<Integer> evens = new ArrayList<>(),
        odds = new ArrayList<>(),
        negatives = new ArrayList<>();
    for (int value : original) {
      if (value % 2 == 0) evens.add(value);
      else odds.add(value);
      if (value < 0) negatives.add(value);
    }
    int[] a = original.clone();
    int boundary = BinaryPartitions.evensFirstInPlace(a);
    assertEquals(evens.size(), boundary);
    verifyPartition(a, boundary, true);
    assertArrayEquals(sorted(original), sorted(a));
    a = original.clone();
    boundary = BinaryPartitions.negativesFirstInPlace(a);
    assertEquals(negatives.size(), boundary);
    verifyPartition(a, boundary, false);
    for (int i = 0; i < boundary; i++) assertEquals(negatives.get(i).intValue(), a[i]);
    assertArrayEquals(sorted(original), sorted(a));
    evens.addAll(odds);
    int[] stable = BinaryPartitions.stableEvensFirstCopy(original);
    for (int i = 0; i < stable.length; i++) assertEquals(evens.get(i).intValue(), stable[i]);
    int[] adapter = original.clone();
    new atlas.arrays.adapters.paritypartition.Solution().sortArrayByParity(adapter);
    verifyPartition(adapter, (int) Arrays.stream(original).filter(x -> x % 2 == 0).count(), true);
    assertArrayEquals(sorted(original), sorted(adapter));
  }

  private static int[] sorted(int[] a) {
    int[] b = a.clone();
    Arrays.sort(b);
    return b;
  }

  private static void verifyPartition(int[] a, int boundary, boolean parity) {
    for (int i = 0; i < a.length; i++)
      assertEquals(i < boundary, parity ? a[i] % 2 == 0 : a[i] < 0);
  }
}
