package atlas.basics;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class AtlasPracticeTest {
  private static void valid(int[] input, int target, int[] result) {
    assertEquals(2, result.length);
    assertNotEquals(result[0], result[1]);
    assertEquals((long) target, (long) input[result[0]] + input[result[1]]);
  }

  @Test
  void bitCountingAgreesWithTheJdk() {
    Random r = new Random(31);
    for (int i = 0; i < 10000; i++) {
      int value = r.nextInt();
      assertEquals(Integer.bitCount(value), AtlasPractice.setBitCount(value));
    }
    assertEquals(0, AtlasPractice.setBitCount(0));
    assertEquals(32, AtlasPractice.setBitCount(-1));
  }

  @Test
  void wealthUsesSeparateRowTotals() {
    assertEquals(10, AtlasPractice.richestWealth(new int[][] {{1, 5}, {7, 3}, {3, 5}}));
    assertEquals(-3, AtlasPractice.richestWealth(new int[][] {{-1, -2}, {-4, -5}}));
    assertThrows(
        IllegalArgumentException.class,
        () -> AtlasPractice.richestWealth(new int[][] {{1}, {2, 3}}));
    assertThrows(
        ArithmeticException.class,
        () -> AtlasPractice.richestWealth(new int[][] {{Integer.MAX_VALUE, 1}}));
  }

  @Test
  void altitudeIncludesTheStartingPoint() {
    assertEquals(1, AtlasPractice.highestAltitude(new int[] {-5, 1, 5, 0, -7}));
    assertEquals(0, AtlasPractice.highestAltitude(new int[] {-4, -3}));
    assertEquals(0, AtlasPractice.highestAltitude(new int[0]));
    assertThrows(
        ArithmeticException.class,
        () -> AtlasPractice.highestAltitude(new int[] {Integer.MAX_VALUE, 1}));
  }

  @Test
  void allTwoSumApproachesPreserveIndices() {
    int[] a = {3, 2, 4};
    valid(a, 6, AtlasPractice.twoSumBrute(a, 6));
    valid(a, 6, AtlasPractice.twoSumHash(a, 6));
    valid(a, 6, AtlasPractice.twoSumSorted(a, 6));
    assertArrayEquals(new int[] {3, 2, 4}, a);
  }

  @Test
  void twoSumHandlesEqualValuesButDistinctIndices() {
    int[] a = {3, 3};
    valid(a, 6, AtlasPractice.twoSumBrute(a, 6));
    valid(a, 6, AtlasPractice.twoSumHash(a, 6));
    valid(a, 6, AtlasPractice.twoSumSorted(a, 6));
    assertEquals(0, AtlasPractice.twoSumHash(new int[] {3}, 6).length);
  }

  @Test
  void twoSumDoesNotMatchWrappedArithmetic() {
    int[] a = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    assertEquals(0, AtlasPractice.twoSumBrute(a, -2).length);
    assertEquals(0, AtlasPractice.twoSumHash(a, -2).length);
    assertEquals(0, AtlasPractice.twoSumSorted(a, -2).length);
  }

  @Test
  void twoSumAlternativesAgreeOnRandomExistence() {
    Random r = new Random(19);
    for (int z = 0; z < 1000; z++) {
      int[] a = r.ints(r.nextInt(20), -15, 16).toArray();
      int t = r.nextInt(61) - 30;
      boolean found = AtlasPractice.twoSumBrute(a, t).length != 0;
      int[] hash = AtlasPractice.twoSumHash(a, t), sorted = AtlasPractice.twoSumSorted(a, t);
      assertEquals(found, hash.length != 0);
      assertEquals(found, sorted.length != 0);
      if (found) {
        valid(a, t, hash);
        valid(a, t, sorted);
      }
    }
  }

  @Test
  void prefixSumMutatesAndReturnsTheSameArray() {
    int[] a = {1, 2, 3, 4};
    assertSame(a, AtlasPractice.prefixInPlace(a));
    assertArrayEquals(new int[] {1, 3, 6, 10}, a);
    assertArrayEquals(new int[0], AtlasPractice.prefixInPlace(new int[0]));
    assertThrows(
        ArithmeticException.class,
        () -> AtlasPractice.prefixInPlace(new int[] {Integer.MAX_VALUE, 1}));
  }

  @Test
  void fizzBuzzComposesOverlappingParts() {
    assertEquals("FizzBuzz", AtlasPractice.fizzBuzz(15).get(14));
    assertEquals(List.of("1", "2", "Fizz"), AtlasPractice.fizzBuzz(3));
    assertEquals(List.of(), AtlasPractice.fizzBuzz(0));
    assertThrows(IllegalArgumentException.class, () -> AtlasPractice.fizzBuzz(-1));
  }

  @Test
  void digitalRootFormulaMatchesReduction() {
    for (int n = 0; n < 10000; n++)
      assertEquals(AtlasPractice.digitalRootReduction(n), AtlasPractice.digitalRootFormula(n));
    assertEquals(9, AtlasPractice.digitalRootReduction(999999999));
    assertThrows(IllegalArgumentException.class, () -> AtlasPractice.digitalRootReduction(-1));
  }

  @Test
  void fourBlockRobotExamplesAndInvalidCommands() {
    assertTrue(AtlasPractice.boundedByFourBlocks("GL"));
    assertTrue(AtlasPractice.boundedByFourBlocks("GGLLGG"));
    assertFalse(AtlasPractice.boundedByFourBlocks("GG"));
    assertTrue(AtlasPractice.boundedByFourBlocks(""));
    assertThrows(IllegalArgumentException.class, () -> AtlasPractice.boundedByFourBlocks("X"));
  }
}
