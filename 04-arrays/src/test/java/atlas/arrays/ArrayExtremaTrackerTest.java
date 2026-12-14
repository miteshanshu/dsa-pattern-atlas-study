package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ArrayExtremaTrackerTest {
  private static void check(int[] values) {
    int[] original = values.clone();
    int[] sorted = values.clone();
    Arrays.sort(sorted);
    int low = 0;
    while (original[low] != sorted[0]) low++;
    int high = 0;
    while (original[high] != sorted[sorted.length - 1]) high++;
    var expected =
        new ArrayExtremaTracker.Snapshot(sorted[0], low, sorted[sorted.length - 1], high);
    assertEquals(expected, ArrayExtremaTracker.separateScans(values));
    assertArrayEquals(original, values);
    assertEquals(expected, ArrayExtremaTracker.singlePass(values));
    assertArrayEquals(original, values);
  }

  @Test
  void findsBothValuesAndTheirFirstIndices() {
    check(new int[] {8, -4, 8, -4, 3});
  }

  @Test
  void singletonUsesIndexZeroTwice() {
    check(new int[] {Integer.MIN_VALUE});
  }

  @Test
  void allEqualRetainsTheFirstOccurrence() {
    check(new int[] {7, 7, 7, 7});
  }

  @Test
  void negativeValuesDoNotNeedZeroSentinels() {
    check(new int[] {-8, -2, -6});
  }

  @Test
  void bothIntegerEndpointsAndDuplicateTies() {
    check(
        new int[] {Integer.MAX_VALUE, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE});
  }

  @Test
  void rejectsMissingValues() {
    assertThrows(NullPointerException.class, () -> ArrayExtremaTracker.singlePass(null));
    assertThrows(NullPointerException.class, () -> ArrayExtremaTracker.separateScans(null));
    assertThrows(IllegalArgumentException.class, () -> ArrayExtremaTracker.singlePass(new int[0]));
    assertThrows(
        IllegalArgumentException.class, () -> ArrayExtremaTracker.separateScans(new int[0]));
  }

  @Test
  void allSmallSignedArraysMatchSortedIndexOracle() {
    int combinations = 1;
    for (int n = 1; n <= 6; n++) {
      combinations *= 5;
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
  void seededFullIntArraysMatchSortedIndexOracle() {
    Random random = new Random(202611220403L);
    for (int trial = 0; trial < 6000; trial++) {
      int[] values = new int[1 + random.nextInt(100)];
      for (int i = 0; i < values.length; i++) values[i] = random.nextInt();
      check(values);
    }
  }

  @Test
  void eitherEndpointCanSupplyTheUniqueExtreme() {
    for (int n = 2; n <= 257; n++) {
      int[] values = new int[n];
      Arrays.fill(values, 4);
      values[0] = -100;
      values[n - 1] = 100;
      check(values);
      values[0] = 100;
      values[n - 1] = -100;
      check(values);
    }
  }
}
