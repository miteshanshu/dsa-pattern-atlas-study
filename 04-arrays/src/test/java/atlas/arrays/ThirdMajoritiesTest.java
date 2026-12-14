package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ThirdMajoritiesTest {
  @Test
  void officialExamples() {
    check(new int[] {3, 2, 3}, List.of(3));
    check(new int[] {1}, List.of(1));
    check(new int[] {1, 2}, List.of(1, 2));
  }

  @Test
  void emptyAndBoundaryLengths() {
    check(new int[0], List.of());
    check(new int[] {2, 1}, List.of(1, 2));
    check(new int[] {1, 2, 3}, List.of());
    check(new int[] {1, 1, 2}, List.of(1));
  }

  @Test
  void twoQualifyingValuesAndStrictThreshold() {
    check(new int[] {2, 1, 2, 1, 2, 1, 3}, List.of(1, 2));
    check(new int[] {1, 1, 2, 2, 3, 3}, List.of());
    check(new int[] {1, 1, 1, 2, 2, 2, 3}, List.of(1, 2));
  }

  @Test
  void staleCandidatesAndVacancyMatching() {
    check(new int[] {1, 2, 3, 2, 2}, List.of(2));
    check(new int[] {1, 2, 3, 3}, List.of(3));
    check(new int[] {1, 2, 3, 4, 5, 6}, List.of());
    check(new int[] {1, 2, 2, 3, 2}, List.of(2));
  }

  @Test
  void signedExtremesSortWithoutSubtraction() {
    check(
        new int[] {Integer.MAX_VALUE, Integer.MIN_VALUE},
        List.of(Integer.MIN_VALUE, Integer.MAX_VALUE));
    check(new int[] {0, -1, 0, -1, 7}, List.of(-1, 0));
  }

  @Test
  void exhaustiveFourValueArrays() {
    int checked = 0;
    for (int length = 0; length <= 8; length++) {
      int total = 1;
      for (int i = 0; i < length; i++) total *= 4;
      for (int code = 0; code < total; code++) {
        int rest = code;
        int[] a = new int[length];
        for (int i = 0; i < length; i++) {
          a[i] = new int[] {Integer.MIN_VALUE, 0, 1, Integer.MAX_VALUE}[rest % 4];
          rest /= 4;
        }
        check(a, oracle(a));
        checked++;
      }
    }
    assertEquals(87381, checked);
  }

  @Test
  void seededArraysAndPermutations() {
    Random r = new Random(411229L);
    for (int run = 0; run < 2500; run++) {
      int[] a = new int[r.nextInt(110)];
      for (int i = 0; i < a.length; i++) a[i] = r.nextBoolean() ? r.nextInt() : r.nextInt(7) - 3;
      List<Integer> expected = oracle(a);
      check(a, expected);
      for (int i = a.length - 1; i > 0; i--) {
        int j = r.nextInt(i + 1);
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
      }
      check(a, expected);
    }
  }

  @Test
  void officialMaximumWithTwoQualifiers() {
    int[] a = new int[50000];
    Arrays.fill(a, 0, 16667, -1000000000);
    Arrays.fill(a, 16667, 33334, 1000000000);
    for (int i = 33334; i < a.length; i++) a[i] = i;
    int[] before = a.clone();
    List<Integer> expected = List.of(-1000000000, 1000000000);
    assertEquals(expected, ThirdMajorities.byFrequency(a));
    assertEquals(expected, ThirdMajorities.majorityElement(a));
    assertArrayEquals(before, a);
  }

  @Test
  void independentMutableOutputs() {
    for (int approach = 0; approach < 3; approach++) {
      int[] a = {2, 1};
      List<Integer> result =
          approach == 0
              ? ThirdMajorities.byRescanning(a)
              : approach == 1 ? ThirdMajorities.byFrequency(a) : ThirdMajorities.majorityElement(a);
      result.clear();
      result.add(42);
      assertArrayEquals(new int[] {2, 1}, a);
      assertEquals(List.of(1, 2), ThirdMajorities.majorityElement(a));
    }
  }

  @Test
  void allNullPathsReject() {
    assertThrows(NullPointerException.class, () -> ThirdMajorities.byRescanning(null));
    assertThrows(NullPointerException.class, () -> ThirdMajorities.byFrequency(null));
    assertThrows(NullPointerException.class, () -> ThirdMajorities.majorityElement(null));
  }

  private static List<Integer> oracle(int[] a) {
    int[] sorted = a.clone();
    Arrays.sort(sorted);
    List<Integer> answer = new ArrayList<>();
    for (int start = 0; start < sorted.length; ) {
      int end = start + 1;
      while (end < sorted.length && sorted[end] == sorted[start]) end++;
      if (end - start > sorted.length / 3) answer.add(sorted[start]);
      start = end;
    }
    return answer;
  }

  private static void check(int[] a, List<Integer> expected) {
    int[] before = a.clone();
    assertEquals(expected, ThirdMajorities.byRescanning(a));
    assertEquals(expected, ThirdMajorities.byFrequency(a));
    assertEquals(expected, ThirdMajorities.majorityElement(a));
    assertArrayEquals(before, a);
  }
}
