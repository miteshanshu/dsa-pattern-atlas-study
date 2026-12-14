package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class RainWaterTest {
  private static void all(int[] a, long expected) {
    int[] before = a.clone();
    assertEquals(expected, RainWater.bruteForce(a).volume());
    assertEquals(expected, RainWater.prefixSuffix(a).volume());
    assertEquals(expected, RainWater.twoPointers(a).volume());
    assertEquals(expected, RainWater.monotonicStack(a).volume());
    assertEquals(expected, Arrays.stream(RainWater.waterByColumn(a)).asLongStream().sum());
    assertArrayEquals(before, a);
  }

  @Test
  void bothOfficialExamplesAndExactColumns() {
    int[] a = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
    all(a, 6);
    assertArrayEquals(new int[] {0, 0, 1, 0, 1, 2, 1, 0, 0, 1, 0, 0}, RainWater.waterByColumn(a));
    all(new int[] {4, 2, 0, 3, 2, 5}, 9);
  }

  @Test
  void emptySingletonTwoBarsAndOpenProfiles() {
    all(new int[0], 0);
    all(new int[] {Integer.MAX_VALUE}, 0);
    all(new int[] {9, 1}, 0);
    all(new int[] {0, 1, 2, 3}, 0);
    all(new int[] {3, 2, 1, 0}, 0);
    all(new int[] {1, 3, 2}, 0);
    all(new int[] {0, 0, 0, 0}, 0);
  }

  @Test
  void plateausNestedBasinsAndUnequalWalls() {
    all(new int[] {3, 0, 0, 3}, 6);
    all(new int[] {3, 1, 1, 3}, 4);
    all(new int[] {5, 2, 4, 1, 2, 5}, 11);
    all(new int[] {7, 4, 0, 9}, 10);
    all(new int[] {5, 4, 1, 2}, 1);
    all(new int[] {2, 1, 2, 1, 2}, 2);
  }

  @Test
  void exhaustiveQuaternaryArraysThroughLengthSevenUseUnitCellOracle() {
    int combinations = 1;
    for (int n = 0; n <= 7; n++) {
      for (int code = 0; code < combinations; code++) {
        int[] a = new int[n];
        int digits = code;
        for (int i = 0; i < n; i++) {
          a[i] = digits % 4;
          digits /= 4;
        }
        all(a, unitCells(a));
      }
      combinations *= 4;
    }
  }

  // Enumerates actual unit cells, independent of the inclusive-max formula.
  private static long unitCells(int[] a) {
    long count = 0;
    for (int i = 0; i < a.length; i++) {
      for (int y = a[i] + 1; y <= 3; y++) {
        boolean left = false;
        boolean right = false;
        for (int j = 0; j < i; j++) if (a[j] >= y) left = true;
        for (int j = i + 1; j < a.length; j++) if (a[j] >= y) right = true;
        if (left && right) count++;
      }
    }
    return count;
  }

  @Test
  void seededFullRangeHeightsAndReflection() {
    Random random = new Random(423739L);
    for (int t = 0; t < 700; t++) {
      int[] a = new int[random.nextInt(75)];
      for (int i = 0; i < a.length; i++) a[i] = random.nextInt() & Integer.MAX_VALUE;
      long expected = RainWater.bruteForce(a).volume();
      all(a, expected);
      int[] reverse = a.clone();
      for (int i = 0; i < a.length; i++) reverse[i] = a[a.length - i - 1];
      assertEquals(expected, RainWater.twoPointers(reverse).volume());
    }
  }

  @Test
  void longProductsAndLongTotalsDoNotOverflowInt() {
    int max = Integer.MAX_VALUE;
    all(new int[] {max, 0, 0, max}, 2L * max);
    all(new int[] {max, max - 1, 0, max}, (long) max + 1);
    int[] large = new int[100_002];
    large[0] = max;
    large[large.length - 1] = max;
    long expected = 100_000L * max;
    assertEquals(expected, RainWater.prefixSuffix(large).volume());
    assertEquals(expected, RainWater.twoPointers(large).volume());
    assertEquals(expected, RainWater.monotonicStack(large).volume());
    assertThrows(
        ArithmeticException.class,
        () -> new atlas.arrays.adapters.rainwater.Solution().trap(large));
  }

  @Test
  void commonValidationRejectsNegativeAndNullWithoutMutation() {
    int[] invalid = {3, 0, -1, 4};
    int[] before = invalid.clone();
    assertThrows(IllegalArgumentException.class, () -> RainWater.bruteForce(invalid));
    assertThrows(IllegalArgumentException.class, () -> RainWater.prefixSuffix(invalid));
    assertThrows(IllegalArgumentException.class, () -> RainWater.twoPointers(invalid));
    assertThrows(IllegalArgumentException.class, () -> RainWater.monotonicStack(invalid));
    assertThrows(IllegalArgumentException.class, () -> RainWater.waterByColumn(invalid));
    assertArrayEquals(before, invalid);
    assertThrows(NullPointerException.class, () -> RainWater.bruteForce(null));
    assertThrows(NullPointerException.class, () -> RainWater.prefixSuffix(null));
    assertThrows(NullPointerException.class, () -> RainWater.twoPointers(null));
    assertThrows(NullPointerException.class, () -> RainWater.monotonicStack(null));
    assertThrows(NullPointerException.class, () -> RainWater.waterByColumn(null));
  }

  @Test
  void measuredPassesAndAmortizedStackEvents() {
    for (int[] a :
        new int[][] {{}, {3}, {3, 0, 1, 0, 3}, {9, 8, 7, 6}, {6, 7, 8, 9}, {2, 2, 2, 2}}) {
      int n = a.length;
      assertEquals((long) n * (n + 1), RainWater.bruteForce(a).scans());
      assertEquals(3L * n, RainWater.prefixSuffix(a).scans());
      assertEquals(n, RainWater.twoPointers(a).scans());
      RainWater.Work stack = RainWater.monotonicStack(a);
      assertEquals(n, stack.pushes());
      assertTrue(stack.pops() <= n);
    }
    assertEquals(0, RainWater.monotonicStack(new int[] {2, 2, 2, 2}).pops());
    assertEquals(3, RainWater.monotonicStack(new int[] {1, 2, 3, 4}).pops());
  }

  @Test
  void maximumOfficialCapacityFitsIntAndAdapterMatches() {
    int[] a = new int[20_000];
    a[0] = 100_000;
    a[a.length - 1] = 100_000;
    int expected = 1_999_800_000;
    assertEquals(expected, new atlas.arrays.adapters.rainwater.Solution().trap(a));
    assertEquals(expected, RainWater.monotonicStack(a).volume());
  }

  @Test
  void columnOutputIsIndependent() {
    int[] a = {3, 0, 3};
    int[] water = RainWater.waterByColumn(a);
    water[1] = 99;
    assertArrayEquals(new int[] {3, 0, 3}, a);
    assertArrayEquals(new int[] {0, 3, 0}, RainWater.waterByColumn(a));
  }
}
