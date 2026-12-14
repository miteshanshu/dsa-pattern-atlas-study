package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Optional;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PairSumsTest {
  private static final long[] TARGETS = {-5, -3, -1, 0, 1, 3, 5};

  private static Optional<PairSums.IndexPair> oracle(int[] a, long target, boolean secondFirst) {
    PairSums.IndexPair best = null;
    BigInteger exact = BigInteger.valueOf(target);
    for (int i = 0; i < a.length; i++) {
      for (int j = i + 1; j < a.length; j++) {
        if (BigInteger.valueOf(a[i]).add(BigInteger.valueOf(a[j])).equals(exact)) {
          if (best == null
              || (secondFirst
                  ? j < best.second() || (j == best.second() && i < best.first())
                  : i < best.first() || (i == best.first() && j < best.second()))) {
            best = new PairSums.IndexPair(i, j);
          }
        }
      }
    }
    return Optional.ofNullable(best);
  }

  private static void valid(int[] a, long target, Optional<PairSums.IndexPair> p, boolean exists) {
    assertEquals(exists, p.isPresent());
    if (p.isPresent()) {
      var pair = p.orElseThrow();
      assertTrue(0 <= pair.first() && pair.first() < pair.second() && pair.second() < a.length);
      assertEquals(
          BigInteger.valueOf(target),
          BigInteger.valueOf(a[pair.first()]).add(BigInteger.valueOf(a[pair.second()])));
    }
  }

  private static void checkAll(int[] a, long target) {
    int[] original = a.clone();
    var expected = oracle(a, target, false);
    assertEquals(expected, PairSums.byNestedPairs(a, target));
    assertEquals(oracle(a, target, true), PairSums.byEarlierValue(a, target));
    valid(a, target, PairSums.bySortedCopy(a, target), expected.isPresent());
    assertArrayEquals(original, a);
    int[] sorted = a.clone();
    Arrays.sort(sorted);
    int[] saved = sorted.clone();
    valid(sorted, target, PairSums.inSorted(sorted, target), expected.isPresent());
    assertArrayEquals(saved, sorted);
  }

  @Test
  void officialTwoSumExamples() {
    assertEquals(
        new PairSums.IndexPair(0, 1),
        PairSums.byEarlierValue(new int[] {2, 7, 11, 15}, 9).orElseThrow());
    assertEquals(
        new PairSums.IndexPair(1, 2),
        PairSums.byEarlierValue(new int[] {3, 2, 4}, 6).orElseThrow());
    assertEquals(
        new PairSums.IndexPair(0, 1), PairSums.byEarlierValue(new int[] {3, 3}, 6).orElseThrow());
  }

  @Test
  void officialSortedExamplesUseRepositoryZeroBasedPositions() {
    assertEquals(
        new PairSums.IndexPair(0, 1), PairSums.inSorted(new int[] {2, 7, 11, 15}, 9).orElseThrow());
    assertEquals(
        new PairSums.IndexPair(0, 2), PairSums.inSorted(new int[] {2, 3, 4}, 6).orElseThrow());
    assertEquals(
        new PairSums.IndexPair(0, 1), PairSums.inSorted(new int[] {-1, 0}, -1).orElseThrow());
  }

  @Test
  void emptySingletonAndNoAnswer() {
    for (long target : TARGETS) {
      checkAll(new int[0], target);
      checkAll(new int[] {3}, target);
    }
    checkAll(new int[] {1, 2, 4}, 100);
    checkAll(new int[] {0}, 0);
  }

  @Test
  void duplicatePositionsAreNotDuplicateValues() {
    checkAll(new int[] {3, 3}, 6);
    checkAll(new int[] {0, 0}, 0);
    checkAll(new int[] {3}, 6);
    checkAll(new int[] {0, 0, 0, 0}, 0);
    checkAll(new int[] {-2, -2, -2}, -4);
  }

  @Test
  void eachTieContractIsExplicit() {
    int[] a = {1, 2, 3, 4};
    assertEquals(new PairSums.IndexPair(0, 3), PairSums.byNestedPairs(a, 5).orElseThrow());
    assertEquals(new PairSums.IndexPair(1, 2), PairSums.byEarlierValue(a, 5).orElseThrow());
    assertEquals(new PairSums.IndexPair(0, 3), PairSums.inSorted(a, 5).orElseThrow());
    assertEquals(new PairSums.IndexPair(0, 3), PairSums.bySortedCopy(a, 5).orElseThrow());
    assertEquals(
        new PairSums.IndexPair(0, 2),
        PairSums.byEarlierValue(new int[] {2, 2, 3}, 5).orElseThrow());
  }

  @Test
  void sortedCopyReturnsOriginalPositionsWithoutMutation() {
    int[] a = {3, 2, 4};
    int[] saved = a.clone();
    assertEquals(new PairSums.IndexPair(1, 2), PairSums.bySortedCopy(a, 6).orElseThrow());
    assertArrayEquals(saved, a);
    checkAll(new int[] {9, -4, 7, 2, -4}, -8);
  }

  @Test
  void fullIntSumsDoNotWrap() {
    checkAll(new int[] {Integer.MAX_VALUE, Integer.MAX_VALUE}, 4294967294L);
    checkAll(new int[] {Integer.MIN_VALUE, Integer.MIN_VALUE}, -4294967296L);
    checkAll(new int[] {Integer.MAX_VALUE, 1}, Integer.MIN_VALUE);
    checkAll(new int[] {Integer.MIN_VALUE, -1}, Integer.MAX_VALUE);
    checkAll(new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE}, -1);
  }

  @Test
  void impossibleLongTargetsCannotOverflowComplement() {
    int[] a = {Integer.MIN_VALUE, -1, 0, 1, Integer.MAX_VALUE};
    for (long t :
        new long[] {
          Long.MIN_VALUE,
          Long.MAX_VALUE,
          Long.MIN_VALUE + 1,
          Long.MAX_VALUE - 1,
          -4294967297L,
          4294967295L
        }) checkAll(a, t);
    checkAll(new int[] {Integer.MIN_VALUE, 0}, 2147483648L);
  }

  @Test
  void nullAndInvalidPairContracts() {
    assertThrows(NullPointerException.class, () -> PairSums.byNestedPairs(null, 0));
    assertThrows(NullPointerException.class, () -> PairSums.byEarlierValue(null, Long.MAX_VALUE));
    assertThrows(NullPointerException.class, () -> PairSums.inSorted(null, 0));
    assertThrows(NullPointerException.class, () -> PairSums.bySortedCopy(null, 0));
    assertThrows(IllegalArgumentException.class, () -> new PairSums.IndexPair(-1, 1));
    assertThrows(IllegalArgumentException.class, () -> new PairSums.IndexPair(1, 1));
    assertThrows(IllegalArgumentException.class, () -> new PairSums.IndexPair(2, 1));
  }

  @Test
  void sortedValidationRunsBeforeAnyEarlyAnswer() {
    assertThrows(IllegalArgumentException.class, () -> PairSums.inSorted(new int[] {1, 3, 2}, 3));
    assertThrows(
        IllegalArgumentException.class, () -> PairSums.inSorted(new int[] {2, 1}, Long.MAX_VALUE));
    assertThrows(
        IllegalArgumentException.class, () -> PairSums.inSorted(new int[] {0, 4, 3, 0}, 0));
    checkAll(new int[] {1, 9, 2, 6}, 8);
  }

  @Test
  void exhaustiveFiveValueArraysThroughLengthSix() {
    int arrays = 0;
    for (int n = 0; n <= 6; n++) {
      int possibilities = 1;
      for (int i = 0; i < n; i++) possibilities *= 5;
      for (int mask = 0; mask < possibilities; mask++) {
        int[] a = new int[n];
        int x = mask;
        for (int i = 0; i < n; i++) {
          a[i] = x % 5 - 2;
          x /= 5;
        }
        for (long target : TARGETS) checkAll(a, target);
        arrays++;
      }
    }
    assertEquals(19531, arrays);
  }

  @Test
  void seededFullIntArraysAndArbitraryLongTargets() {
    Random random = new Random(15167);
    int[] special = {Integer.MIN_VALUE, Integer.MAX_VALUE, -1, 0, 1};
    for (int trial = 0; trial < 700; trial++) {
      int[] a = new int[random.nextInt(25)];
      for (int i = 0; i < a.length; i++)
        a[i] = random.nextBoolean() ? random.nextInt() : special[random.nextInt(special.length)];
      checkAll(a, random.nextLong());
      if (a.length >= 2) {
        int first = random.nextInt(a.length - 1),
            second = first + 1 + random.nextInt(a.length - first - 1);
        checkAll(a, (long) a[first] + a[second]);
      }
    }
  }

  @Test
  void officialMaximumUnsortedScale() {
    int[] a = new int[10000];
    Arrays.fill(a, 4);
    a[123] = 7;
    a[9999] = 9;
    var expected = new PairSums.IndexPair(123, 9999);
    assertEquals(expected, PairSums.byEarlierValue(a, 16).orElseThrow());
    assertEquals(expected, PairSums.bySortedCopy(a, 16).orElseThrow());
    assertEquals(7, a[123]);
    assertEquals(9, a[9999]);
  }

  @Test
  void officialMaximumSortedScaleAndCompleteValidation() {
    int[] a = new int[30000];
    Arrays.fill(a, 3);
    a[0] = -1000;
    a[a.length - 1] = 1000;
    assertEquals(new PairSums.IndexPair(0, 29999), PairSums.inSorted(a, 0).orElseThrow());
    int[] zeros = new int[30000];
    assertTrue(PairSums.inSorted(zeros, 1).isEmpty());
    a[15000] = 2;
    assertThrows(IllegalArgumentException.class, () -> PairSums.inSorted(a, 0));
  }
}
