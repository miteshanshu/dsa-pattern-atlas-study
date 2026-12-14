package atlas.complexity;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class ComplexityPatternsTest {
  @Test
  void firstMatchAtFront() {
    assertEquals(
        new BoundPatterns.ScanResult(0, 1), BoundPatterns.findFirst(new int[] {4, 4, 1}, 4));
  }

  @Test
  void firstMatchAtBack() {
    assertEquals(
        new BoundPatterns.ScanResult(2, 3), BoundPatterns.findFirst(new int[] {2, 3, 4}, 4));
  }

  @Test
  void absentScansAll() {
    assertEquals(
        new BoundPatterns.ScanResult(-1, 3), BoundPatterns.findFirst(new int[] {2, 3, 4}, 7));
  }

  @Test
  void emptySearchHasNoEqualityTests() {
    assertEquals(new BoundPatterns.ScanResult(-1, 0), BoundPatterns.findFirst(new int[0], 7));
  }

  @Test
  void nullSearchFailsExplicitly() {
    assertThrows(NullPointerException.class, () -> BoundPatterns.findFirst(null, 7));
  }

  @Test
  void uniformSuccessfulSearchCountMatchesTheDerivedMean() {
    for (int n = 1; n <= 100; n++) {
      int[] a = new int[n];
      for (int i = 0; i < n; i++) a[i] = i;
      long comparisons = 0;
      for (int i = 0; i < n; i++) comparisons += BoundPatterns.findFirst(a, i).comparisons();
      assertEquals((long) n * (n + 1) / 2, comparisons);
      assertEquals((n + 1) / 2.0, (double) comparisons / n);
    }
  }

  @Test
  void countEveryOccurrence() {
    assertEquals(3, BoundPatterns.countMatches(new int[] {-1, 7, -1, 4, -1}, -1));
    assertEquals(0, BoundPatterns.countMatches(new int[0], -1));
  }

  @Test
  void countRejectsNull() {
    assertThrows(NullPointerException.class, () -> BoundPatterns.countMatches(null, 1));
  }

  @Test
  void directIndexHasASeparateContractFromSearch() {
    assertEquals(-8, BoundPatterns.readAt(new int[] {5, -8, 2}, 1));
  }

  @Test
  void directIndexBoundsAreChecked() {
    assertThrows(IndexOutOfBoundsException.class, () -> BoundPatterns.readAt(new int[0], 0));
    assertThrows(IndexOutOfBoundsException.class, () -> BoundPatterns.readAt(new int[] {1}, -1));
    assertThrows(NullPointerException.class, () -> BoundPatterns.readAt(null, 0));
  }

  @Test
  void enumerationMatchesFormulaForManySizes() {
    for (int n = 0; n <= 150; n++)
      assertEquals(BoundPatterns.pairCountFormula(n), BoundPatterns.pairLoopCount(n));
  }

  @Test
  void formulasPromoteBeforeOverflow() {
    assertEquals(2305843005992468481L, BoundPatterns.pairCountFormula(Integer.MAX_VALUE));
    assertEquals(2305843008139952128L, BoundPatterns.consecutiveSum(Integer.MAX_VALUE));
  }

  @Test
  void sumFormulaMatchesIndependentSmallLoop() {
    long sum = 0;
    for (int n = 0; n < 500; n++) {
      sum += n;
      assertEquals(sum, BoundPatterns.consecutiveSum(n));
    }
  }

  @Test
  void negativeSizesRejected() {
    assertThrows(IllegalArgumentException.class, () -> BoundPatterns.pairLoopCount(-1));
    assertThrows(IllegalArgumentException.class, () -> BoundPatterns.pairCountFormula(-1));
    assertThrows(IllegalArgumentException.class, () -> BoundPatterns.consecutiveSum(-1));
    assertThrows(IllegalArgumentException.class, () -> BoundPatterns.halvingSteps(-1));
  }

  @Test
  void halvingIncludesTheLastPositiveState() {
    assertEquals(0, BoundPatterns.halvingSteps(0));
    assertEquals(1, BoundPatterns.halvingSteps(1));
    assertEquals(3, BoundPatterns.halvingSteps(7));
    assertEquals(4, BoundPatterns.halvingSteps(8));
    assertEquals(31, BoundPatterns.halvingSteps(Integer.MAX_VALUE));
  }

  @Test
  void binarySearchFoundMissingAndEmpty() {
    assertEquals(2, SearchAndSortPatterns.binarySearch(new int[] {-2, 0, 4, 9}, 4));
    assertEquals(-1, SearchAndSortPatterns.binarySearch(new int[] {-2, 0, 4, 9}, 3));
    assertEquals(-1, SearchAndSortPatterns.binarySearch(new int[0], 3));
  }

  @Test
  void binarySearchHandlesExtremesAndDuplicates() {
    int[] a = {Integer.MIN_VALUE, 1, 1, Integer.MAX_VALUE};
    assertEquals(0, SearchAndSortPatterns.binarySearch(a, Integer.MIN_VALUE));
    assertEquals(3, SearchAndSortPatterns.binarySearch(a, Integer.MAX_VALUE));
    assertEquals(1, a[SearchAndSortPatterns.binarySearch(a, 1)]);
  }

  @Test
  void searchAndSortNullPolicy() {
    assertThrows(NullPointerException.class, () -> SearchAndSortPatterns.binarySearch(null, 0));
    assertThrows(NullPointerException.class, () -> SearchAndSortPatterns.mergeSort(null));
    assertThrows(NullPointerException.class, () -> SearchAndSortPatterns.heapSortInPlace(null));
  }

  @Test
  void mergeSortPreservesOriginal() {
    int[] original = {5, -2, 5, 0};
    int[] copy = SearchAndSortPatterns.mergeSort(original);
    assertArrayEquals(new int[] {-2, 0, 5, 5}, copy);
    assertArrayEquals(new int[] {5, -2, 5, 0}, original);
    assertNotSame(original, copy);
  }

  @Test
  void sortBoundaryLengthsAndExtremeIntegers() {
    for (int[] a :
        new int[][] {
          new int[0], {1}, {2, 1}, {3, 2, 1}, {4, 4, 4}, {Integer.MAX_VALUE, 0, Integer.MIN_VALUE}
        }) {
      int[] expected = a.clone();
      Arrays.sort(expected);
      assertArrayEquals(expected, SearchAndSortPatterns.mergeSort(a));
      int[] heap = a.clone();
      SearchAndSortPatterns.heapSortInPlace(heap);
      assertArrayEquals(expected, heap);
    }
  }

  @Test
  void bothSortsMatchJdkOnSeededInputs() {
    Random random = new Random(207);
    for (int n = 0; n < 160; n++)
      for (int round = 0; round < 5; round++) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = random.nextInt(101) - 50;
        int[] expected = a.clone();
        Arrays.sort(expected);
        assertArrayEquals(expected, SearchAndSortPatterns.mergeSort(a));
        int[] heap = a.clone();
        SearchAndSortPatterns.heapSortInPlace(heap);
        assertArrayEquals(expected, heap);
      }
  }

  @Test
  void duplicateMethodsAgreeOnAdversarialInputs() {
    for (int[] a :
        new int[][] {
          new int[0],
          {1},
          {1, 1},
          {-1, 0, 1},
          {5, 2, 3, 5},
          {Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE}
        }) {
      boolean expected = false;
      for (int i = 0; i < a.length; i++)
        for (int j = i + 1; j < a.length; j++) if (a[i] == a[j]) expected = true;
      int[] before = a.clone();
      assertEquals(expected, SearchAndSortPatterns.containsDuplicate(a));
      assertEquals(expected, SearchAndSortPatterns.containsDuplicateSorted(a));
      assertArrayEquals(before, a);
    }
  }

  @Test
  void duplicateMethodsRejectNull() {
    assertThrows(NullPointerException.class, () -> SearchAndSortPatterns.containsDuplicate(null));
    assertThrows(
        NullPointerException.class, () -> SearchAndSortPatterns.containsDuplicateSorted(null));
  }

  @Test
  void allThreeElementSubsetsAppearOnce() {
    List<List<Integer>> result = EnumerationPatterns.subsets(new int[] {-1, 2, 5});
    assertEquals(8, result.size());
    assertEquals(8, new HashSet<>(result).size());
    assertTrue(result.contains(List.of()));
    assertTrue(result.contains(List.of(-1, 2, 5)));
    assertEquals(12, result.stream().mapToInt(List::size).sum());
  }

  @Test
  void subsetCountsAgreeWithIndependentBitmaskOracle() {
    for (int n = 0; n <= 9; n++) {
      int[] a = new int[n];
      for (int i = 0; i < n; i++) a[i] = i;
      Set<List<Integer>> expected = new HashSet<>();
      for (int mask = 0; mask < (1 << n); mask++) {
        List<Integer> row = new ArrayList<>();
        for (int i = 0; i < n; i++) if ((mask & (1 << i)) != 0) row.add(i);
        expected.add(row);
      }
      assertEquals(expected, new HashSet<>(EnumerationPatterns.subsets(a)));
    }
  }

  @Test
  void subsetSnapshotsDoNotAliasTheWorkingPath() {
    List<List<Integer>> rows = EnumerationPatterns.subsets(new int[] {1, 2});
    int before = rows.get(1).size();
    rows.get(0).add(99);
    assertEquals(before, rows.get(1).size());
  }

  @Test
  void permutationsCoverEveryOrdering() {
    List<List<Integer>> result = EnumerationPatterns.permutations(new int[] {1, 2, 3});
    assertEquals(
        Set.of(
            List.of(1, 2, 3),
            List.of(1, 3, 2),
            List.of(2, 1, 3),
            List.of(2, 3, 1),
            List.of(3, 1, 2),
            List.of(3, 2, 1)),
        new HashSet<>(result));
  }

  @Test
  void permutationCountsAndMembershipThroughSevenElements() {
    int factorial = 1;
    for (int n = 0; n <= 7; n++) {
      if (n > 0) factorial *= n;
      int[] a = new int[n];
      Set<Integer> members = new HashSet<>();
      for (int i = 0; i < n; i++) {
        a[i] = i;
        members.add(i);
      }
      List<List<Integer>> rows = EnumerationPatterns.permutations(a);
      assertEquals(factorial, rows.size());
      assertEquals(factorial, new HashSet<>(rows).size());
      for (List<Integer> row : rows) {
        assertEquals(n, row.size());
        assertEquals(members, new HashSet<>(row));
      }
    }
  }

  @Test
  void emptyAndSingletonEnumerationsHaveMathematicalBaseCases() {
    assertEquals(List.of(List.of()), EnumerationPatterns.subsets(new int[0]));
    assertEquals(List.of(List.of()), EnumerationPatterns.permutations(new int[0]));
    assertEquals(List.of(List.of(-3)), EnumerationPatterns.permutations(new int[] {-3}));
  }

  @Test
  void enumerationRejectsDuplicateValuesAndNull() {
    assertThrows(
        IllegalArgumentException.class, () -> EnumerationPatterns.subsets(new int[] {1, 1}));
    assertThrows(
        IllegalArgumentException.class, () -> EnumerationPatterns.permutations(new int[] {1, 1}));
    assertThrows(NullPointerException.class, () -> EnumerationPatterns.subsets(null));
    assertThrows(NullPointerException.class, () -> EnumerationPatterns.permutations(null));
  }

  @Test
  void enumerationLeavesOriginalUnchanged() {
    int[] a = {3, 1, 2};
    EnumerationPatterns.subsets(a);
    EnumerationPatterns.permutations(a);
    assertArrayEquals(new int[] {3, 1, 2}, a);
  }

  @Test
  void powerUsesSingleHalvingRecurrence() {
    for (int base = -3; base <= 3; base++)
      for (int exponent = 0; exponent <= 15; exponent++)
        assertEquals(Math.pow(base, exponent), RecurrencePatterns.powerBySquaring(base, exponent));
  }

  @Test
  void powerBoundaryAndUnsupportedNegativeExponent() {
    assertEquals(1.0, RecurrencePatterns.powerBySquaring(0, 0));
    assertEquals(0.0, RecurrencePatterns.powerBySquaring(0, 3));
    assertEquals(1.0, RecurrencePatterns.powerBySquaring(1, Integer.MAX_VALUE));
    assertThrows(IllegalArgumentException.class, () -> RecurrencePatterns.powerBySquaring(2, -1));
  }

  @Test
  void recursiveSumsMatchAnIterativeOracle() {
    Random random = new Random(821);
    for (int n = 0; n < 150; n++) {
      int[] a = new int[n];
      long expected = 0;
      for (int i = 0; i < n; i++) {
        a[i] = random.nextInt();
        expected += a[i];
      }
      assertEquals(expected, RecurrencePatterns.divideSum(a));
      assertEquals(expected, RecurrencePatterns.linearRecursiveSum(a));
    }
  }

  @Test
  void sumPromotesBeyondIntAndRejectsNull() {
    int[] a = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    assertEquals(4294967294L, RecurrencePatterns.divideSum(a));
    assertEquals(4294967294L, RecurrencePatterns.linearRecursiveSum(a));
    assertThrows(NullPointerException.class, () -> RecurrencePatterns.divideSum(null));
    assertThrows(NullPointerException.class, () -> RecurrencePatterns.linearRecursiveSum(null));
  }

  @Test
  void vectorResizeTraceIsExact() {
    var v = new AmortisedPatterns.IntVector();
    int[] capacities = {1, 2, 4, 4, 8};
    long[] copies = {0, 1, 3, 3, 7};
    for (int i = 0; i < 5; i++) {
      v.append(i + 10);
      assertEquals(capacities[i], v.capacity());
      assertEquals(copies[i], v.copiedElements());
      assertEquals(i + 1, v.size());
    }
    assertArrayEquals(new int[] {10, 11, 12, 13, 14}, v.snapshot());
  }

  @Test
  void vectorAggregateCopiesStayBelowTwiceTheAppendCount() {
    var v = new AmortisedPatterns.IntVector();
    for (int i = 0; i < 10000; i++) {
      v.append(-i);
      assertTrue(v.copiedElements() < 2L * v.size());
      assertEquals(-i, v.get(i));
    }
  }

  @Test
  void vectorBoundsAndIndependentSnapshot() {
    var v = new AmortisedPatterns.IntVector();
    assertThrows(IndexOutOfBoundsException.class, () -> v.get(0));
    v.append(9);
    int[] copy = v.snapshot();
    copy[0] = 1;
    assertEquals(9, v.get(0));
    assertThrows(IndexOutOfBoundsException.class, () -> v.get(-1));
    assertThrows(IndexOutOfBoundsException.class, () -> v.get(1));
  }

  @Test
  void twoStacksPreserveFifoAcrossMixedTransfers() {
    var q = new AmortisedPatterns.TwoStackQueue();
    q.add(10);
    q.add(20);
    assertEquals(10, q.peek());
    assertEquals(2, q.transfers());
    q.add(30);
    assertEquals(10, q.remove());
    assertEquals(20, q.remove());
    assertEquals(30, q.peek());
    assertEquals(3, q.transfers());
    assertEquals(30, q.remove());
    assertTrue(q.isEmpty());
  }

  @Test
  void queueRepeatedPeekDoesNotMoveElementsAgain() {
    var q = new AmortisedPatterns.TwoStackQueue();
    q.add(-1);
    q.add(0);
    for (int i = 0; i < 100; i++) assertEquals(-1, q.peek());
    assertEquals(2, q.transfers());
  }

  @Test
  void emptyQueueOperationsHaveExplicitFailure() {
    var q = new AmortisedPatterns.TwoStackQueue();
    assertTrue(q.isEmpty());
    assertThrows(NoSuchElementException.class, q::remove);
    assertThrows(NoSuchElementException.class, q::peek);
  }

  @Test
  void queueMatchesJdkOnSeededOperationSequences() {
    var actual = new AmortisedPatterns.TwoStackQueue();
    var expected = new ArrayDeque<Integer>();
    var random = new Random(232);
    int inserted = 0;
    for (int step = 0; step < 10000; step++) {
      if (expected.isEmpty() || random.nextBoolean()) {
        int value = random.nextInt();
        actual.add(value);
        expected.addLast(value);
        inserted++;
      } else if (random.nextBoolean())
        assertEquals(expected.removeFirst().intValue(), actual.remove());
      else assertEquals(expected.peekFirst().intValue(), actual.peek());
      assertEquals(expected.isEmpty(), actual.isEmpty());
      assertTrue(actual.transfers() <= inserted);
    }
  }

  @Test
  void reverseHandlesEmptyOddEvenAndExtremes() {
    for (int[] a :
        new int[][] {
          new int[0], {1}, {1, 2}, {1, 2, 3}, {Integer.MIN_VALUE, 0, Integer.MAX_VALUE}
        }) {
      int[] expected = SpacePatterns.reversedCopy(a);
      int[] working = a.clone();
      SpacePatterns.reverseInPlace(working);
      assertArrayEquals(expected, working);
      SpacePatterns.reverseInPlace(working);
      assertArrayEquals(a, working);
    }
  }

  @Test
  void reverseCopyHasNoInputAliasing() {
    int[] a = {1, 2, 3};
    int[] reversed = SpacePatterns.reversedCopy(a);
    reversed[0] = 99;
    assertArrayEquals(new int[] {1, 2, 3}, a);
  }

  @Test
  void reverseRejectsNull() {
    assertThrows(NullPointerException.class, () -> SpacePatterns.reverseInPlace(null));
    assertThrows(NullPointerException.class, () -> SpacePatterns.reversedCopy(null));
  }

  @Test
  void searchPracticeAdapter() {
    assertEquals(1, PracticeAdapters.search(new int[] {2, 5, 8}, 5));
  }

  @Test
  void duplicatePracticeAdapter() {
    assertTrue(PracticeAdapters.containsDuplicate(new int[] {7, 2, 7}));
  }

  @Test
  void sortPracticeAdapterReturnsTheMutatedInput() {
    int[] a = {4, 1, 3, 2};
    assertSame(a, PracticeAdapters.sortArray(a));
    assertArrayEquals(new int[] {1, 2, 3, 4}, a);
  }

  @Test
  void subsetPracticeAdapter() {
    assertEquals(4, PracticeAdapters.subsets(new int[] {2, 5}).size());
  }

  @Test
  void permutationPracticeAdapter() {
    assertEquals(6, PracticeAdapters.permute(new int[] {1, 2, 3}).size());
  }

  @Test
  void queuePracticeAdapterUsesTheRequiredNames() {
    var q = new PracticeAdapters.MyQueue();
    assertTrue(q.empty());
    q.push(4);
    q.push(7);
    assertEquals(4, q.peek());
    assertEquals(4, q.pop());
    assertEquals(7, q.pop());
    assertTrue(q.empty());
  }
}
