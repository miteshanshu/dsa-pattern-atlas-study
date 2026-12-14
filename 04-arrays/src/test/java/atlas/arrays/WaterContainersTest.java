package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class WaterContainersTest {
  @Test
  void officialExamples() {
    for (int[] heights : new int[][] {{1, 8, 6, 2, 5, 4, 8, 3, 7}, {1, 1}}) {
      check(heights);
    }
    assertEquals(49, WaterContainers.twoPointers(new int[] {1, 8, 6, 2, 5, 4, 8, 3, 7}).area());
    assertEquals(1, WaterContainers.twoPointers(new int[] {1, 1}).area());
  }

  @Test
  void emptyAndSingletonHaveNoWitness() {
    for (int[] heights : new int[][] {{}, {0}, {Integer.MAX_VALUE}}) {
      for (WaterContainers.Work work : results(heights)) {
        assertEquals(new WaterContainers.Work(0, -1, -1, 0, 0), work);
      }
    }
  }

  @Test
  void nullAndNegativeHeightsAreRejected() {
    assertThrows(NullPointerException.class, () -> WaterContainers.bruteForce(null));
    assertThrows(NullPointerException.class, () -> WaterContainers.twoPointers(null));
    assertThrows(NullPointerException.class, () -> WaterContainers.equalEndsTogether(null));
    for (int[] heights : new int[][] {{-1}, {4, -1, 4}, {0, Integer.MIN_VALUE}}) {
      assertThrows(IllegalArgumentException.class, () -> WaterContainers.bruteForce(heights));
      assertThrows(IllegalArgumentException.class, () -> WaterContainers.twoPointers(heights));
      assertThrows(
          IllegalArgumentException.class, () -> WaterContainers.equalEndsTogether(heights));
    }
  }

  @Test
  void everyQuaternaryArrayThroughLengthEightMatchesIndependentOracle() {
    for (int length = 0; length <= 8; length++) {
      int cases = 1 << (2 * length);
      for (int encoded = 0; encoded < cases; encoded++) {
        int[] heights = new int[length];
        int rest = encoded;
        for (int i = 0; i < length; i++) {
          heights[i] = rest & 3;
          rest >>>= 2;
        }
        check(heights);
      }
    }
  }

  @Test
  void seededFullIntHeightsMatchOracle() {
    Random random = new Random(0xC017A1);
    for (int trial = 0; trial < 1000; trial++) {
      int[] heights = new int[random.nextInt(81)];
      for (int i = 0; i < heights.length; i++) heights[i] = random.nextInt() & Integer.MAX_VALUE;
      check(heights);
    }
  }

  @Test
  void fullIntProductIsWidenedBeforeMultiplication() {
    int[] heights = {Integer.MAX_VALUE, 0, Integer.MAX_VALUE};
    for (WaterContainers.Work work : results(heights)) assertEquals(4294967294L, work.area());
  }

  @Test
  void firstWitnessDependsOnWalkWhenBestIsZero() {
    int[] zeros = {0, 0, 0};
    WaterContainers.Work nested = WaterContainers.bruteForce(zeros);
    WaterContainers.Work inward = WaterContainers.twoPointers(zeros);
    assertEquals(1, nested.right());
    assertEquals(2, inward.right());
    assertEquals(nested.area(), inward.area());
    assertEquals(inward, WaterContainers.twoPointers(zeros));
  }

  @Test
  void movingShorterEndpointMayLowerNextArea() {
    int[] heights = {1, 8, 6, 2, 5, 4, 8, 3, 7};
    WaterContainers.Work work = WaterContainers.twoPointers(heights);
    assertEquals(1, work.left());
    assertEquals(8, work.right());
    assertEquals(49, work.area());
  }

  @Test
  void equalEndpointVariantMayCrossWithoutDuplicatePair() {
    WaterContainers.Work work = WaterContainers.equalEndsTogether(new int[] {7, 7});
    assertEquals(new WaterContainers.Work(7, 0, 1, 1, 2), work);
    check(new int[] {4, 3, 2, 1, 4});
    check(new int[] {1, 2, 3, 1, 5, 2, 3});
  }

  @Test
  void baselineCountsEveryDistinctPairExactly() {
    int[] heights = new int[100];
    Arrays.fill(heights, 5);
    assertEquals(4950, WaterContainers.bruteForce(heights).candidates());
    assertEquals(0, WaterContainers.bruteForce(heights).moves());
  }

  @Test
  void longPlateauHasLinearWork() {
    int n = 100000;
    int[] heights = new int[n];
    Arrays.fill(heights, Integer.MAX_VALUE);
    WaterContainers.Work one = WaterContainers.twoPointers(heights);
    WaterContainers.Work both = WaterContainers.equalEndsTogether(heights);
    assertEquals((long) (n - 1) * Integer.MAX_VALUE, one.area());
    assertEquals(one.area(), both.area());
    assertEquals(n - 1, one.candidates());
    assertEquals(n - 1, one.moves());
    assertEquals(n / 2, both.candidates());
    assertEquals(n, both.moves());
  }

  @Test
  void increasingAndDecreasingHeightsHaveSameMaximum() {
    int[] increasing = new int[100000];
    int[] decreasing = new int[increasing.length];
    long expected = 0;
    for (int i = 0; i < increasing.length; i++) {
      increasing[i] = i;
      decreasing[decreasing.length - 1 - i] = i;
      expected = Math.max(expected, (long) i * (increasing.length - 1 - i));
    }
    assertEquals(expected, WaterContainers.twoPointers(increasing).area());
    assertEquals(expected, WaterContainers.equalEndsTogether(decreasing).area());
  }

  @Test
  void containerAndRainWaterAreDifferentObjectives() {
    int[] heights = {4, 0, 4};
    assertEquals(8, WaterContainers.twoPointers(heights).area());
    assertEquals(4, RainWater.twoPointers(heights).volume());
    assertEquals(8, WaterContainers.twoPointers(new int[] {4, 4, 4}).area());
    assertEquals(0, RainWater.twoPointers(new int[] {4, 4, 4}).volume());
  }

  @Test
  void officialAdapterRejectsNarrowingOutsideOfficialDomain() {
    var solution = new atlas.arrays.adapters.maxcontainer.Solution();
    assertEquals(49, solution.maxArea(new int[] {1, 8, 6, 2, 5, 4, 8, 3, 7}));
    assertEquals(1, solution.maxArea(new int[] {1, 1}));
    assertThrows(
        ArithmeticException.class,
        () -> solution.maxArea(new int[] {Integer.MAX_VALUE, 0, Integer.MAX_VALUE}));
  }

  private static WaterContainers.Work[] results(int[] heights) {
    return new WaterContainers.Work[] {
      WaterContainers.bruteForce(heights),
      WaterContainers.twoPointers(heights),
      WaterContainers.equalEndsTogether(heights)
    };
  }

  private static void check(int[] heights) {
    int[] saved = heights.clone();
    long expected = oracle(heights);
    WaterContainers.Work[] results = results(heights);
    for (WaterContainers.Work work : results) {
      assertEquals(expected, work.area(), Arrays.toString(heights));
      assertArrayEquals(saved, heights);
      if (heights.length < 2) {
        assertEquals(-1, work.left());
        assertEquals(-1, work.right());
      } else {
        assertTrue(0 <= work.left() && work.left() < work.right() && work.right() < heights.length);
        assertEquals(
            work.area(),
            (long) (work.right() - work.left())
                * Math.min(heights[work.left()], heights[work.right()]));
      }
    }
    assertEquals((long) heights.length * (heights.length - 1) / 2, results[0].candidates());
    assertEquals(Math.max(0, heights.length - 1), results[1].candidates());
    assertEquals(results[1].candidates(), results[1].moves());
    assertTrue(results[2].candidates() <= Math.max(0, heights.length - 1));
    assertTrue(results[2].moves() <= heights.length);
  }

  private static long oracle(int[] heights) {
    long best = 0;
    // Enumerate gaps rather than reusing either production loop shape.
    for (int gap = 1; gap < heights.length; gap++) {
      for (int left = 0; left + gap < heights.length; left++) {
        long shortHeight =
            heights[left] <= heights[left + gap] ? heights[left] : heights[left + gap];
        best = Math.max(best, gap * shortHeight);
      }
    }
    return best;
  }
}
