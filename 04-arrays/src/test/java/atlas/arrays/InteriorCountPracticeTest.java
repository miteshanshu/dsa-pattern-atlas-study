package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class InteriorCountPracticeTest {
  private static int oracle(int[] values) {
    if (values.length == 0) return 0;
    int[] sorted = values.clone();
    Arrays.sort(sorted);
    int first = 0;
    while (first < sorted.length && sorted[first] == sorted[0]) first++;
    if (first == sorted.length) return 0;
    int after = sorted.length;
    while (sorted[after - 1] == sorted[sorted.length - 1]) after--;
    return after - first;
  }

  private static void check(int[] values) {
    int[] original = values.clone();
    int expected = oracle(values);
    assertEquals(expected, InteriorCountPractice.countByRescanning(values));
    assertArrayEquals(original, values);
    assertEquals(expected, InteriorCountPractice.countWithTwoPasses(values));
    assertArrayEquals(original, values);
    assertEquals(expected, InteriorCountPractice.countElements(values));
    assertArrayEquals(original, values);
  }

  @Test
  void allOfficialExamplesAndRepeatedInteriorOccurrences() {
    check(new int[] {11, 7, 2, 15});
    check(new int[] {-3, 3, 3, 90});
    assertEquals(2, InteriorCountPractice.countElements(new int[] {-3, 3, 3, 90}));
  }

  @Test
  void allEqualDoesNotSubtractBothBoundaryCounts() {
    check(new int[] {7, 7, 7, 7});
  }

  @Test
  void repeatedExtremaAreAllExcluded() {
    check(new int[] {1, 1, 2, 2, 3, 3, 3});
    assertEquals(2, InteriorCountPractice.countElements(new int[] {1, 1, 2, 2, 3, 3, 3}));
  }

  @Test
  void newExtremesResetTheirCounts() {
    check(new int[] {4, 4, 2, 2, 8, 8, 1, 9, 5});
  }

  @Test
  void fullIntEndpointsNeedNoSubtractionComparison() {
    check(new int[] {Integer.MIN_VALUE, 0, Integer.MAX_VALUE, 0});
  }

  @Test
  void emptySingletonAndPairCourseCases() {
    check(new int[0]);
    check(new int[] {1});
    check(new int[] {1, 2});
    check(new int[] {2, 2});
  }

  @Test
  void nullFailsInEveryMethod() {
    assertThrows(NullPointerException.class, () -> InteriorCountPractice.countByRescanning(null));
    assertThrows(NullPointerException.class, () -> InteriorCountPractice.countWithTwoPasses(null));
    assertThrows(NullPointerException.class, () -> InteriorCountPractice.countElements(null));
  }

  @Test
  void exhaustiveSmallSignedArraysMatchSortedRunOracle() {
    for (int n = 0; n <= 6; n++) {
      int combinations = 1;
      for (int i = 0; i < n; i++) combinations *= 5;
      for (int code = 0; code < combinations; code++) {
        int[] values = new int[n];
        int cursor = code;
        for (int i = 0; i < n; i++) {
          values[i] = cursor % 5 - 2;
          cursor /= 5;
        }
        check(values);
      }
    }
  }

  @Test
  void seededFullIntAndOfficialMaximumFixturesForEveryMethod() {
    Random random = new Random(214820261122L);
    for (int trial = 0; trial < 5000; trial++) {
      int[] values = new int[random.nextInt(101)];
      for (int i = 0; i < values.length; i++) values[i] = random.nextInt();
      check(values);
    }
    int[] values = new int[100];
    Arrays.fill(values, 3);
    values[0] = -100000;
    values[99] = 100000;
    check(values);
    Arrays.fill(values, 100000);
    check(values);
  }
}
