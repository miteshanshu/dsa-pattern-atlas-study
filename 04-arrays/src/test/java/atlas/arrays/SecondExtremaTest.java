package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import atlas.arrays.SecondExtrema.SecondRanks;
import java.util.*;
import java.util.function.Function;
import org.junit.jupiter.api.Test;

class SecondExtremaTest {
  private static final List<Function<int[], SecondRanks>> DISTINCT =
      List.of(SecondExtrema::distinctByTwoScans, SecondExtrema::distinctByTracking);
  private static final List<Function<int[], SecondRanks>> POSITIONAL =
      List.of(SecondExtrema::positionalByTwoScans, SecondExtrema::positionalByTracking);

  @Test
  void distinctRanksFromKnownState() {
    for (var method : DISTINCT) assertEquals(ranks(5, 5), method.apply(new int[] {9, 9, 1, 1, 5}));
  }

  @Test
  void positionalRanksKeepDuplicates() {
    for (var method : POSITIONAL)
      assertEquals(ranks(1, 9), method.apply(new int[] {9, 9, 1, 1, 5}));
  }

  @Test
  void missingRanksAreExplicit() {
    for (int[] values : new int[][] {{}, {7}, {7, 7}, {7, 7, 7}}) {
      for (var method : DISTINCT) assertEquals(absent(), method.apply(values));
      if (values.length < 2)
        for (var method : POSITIONAL) assertEquals(absent(), method.apply(values));
    }
  }

  @Test
  void everyIntBoundaryRemainsPayload() {
    for (int[] values :
        new int[][] {
          {Integer.MIN_VALUE, 0},
          {0, Integer.MAX_VALUE},
          {Integer.MIN_VALUE, Integer.MAX_VALUE},
          {Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE}
        }) check(values);
    for (var method : DISTINCT)
      assertEquals(
          Integer.MIN_VALUE,
          method.apply(new int[] {Integer.MIN_VALUE, 0}).secondLargest().orElseThrow());
  }

  @Test
  void resultDoesNotDependOnLaterInputWrites() {
    for (var method : DISTINCT) {
      int[] values = {8, 2, 5};
      int[] alias = values;
      SecondRanks answer = method.apply(values);
      assertArrayEquals(new int[] {8, 2, 5}, alias);
      Arrays.fill(values, 99);
      assertEquals(ranks(5, 5), answer);
    }
  }

  @Test
  void nullInputAndNullOptionalComponentsReject() {
    for (var method : DISTINCT) assertThrows(NullPointerException.class, () -> method.apply(null));
    for (var method : POSITIONAL)
      assertThrows(NullPointerException.class, () -> method.apply(null));
    assertThrows(NullPointerException.class, () -> new SecondRanks(null, OptionalInt.empty()));
    assertThrows(NullPointerException.class, () -> new SecondRanks(OptionalInt.empty(), null));
  }

  @Test
  void promotionPreservesOldRanks() {
    for (int[] values :
        new int[][] {{4, 2, 9}, {4, 2, 9, 7}, {-8, -3, -11}, {3, 2, 1, 4}, {7, 5, 3, 1}})
      check(values);
    for (var method : DISTINCT) assertEquals(ranks(4, 4), method.apply(new int[] {4, 2, 9}));
  }

  @Test
  void equalityHasDifferentPolicies() {
    for (int[] values : new int[][] {{9, 9, 4}, {4, 4, 9}, {2, 1, 2, 1}, {5, 5}, {0, 0, -1, -1}})
      check(values);
  }

  @Test
  void exhaustiveFourValueArraysThroughLengthSeven() {
    int[] alphabet = {-2, -1, 0, 2};
    int cases = 1;
    for (int length = 0; length <= 7; length++) {
      for (int code = 0; code < cases; code++) {
        int[] values = new int[length];
        int digits = code;
        for (int i = 0; i < length; i++) {
          values[i] = alphabet[digits % 4];
          digits /= 4;
        }
        check(values);
      }
      cases *= 4;
    }
  }

  @Test
  void seededFullIntInputs() {
    Random random = new Random(40404L);
    for (int trial = 0; trial < 3000; trial++) {
      int[] values = new int[random.nextInt(65)];
      for (int i = 0; i < values.length; i++)
        values[i] =
            i % 17 == 0 ? Integer.MIN_VALUE : i % 19 == 0 ? Integer.MAX_VALUE : random.nextInt();
      check(values);
    }
  }

  @Test
  void largeAscendingAndDescendingInputs() {
    int n = 100000;
    int[] values = new int[n];
    for (int i = 0; i < n; i++) values[i] = i;
    for (var method : DISTINCT) assertEquals(ranks(1, n - 2), method.apply(values));
    for (var method : POSITIONAL) assertEquals(ranks(1, n - 2), method.apply(values));
    for (int i = 0; i < n; i++) values[i] = n - 1 - i;
    for (var method : DISTINCT) assertEquals(ranks(1, n - 2), method.apply(values));
    for (var method : POSITIONAL) assertEquals(ranks(1, n - 2), method.apply(values));
  }

  @Test
  void largeEqualInput() {
    int[] values = new int[100000];
    Arrays.fill(values, 7);
    for (var method : DISTINCT) assertEquals(absent(), method.apply(values));
    for (var method : POSITIONAL) assertEquals(ranks(7, 7), method.apply(values));
    assertEquals(7, values[99999]);
  }

  private static void check(int[] values) {
    int[] before = values.clone();
    TreeSet<Integer> unique = new TreeSet<>();
    for (int value : values) unique.add(value);
    Integer[] order = unique.toArray(new Integer[0]);
    SecondRanks distinct = order.length < 2 ? absent() : ranks(order[1], order[order.length - 2]);
    int[] sorted = values.clone();
    Arrays.sort(sorted);
    SecondRanks positional =
        sorted.length < 2 ? absent() : ranks(sorted[1], sorted[sorted.length - 2]);
    for (var method : DISTINCT) {
      assertEquals(distinct, method.apply(values));
      assertArrayEquals(before, values);
    }
    for (var method : POSITIONAL) {
      assertEquals(positional, method.apply(values));
      assertArrayEquals(before, values);
    }
  }

  private static SecondRanks absent() {
    return new SecondRanks(OptionalInt.empty(), OptionalInt.empty());
  }

  private static SecondRanks ranks(int small, int large) {
    return new SecondRanks(OptionalInt.of(small), OptionalInt.of(large));
  }
}
