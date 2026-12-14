package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.OptionalInt;
import java.util.Random;
import org.junit.jupiter.api.Test;

class MajorityVotesTest {
  @Test
  void officialExamples() {
    check(new int[] {3, 2, 3}, OptionalInt.of(3));
    check(new int[] {2, 2, 1, 1, 1, 2, 2}, OptionalInt.of(2));
  }

  @Test
  void emptyAndSingle() {
    check(new int[0], OptionalInt.empty());
    for (int value : new int[] {0, -1, Integer.MIN_VALUE, Integer.MAX_VALUE})
      check(new int[] {value}, OptionalInt.of(value));
  }

  @Test
  void strictThresholdRejectsHalf() {
    check(new int[] {1, 1, 2, 2}, OptionalInt.empty());
    check(new int[] {1, 1, 2}, OptionalInt.of(1));
    check(new int[] {1, 1, 2, 2, 1}, OptionalInt.of(1));
  }

  @Test
  void candidateIsNotEvidenceOrMode() {
    check(new int[] {1, 2, 3}, OptionalInt.empty());
    check(new int[] {1, 1, 2, 3, 4}, OptionalInt.empty());
    check(new int[] {9, 9, 9, 1, 2, 3, 4}, OptionalInt.empty());
  }

  @Test
  void resetCanRecoverRealMajority() {
    check(new int[] {1, 2, 3, 4, 5, 5, 5, 5, 5}, OptionalInt.of(5));
    check(new int[] {2, 1, 1}, OptionalInt.of(1));
  }

  @Test
  void signedExtremesAreOrdinaryValues() {
    check(
        new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE},
        OptionalInt.of(Integer.MIN_VALUE));
    check(new int[] {0, -1, 0}, OptionalInt.of(0));
  }

  @Test
  void exactPrefixCountUsesOriginalLength() {
    check(new int[] {1, 1, 2, 2, 2}, OptionalInt.of(2));
    check(new int[] {1, 2, 3, 4}, OptionalInt.empty());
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
  void seededFullSignedArraysAndForcedMajorities() {
    Random r = new Random(411169L);
    for (int run = 0; run < 2000; run++) {
      int[] a = new int[r.nextInt(100)];
      for (int i = 0; i < a.length; i++) a[i] = r.nextBoolean() ? r.nextInt() : r.nextInt(7) - 3;
      check(a, oracle(a));
      if (a.length > 0) {
        int winner = r.nextInt();
        Arrays.fill(a, 0, a.length / 2 + 1, winner);
        for (int i = a.length - 1; i > 0; i--) {
          int j = r.nextInt(i + 1);
          int t = a[i];
          a[i] = a[j];
          a[j] = t;
        }
        check(a, OptionalInt.of(winner));
      }
    }
  }

  @Test
  void officialMaximumDoesNotNeedQuadraticOracle() {
    int[] a = new int[50000];
    Arrays.fill(a, 0, 25001, -1000000000);
    for (int i = 25001; i < a.length; i++) a[i] = i;
    int[] before = a.clone();
    assertEquals(OptionalInt.of(-1000000000), MajorityVotes.byVoting(a));
    assertEquals(OptionalInt.of(-1000000000), MajorityVotes.byFrequency(a));
    assertEquals(-1000000000, MajorityElementPractice.majorityElement(a));
    assertArrayEquals(before, a);
  }

  @Test
  void wrappersRejectMissingAnswer() {
    for (int[] a : new int[][] {new int[0], {1, 2}, {1, 2, 3}}) {
      assertThrows(IllegalArgumentException.class, () -> MajorityElementPractice.byRescanning(a));
      assertThrows(IllegalArgumentException.class, () -> MajorityElementPractice.byFrequency(a));
      assertThrows(
          IllegalArgumentException.class, () -> MajorityElementPractice.majorityElement(a));
    }
  }

  @Test
  void allNullPathsReject() {
    assertThrows(NullPointerException.class, () -> MajorityVotes.byRescanning(null));
    assertThrows(NullPointerException.class, () -> MajorityVotes.byFrequency(null));
    assertThrows(NullPointerException.class, () -> MajorityVotes.byVoting(null));
    assertThrows(NullPointerException.class, () -> MajorityElementPractice.byRescanning(null));
    assertThrows(NullPointerException.class, () -> MajorityElementPractice.byFrequency(null));
    assertThrows(NullPointerException.class, () -> MajorityElementPractice.majorityElement(null));
  }

  private static OptionalInt oracle(int[] a) {
    int[] sorted = a.clone();
    Arrays.sort(sorted);
    for (int start = 0; start < sorted.length; ) {
      int end = start + 1;
      while (end < sorted.length && sorted[end] == sorted[start]) end++;
      if (end - start > sorted.length / 2) return OptionalInt.of(sorted[start]);
      start = end;
    }
    return OptionalInt.empty();
  }

  private static void check(int[] a, OptionalInt expected) {
    int[] before = a.clone();
    assertEquals(expected, MajorityVotes.byRescanning(a));
    assertEquals(expected, MajorityVotes.byFrequency(a));
    assertEquals(expected, MajorityVotes.byVoting(a));
    if (expected.isPresent()) {
      assertEquals(expected.getAsInt(), MajorityElementPractice.byRescanning(a));
      assertEquals(expected.getAsInt(), MajorityElementPractice.byFrequency(a));
      assertEquals(expected.getAsInt(), MajorityElementPractice.majorityElement(a));
    }
    assertArrayEquals(before, a);
  }
}
