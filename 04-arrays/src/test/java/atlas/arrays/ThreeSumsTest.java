package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ThreeSumsTest {
  private static List<ThreeSums.Triple> exactOracle(int[] input, long target) {
    Set<ThreeSums.Triple> found = new HashSet<>();
    for (int i = 0; i < input.length; i++) {
      for (int j = i + 1; j < input.length; j++) {
        for (int k = j + 1; k < input.length; k++) {
          if ((long) input[i] + input[j] + input[k] != target) continue;
          int[] triple = {input[i], input[j], input[k]};
          Arrays.sort(triple);
          found.add(new ThreeSums.Triple(triple[0], triple[1], triple[2]));
        }
      }
    }
    List<ThreeSums.Triple> result = new ArrayList<>(found);
    result.sort(null);
    return List.copyOf(result);
  }

  private static long closestOracle(int[] input, int target) {
    long best = 0;
    long smallestDistance = Long.MAX_VALUE;
    for (int i = 0; i < input.length; i++) {
      for (int j = i + 1; j < input.length; j++) {
        for (int k = j + 1; k < input.length; k++) {
          long sum = (long) input[i] + input[j] + input[k];
          long difference = sum >= target ? sum - target : (long) target - sum;
          if (difference < smallestDistance || (difference == smallestDistance && sum < best)) {
            best = sum;
            smallestDistance = difference;
          }
        }
      }
    }
    return best;
  }

  private static void exactBoth(int[] input, long target) {
    int[] before = input.clone();
    List<ThreeSums.Triple> expected = exactOracle(input, target);
    assertEquals(expected, ThreeSums.byCubicEnumeration(input, target));
    assertEquals(expected, ThreeSums.bySortingAndPointers(input, target));
    assertArrayEquals(before, input);
  }

  private static void closestBoth(int[] input, int target) {
    int[] before = input.clone();
    long expected = closestOracle(input, target);
    assertEquals(expected, ThreeSums.closestByCubicEnumeration(input, target));
    assertEquals(expected, ThreeSums.closestBySortingAndPointers(input, target));
    assertArrayEquals(before, input);
  }

  @Test
  void officialExactExamplesAndRetainedAdapter() {
    var solution = new atlas.arrays.adapters.threesumexact.Solution();
    assertEquals(
        List.of(List.of(-1, -1, 2), List.of(-1, 0, 1)),
        solution.threeSum(new int[] {-1, 0, 1, 2, -1, -4}));
    assertEquals(List.of(), solution.threeSum(new int[] {0, 1, 1}));
    assertEquals(List.of(List.of(0, 0, 0)), solution.threeSum(new int[] {0, 0, 0}));
  }

  @Test
  void officialClosestExamplesAndRetainedAdapter() {
    var solution = new atlas.arrays.adapters.threesumclosest.Solution();
    assertEquals(2, solution.threeSumClosest(new int[] {-1, 2, 1, -4}, 1));
    assertEquals(0, solution.threeSumClosest(new int[] {0, 0, 0}, 1));
  }

  @Test
  void allSmallOrderedInputsAndEveryNearbyTarget() {
    // Every sequence, not only sorted sequences, through length six over {-2,0,2}.
    for (int length = 0; length <= 6; length++) {
      int count = (int) Math.pow(3, length);
      for (int mask = 0; mask < count; mask++) {
        int[] input = new int[length];
        int code = mask;
        for (int i = 0; i < length; i++, code /= 3) input[i] = (code % 3 - 1) * 2;
        for (int target = -7; target <= 7; target++) {
          exactBoth(input, target);
          if (length >= 3) closestBoth(input, target);
        }
      }
    }
  }

  @Test
  void seededFullIntInputsAndTargets() {
    Random random = new Random(0x315C105EL);
    for (int trial = 0; trial < 1500; trial++) {
      int[] input = new int[3 + random.nextInt(8)];
      for (int i = 0; i < input.length; i++) input[i] = random.nextInt();
      long target = trial % 2 == 0 ? (long) input[0] + input[1] + input[2] : random.nextLong();
      exactBoth(input, target);
      closestBoth(input, random.nextInt());
    }
  }

  @Test
  void repeatedValuesNeedDistinctPositionsButUniqueOutput() {
    exactBoth(new int[] {0, 0, 0, 0, 0}, 0);
    exactBoth(new int[] {-2, -2, 0, 0, 2, 2}, 0);
    exactBoth(new int[] {1, 1, 1, 1}, 3);
    exactBoth(new int[] {1, 1}, 3);
    assertEquals(
        List.of(new ThreeSums.Triple(1, 1, 1)),
        ThreeSums.bySortingAndPointers(new int[] {1, 1, 1, 1}, 3));
  }

  @Test
  void exactNumericExtremesNeverWrap() {
    int min = Integer.MIN_VALUE;
    int max = Integer.MAX_VALUE;
    int[] input = {min, min, max, max, -1, 0, 1};
    for (long target : new long[] {0, -1, 1, 3L * min, 3L * max, Long.MIN_VALUE, Long.MAX_VALUE}) {
      exactBoth(input, target);
    }
    exactBoth(new int[] {min, min, min}, 3L * min);
    exactBoth(new int[] {max, max, max}, 3L * max);
    assertTrue(ThreeSums.bySortingAndPointers(new int[] {max, max, 2}, 0).isEmpty());
  }

  @Test
  void closestNumericExtremesAndDistanceAreLongSafe() {
    for (int target : new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE, 0, -1, 1}) {
      closestBoth(new int[] {Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, 0}, target);
      closestBoth(new int[] {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE}, target);
      closestBoth(new int[] {Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE}, target);
    }
  }

  @Test
  void closestTieChoosesSmallerSumRegardlessOfInputOrder() {
    int[][] inputs = {{-2, 0, 2, 4}, {4, 2, 0, -2}, {2, -2, 4, 0}};
    for (int[] input : inputs) {
      closestBoth(input, 1);
      assertEquals(0, ThreeSums.closestBySortingAndPointers(input, 1));
    }
  }

  @Test
  void closestMustKeepSearchingAfterEarlyImprovement() {
    closestBoth(new int[] {-8, -5, -1, 3, 7, 10}, 4);
    closestBoth(new int[] {-100, -3, -2, 0, 1, 2, 3}, 2);
    closestBoth(new int[] {8, 2, 3, 5}, -100);
    closestBoth(new int[] {-8, -2, -3, -5}, 100);
  }

  @Test
  void emptyAndShortExactInputsHaveNoTriples() {
    for (int[] input : new int[][] {{}, {0}, {0, 0}}) exactBoth(input, 0);
  }

  @Test
  void nullAndShortClosestInputsAreRejected() {
    assertThrows(NullPointerException.class, () -> ThreeSums.byCubicEnumeration(null, 0));
    assertThrows(NullPointerException.class, () -> ThreeSums.bySortingAndPointers(null, 0));
    assertThrows(NullPointerException.class, () -> ThreeSums.closestByCubicEnumeration(null, 0));
    assertThrows(NullPointerException.class, () -> ThreeSums.closestBySortingAndPointers(null, 0));
    for (int[] input : new int[][] {{}, {1}, {1, 2}}) {
      assertThrows(
          IllegalArgumentException.class, () -> ThreeSums.closestByCubicEnumeration(input, 0));
      assertThrows(
          IllegalArgumentException.class, () -> ThreeSums.closestBySortingAndPointers(input, 0));
    }
  }

  @Test
  void immutableSortedResultsAndRecordContract() {
    List<ThreeSums.Triple> output =
        ThreeSums.bySortingAndPointers(new int[] {-1, 0, 1, 2, -1, -4}, 0);
    assertThrows(
        UnsupportedOperationException.class, () -> output.add(new ThreeSums.Triple(0, 0, 0)));
    assertThrows(
        UnsupportedOperationException.class,
        () -> ThreeSums.byCubicEnumeration(new int[] {0, 0, 0}, 0).clear());
    assertThrows(IllegalArgumentException.class, () -> new ThreeSums.Triple(1, 0, 2));
    assertThrows(IllegalArgumentException.class, () -> new ThreeSums.Triple(0, 2, 1));
    assertEquals(
        -6442450944L,
        new ThreeSums.Triple(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE).sum());
    assertTrue(
        new ThreeSums.Triple(Integer.MIN_VALUE, 0, 1)
                .compareTo(
                    new ThreeSums.Triple(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE))
            < 0);
  }

  @Test
  void officialMaximumLengthsWithKnownAnswers() {
    int[] exact = new int[3000];
    Arrays.fill(exact, 100000);
    exact[0] = -100000;
    exact[1] = 0;
    assertEquals(
        List.of(new ThreeSums.Triple(-100000, 0, 100000)),
        ThreeSums.bySortingAndPointers(exact, 0));
    int[] closest = new int[500];
    Arrays.fill(closest, 1000);
    assertEquals(3000, ThreeSums.closestBySortingAndPointers(closest, -10000));
  }

  @Test
  void longTargetsJustOutsideReachableIntervalAreEmpty() {
    for (long target : new long[] {3L * Integer.MIN_VALUE - 1, 3L * Integer.MAX_VALUE + 1}) {
      exactBoth(new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE, 0, -1, 1}, target);
    }
  }
}
