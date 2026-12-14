package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;
import org.junit.jupiter.api.Test;

class BinarySumCountsTest {
  // Count by independently listing every range and inspecting its number of ones.
  private static int oracle(int[] a, int goal) {
    int count = 0;
    for (int l = 0; l < a.length; l++)
      for (int r = l; r < a.length; r++) {
        int ones = 0;
        for (int i = l; i <= r; i++) if (a[i] == 1) ones++;
        if (ones == goal) count++;
      }
    return count;
  }

  private static void check(int[] a, int goal) {
    int[] before = a.clone();
    int expected = oracle(a, goal);
    assertEquals(expected, BinarySumCounts.byRunningSums(a, goal));
    assertEquals(expected, BinarySumCounts.byPrefixFrequencies(a, goal));
    assertEquals(expected, BinarySumCounts.byDensePrefixes(a, goal));
    assertEquals(expected, BinarySumCounts.byAtMostDifference(a, goal));
    assertArrayEquals(before, a);
  }

  @Test
  void officialExamples() {
    check(new int[] {1, 0, 1, 0, 1}, 2);
    check(new int[] {0, 0, 0, 0, 0}, 0);
  }

  @Test
  void zeroMultiplicity() {
    check(new int[] {0, 0, 1, 0, 0}, 1);
    check(new int[] {0, 0, 1, 0, 0}, 0);
    assertEquals(9, BinarySumCounts.byAtMostDifference(new int[] {0, 0, 1, 0, 0}, 1));
  }

  @Test
  void emptySingletonAndImpossibleGoals() {
    for (int[] a : new int[][] {{}, {0}, {1}})
      for (int goal : new int[] {Integer.MIN_VALUE, -1, 0, 1, 2, Integer.MAX_VALUE}) check(a, goal);
  }

  @Test
  void exhaustiveBinaryInputs() {
    int cases = 0;
    for (int n = 0; n <= 10; n++)
      for (int mask = 0; mask < (1 << n); mask++) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = (mask >>> i) & 1;
        for (int goal = -1; goal <= n + 1; goal++) check(a, goal);
        cases++;
      }
    assertEquals(2047, cases);
  }

  @Test
  void seededLargerInputs() {
    Random random = new Random(930413L);
    for (int trial = 0; trial < 1000; trial++) {
      int[] a = new int[random.nextInt(21)];
      for (int i = 0; i < a.length; i++) a[i] = random.nextInt(2);
      check(a, random.nextInt(a.length + 3) - 1);
    }
  }

  @Test
  void officialMaximumZerosAndOnes() {
    int[] a = new int[30000];
    assertEquals(450015000, BinarySumCounts.byDensePrefixes(a, 0));
    assertEquals(450015000, BinarySumCounts.byPrefixFrequencies(a, 0));
    assertEquals(450015000, BinarySumCounts.byAtMostDifference(a, 0));
    java.util.Arrays.fill(a, 1);
    assertEquals(29998, BinarySumCounts.byDensePrefixes(a, 3));
    assertEquals(29998, BinarySumCounts.byAtMostDifference(a, 3));
  }

  @Test
  void invalidSuffixRejectedBeforeImpossibleGoal() {
    int[] a = {0, 1, 2};
    assertThrows(IllegalArgumentException.class, () -> BinarySumCounts.byRunningSums(a, -1));
    assertThrows(IllegalArgumentException.class, () -> BinarySumCounts.byPrefixFrequencies(a, -1));
    assertThrows(IllegalArgumentException.class, () -> BinarySumCounts.byDensePrefixes(a, -1));
    assertThrows(IllegalArgumentException.class, () -> BinarySumCounts.byAtMostDifference(a, -1));
    assertArrayEquals(new int[] {0, 1, 2}, a);
  }

  @Test
  void negativeEntryAndNullRejected() {
    assertThrows(
        IllegalArgumentException.class,
        () -> BinarySumCounts.byAtMostDifference(new int[] {-1}, 0));
    assertThrows(NullPointerException.class, () -> BinarySumCounts.byRunningSums(null, 0));
    assertThrows(NullPointerException.class, () -> BinarySumCounts.byPrefixFrequencies(null, 0));
    assertThrows(NullPointerException.class, () -> BinarySumCounts.byDensePrefixes(null, 0));
    assertThrows(NullPointerException.class, () -> BinarySumCounts.byAtMostDifference(null, 0));
  }

  @Test
  void countReturnOverflowDetected() {
    int[] a = new int[65536];
    assertThrows(ArithmeticException.class, () -> BinarySumCounts.byPrefixFrequencies(a, 0));
    assertThrows(ArithmeticException.class, () -> BinarySumCounts.byDensePrefixes(a, 0));
    assertThrows(ArithmeticException.class, () -> BinarySumCounts.byAtMostDifference(a, 0));
  }
}
