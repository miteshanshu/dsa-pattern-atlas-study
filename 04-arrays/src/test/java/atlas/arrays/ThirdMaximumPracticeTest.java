package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import java.util.function.ToIntFunction;
import org.junit.jupiter.api.Test;

class ThirdMaximumPracticeTest {
  private static final List<ToIntFunction<int[]>> METHODS =
      List.of(ThirdMaximumPractice::bySeparateRanks, ThirdMaximumPractice::thirdMax);

  @Test
  void allOfficialExamples() {
    for (var method : METHODS) {
      assertEquals(1, method.applyAsInt(new int[] {3, 2, 1}));
      assertEquals(2, method.applyAsInt(new int[] {1, 2}));
      assertEquals(1, method.applyAsInt(new int[] {2, 2, 3, 1}));
    }
  }

  @Test
  void missingThirdReturnsMaximumNotSecond() {
    for (int[] values :
        new int[][] {{9, 8}, {8, 9, 8}, {7}, {7, 7}, {Integer.MIN_VALUE, Integer.MAX_VALUE}})
      check(values);
    for (var method : METHODS) assertEquals(9, method.applyAsInt(new int[] {9, 8}));
  }

  @Test
  void duplicatesDoNotOccupyRanks() {
    for (int[] values : new int[][] {{5, 5, 4, 3}, {2, 2, 3, 1}, {5, 5, 4}, {1, 1, 1, 1}})
      check(values);
  }

  @Test
  void minimumIntCanBeTheThirdValue() {
    for (var method : METHODS) {
      assertEquals(
          Integer.MIN_VALUE,
          method.applyAsInt(new int[] {0, Integer.MIN_VALUE, Integer.MAX_VALUE}));
      assertEquals(
          Integer.MIN_VALUE,
          method.applyAsInt(
              new int[] {Integer.MIN_VALUE, Integer.MIN_VALUE + 1, Integer.MIN_VALUE + 2}));
    }
  }

  @Test
  void nullAndEmptyReject() {
    for (var method : METHODS) {
      assertThrows(NullPointerException.class, () -> method.applyAsInt(null));
      assertThrows(IllegalArgumentException.class, () -> method.applyAsInt(new int[0]));
    }
  }

  @Test
  void inputAndAliasesStayUnchanged() {
    for (var method : METHODS) {
      int[] values = {2, 2, 3, 1};
      int[] alias = values;
      assertEquals(1, method.applyAsInt(values));
      assertArrayEquals(new int[] {2, 2, 3, 1}, alias);
    }
  }

  @Test
  void oldRanksSurvivePromotions() {
    for (int[] values :
        new int[][] {{2, 1, 4, 3}, {3, 2, 5, 4, 6}, {2, 5, 4, 3}, {1, 2, 3, 4}, {4, 3, 2, 1}})
      check(values);
  }

  @Test
  void exhaustiveFiveValueArraysThroughLengthSeven() {
    int[] alphabet = {-2, -1, 0, 1, 2};
    int cases = 5;
    for (int length = 1; length <= 7; length++) {
      for (int code = 0; code < cases; code++) {
        int[] values = new int[length];
        int digits = code;
        for (int i = 0; i < length; i++) {
          values[i] = alphabet[digits % 5];
          digits /= 5;
        }
        check(values);
      }
      cases *= 5;
    }
  }

  @Test
  void seededFullIntInputs() {
    Random random = new Random(414414L);
    for (int trial = 0; trial < 2000; trial++) {
      int[] values = new int[1 + random.nextInt(64)];
      for (int i = 0; i < values.length; i++)
        values[i] =
            i % 11 == 0 ? Integer.MIN_VALUE : i % 13 == 0 ? Integer.MAX_VALUE : random.nextInt();
      check(values);
    }
  }

  @Test
  void maximumOfficialLengthAcrossOrdersAndDuplicates() {
    int[] values = new int[10000];
    for (int i = 0; i < values.length; i++) values[i] = i;
    check(values);
    for (int i = 0; i < values.length; i++) values[i] = values.length - i;
    check(values);
    Arrays.fill(values, 7);
    check(values);
    Arrays.fill(values, Integer.MIN_VALUE);
    values[0] = 0;
    values[1] = Integer.MAX_VALUE;
    check(values);
  }

  private static void check(int[] values) {
    int[] before = values.clone();
    TreeSet<Integer> sorted = new TreeSet<>();
    for (int value : values) sorted.add(value);
    Integer[] descending = sorted.descendingSet().toArray(new Integer[0]);
    int expected = descending.length >= 3 ? descending[2] : descending[0];
    for (var method : METHODS) {
      assertEquals(expected, method.applyAsInt(values));
      assertArrayEquals(before, values);
    }
  }
}
