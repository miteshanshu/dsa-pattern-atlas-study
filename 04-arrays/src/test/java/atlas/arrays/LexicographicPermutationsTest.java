package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.TreeSet;
import org.junit.jupiter.api.Test;

class LexicographicPermutationsTest {
  @Test
  void officialArrayExamplesUseOrdinaryInstanceAdapter() {
    var adapter = new atlas.arrays.adapters.nextpermutation.Solution();
    int[][] inputs = {{1, 2, 3}, {3, 2, 1}, {1, 1, 5}};
    int[][] expected = {{1, 3, 2}, {1, 2, 3}, {1, 5, 1}};
    for (int i = 0; i < inputs.length; i++) {
      adapter.nextPermutation(inputs[i]);
      assertArrayEquals(expected[i], inputs[i]);
    }
  }

  @Test
  void officialDecimalExamplesUseOrdinaryInstanceAdapter() {
    var adapter = new atlas.arrays.adapters.nextgreaterdecimal.Solution();
    assertEquals(21, adapter.nextGreaterElement(12));
    assertEquals(-1, adapter.nextGreaterElement(21));
  }

  @Test
  void emptyAndSingletonHaveNoStrictSuccessor() {
    check(new int[] {}, new int[] {}, false, true);
    check(new int[] {7}, new int[] {7}, false, true);
  }

  @Test
  void maximumWrapsAndFalseDoesNotMeanNoMutation() {
    check(new int[] {3, 2, 1}, new int[] {1, 2, 3}, false, true);
    check(new int[] {3, 3, 1, 1}, new int[] {1, 1, 3, 3}, false, true);
    check(new int[] {2, 2, 2}, new int[] {2, 2, 2}, false, true);
  }

  @Test
  void strictSuccessorAndRightmostEqualCopyAreBothNeeded() {
    check(new int[] {1, 3, 3, 2}, new int[] {2, 1, 3, 3}, true, true);
    check(new int[] {1, 3, 2, 2}, new int[] {2, 1, 2, 3}, true, true);
    check(new int[] {1, 5, 1}, new int[] {5, 1, 1}, true, true);
    check(new int[] {2, 1, 3}, new int[] {2, 3, 1}, true, true);
  }

  @Test
  void signedFullIntOrderNeverUsesSubtraction() {
    check(
        new int[] {Integer.MIN_VALUE, 0, Integer.MAX_VALUE},
        new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE, 0},
        true,
        true);
    check(
        new int[] {Integer.MAX_VALUE, 0, Integer.MIN_VALUE},
        new int[] {Integer.MIN_VALUE, 0, Integer.MAX_VALUE},
        false,
        true);
  }

  @Test
  void everyTernaryMultisetThroughLengthSevenMatchesSortedOracle() {
    for (int n = 0; n <= 7; n++) {
      for (int minus = 0; minus <= n; minus++) {
        for (int zero = 0; zero <= n - minus; zero++) {
          int[] multiset = new int[n];
          Arrays.fill(multiset, 0, minus, -1);
          Arrays.fill(multiset, minus + zero, n, 1);
          List<int[]> orders = uniqueSortedOrders(multiset);
          for (int i = 0; i < orders.size(); i++) {
            check(
                orders.get(i), orders.get((i + 1) % orders.size()), i + 1 < orders.size(), n <= 5);
          }
        }
      }
    }
  }

  @Test
  void seededFullIntArraysMatchIndependentEnumerationOracle() {
    Random random = new Random(190419);
    for (int trial = 0; trial < 140; trial++) {
      int[] a = new int[random.nextInt(8)];
      for (int i = 0; i < a.length; i++) a[i] = random.nextInt();
      List<int[]> orders = uniqueSortedOrders(a);
      int at = locate(orders, a);
      check(a, orders.get((at + 1) % orders.size()), at + 1 < orders.size(), a.length <= 5);
    }
  }

  @Test
  void seededLargeDuplicateArraysMatchGeneralSortAlternative() {
    Random random = new Random(190420);
    for (int trial = 0; trial < 800; trial++) {
      int[] a = new int[random.nextInt(201)];
      for (int i = 0; i < a.length; i++) a[i] = random.nextInt(9) - 4;
      int[] before = a.clone();
      int[] b = a.clone();
      assertEquals(
          LexicographicPermutations.nextWithSuffixSort(a),
          LexicographicPermutations.nextInPlace(b));
      assertArrayEquals(a, b);
      int[] sortedBefore = before.clone();
      int[] sortedAfter = b.clone();
      Arrays.sort(sortedBefore);
      Arrays.sort(sortedAfter);
      assertArrayEquals(sortedBefore, sortedAfter);
    }
  }

  @Test
  void wholeDistinctAndDuplicateCyclesReturnToMinimumOnce() {
    for (int[] seed : new int[][] {{0, 1, 2, 3, 4, 5}, {1, 1, 2, 2, 3}, {4, 4}}) {
      List<int[]> orders = uniqueSortedOrders(seed);
      int[] a = orders.get(0).clone();
      for (int i = 0; i < orders.size(); i++) {
        assertArrayEquals(orders.get(i), a);
        assertEquals(i + 1 < orders.size(), LexicographicPermutations.nextInPlace(a));
      }
      assertArrayEquals(orders.get(0), a);
    }
  }

  @Test
  void enumerationLimitAndNullRejectBeforeMutation() {
    int[] tooLong = {8, 7, 6, 5, 4, 3, 2, 1, 0};
    int[] before = tooLong.clone();
    assertThrows(
        IllegalArgumentException.class, () -> LexicographicPermutations.nextByEnumeration(tooLong));
    assertArrayEquals(before, tooLong);
    assertThrows(NullPointerException.class, () -> LexicographicPermutations.nextInPlace(null));
    assertThrows(
        NullPointerException.class, () -> LexicographicPermutations.nextWithSuffixSort(null));
    assertThrows(
        NullPointerException.class, () -> LexicographicPermutations.nextByEnumeration(null));
    int[] eight = {1, 1, 1, 1, 1, 1, 1, 2};
    int[] expected = {1, 1, 1, 1, 1, 1, 2, 1};
    assertTrue(LexicographicPermutations.nextByEnumeration(eight));
    assertArrayEquals(expected, eight);
  }

  @Test
  void officialArrayMaximumLengthAndAllEqualInputs() {
    int[] a = new int[100];
    for (int i = 0; i < a.length; i++) a[i] = 100 - i;
    assertFalse(LexicographicPermutations.nextInPlace(a));
    for (int i = 0; i < a.length; i++) assertEquals(i + 1, a[i]);
    Arrays.fill(a, 100);
    assertFalse(LexicographicPermutations.nextInPlace(a));
    for (int value : a) assertEquals(100, value);
  }

  @Test
  void decimalLimitsZerosAndNoWrap() {
    assertEquals(201, LexicographicPermutations.nextGreaterDecimal(120));
    assertEquals(1010, LexicographicPermutations.nextGreaterDecimal(1001));
    assertEquals(-1, LexicographicPermutations.nextGreaterDecimal(10));
    assertEquals(-1, LexicographicPermutations.nextGreaterDecimal(111));
    assertEquals(Integer.MAX_VALUE, LexicographicPermutations.nextGreaterDecimal(2147483476));
    assertEquals(-1, LexicographicPermutations.nextGreaterDecimal(Integer.MAX_VALUE));
    assertEquals(-1, LexicographicPermutations.nextGreaterDecimal(1999999999));
    assertThrows(
        IllegalArgumentException.class, () -> LexicographicPermutations.nextGreaterDecimal(0));
    assertThrows(
        IllegalArgumentException.class, () -> LexicographicPermutations.nextGreaterDecimal(-1));
  }

  @Test
  void seededDecimalInputsMatchIndependentDigitPermutationOracle() {
    Random random = new Random(55631);
    for (int trial = 0; trial < 400; trial++) {
      int number = 1 + random.nextInt(999999);
      int[] digits = Integer.toString(number).chars().map(c -> c - '0').toArray();
      long best = Long.MAX_VALUE;
      for (int[] order : uniqueSortedOrders(digits)) {
        long candidate = 0;
        for (int d : order) candidate = candidate * 10 + d;
        if (candidate > number && candidate <= Integer.MAX_VALUE) best = Math.min(best, candidate);
      }
      assertEquals(
          best == Long.MAX_VALUE ? -1 : (int) best,
          LexicographicPermutations.nextGreaterDecimal(number));
    }
  }

  private static void check(int[] input, int[] expected, boolean advanced, boolean baseline) {
    int[] snapshot = input.clone();
    int[] optimized = input.clone();
    int[] sorted = input.clone();
    assertEquals(advanced, LexicographicPermutations.nextInPlace(optimized));
    assertArrayEquals(expected, optimized);
    assertEquals(advanced, LexicographicPermutations.nextWithSuffixSort(sorted));
    assertArrayEquals(expected, sorted);
    if (baseline) {
      int[] exhaustive = input.clone();
      assertEquals(advanced, LexicographicPermutations.nextByEnumeration(exhaustive));
      assertArrayEquals(expected, exhaustive);
    }
    assertArrayEquals(snapshot, input);
  }

  // Oracle generates by index selection, never by the pivot or reverse algorithm.
  private static List<int[]> uniqueSortedOrders(int[] values) {
    TreeSet<int[]> sorted = new TreeSet<>(Arrays::compare);
    collect(values, new boolean[values.length], new int[values.length], 0, sorted);
    return new ArrayList<>(sorted);
  }

  private static void collect(
      int[] values, boolean[] used, int[] out, int at, TreeSet<int[]> sorted) {
    if (at == out.length) {
      sorted.add(out.clone());
      return;
    }
    TreeSet<Integer> selectedAtThisDepth = new TreeSet<>();
    for (int i = 0; i < values.length; i++) {
      if (!used[i] && selectedAtThisDepth.add(values[i])) {
        used[i] = true;
        out[at] = values[i];
        collect(values, used, out, at + 1, sorted);
        used[i] = false;
      }
    }
  }

  private static int locate(List<int[]> orders, int[] input) {
    for (int i = 0; i < orders.size(); i++) if (Arrays.equals(orders.get(i), input)) return i;
    throw new AssertionError("oracle lost input");
  }
}
