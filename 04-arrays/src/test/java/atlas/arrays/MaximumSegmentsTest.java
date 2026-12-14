package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Random;
import java.util.function.Function;
import org.junit.jupiter.api.Test;

class MaximumSegmentsTest {
  private static final java.util.List<Function<int[], MaximumSegments.Segment>> METHODS =
      java.util.List.of(
          MaximumSegments::byRecomputation,
          MaximumSegments::byRunningSums,
          MaximumSegments::byPrefixTable,
          MaximumSegments::byMinimumPrefix,
          MaximumSegments::byKadane);

  // Copy-and-reduce arithmetic and explicit tuple ordering differ from the scans.
  private static MaximumSegments.Segment oracle(int[] a) {
    MaximumSegments.Segment best = null;
    for (int from = 0; from < a.length; from++) {
      for (int to = from + 1; to <= a.length; to++) {
        BigInteger sum =
            Arrays.stream(Arrays.copyOfRange(a, from, to))
                .mapToObj(BigInteger::valueOf)
                .reduce(BigInteger.ZERO, BigInteger::add);
        long total = sum.longValueExact();
        if (best == null
            || total > best.sum()
            || (total == best.sum()
                && (from < best.startInclusive()
                    || (from == best.startInclusive() && to < best.endExclusive())))) {
          best = new MaximumSegments.Segment(total, from, to);
        }
      }
    }
    return best;
  }

  private static void check(int[] a) {
    int[] before = a.clone();
    var expected = oracle(a);
    for (var method : METHODS) {
      assertEquals(expected, method.apply(a), Arrays.toString(a));
      assertArrayEquals(before, a);
    }
  }

  @Test
  void exhaustiveFourValuesThroughLengthSeven() {
    int[] alphabet = {-3, -1, 0, 2};
    for (int length = 1; length <= 7; length++) {
      int cases = 1 << (2 * length);
      for (int mask = 0; mask < cases; mask++) {
        int[] a = new int[length];
        int digits = mask;
        for (int i = 0; i < length; i++) {
          a[i] = alphabet[digits & 3];
          digits >>>= 2;
        }
        check(a);
      }
    }
  }

  @Test
  void seededFullIntInputsUseBigIntegerOracle() {
    Random random = new Random(0x4B4144414E45L);
    for (int trial = 0; trial < 1200; trial++) {
      int[] a = random.ints(1 + random.nextInt(15)).toArray();
      check(a);
    }
  }

  @Test
  void negativeAndZeroTieRangesStayNonempty() {
    check(new int[] {-5, -2, -2});
    check(new int[] {0, 0, 0});
    check(new int[] {0, 2, -2, 2});
    check(new int[] {1, -1, 1});
    assertEquals(
        new MaximumSegments.Segment(-2, 1, 2),
        MaximumSegments.byMinimumPrefix(new int[] {-5, -2, -2}));
    assertEquals(new MaximumSegments.Segment(0, 0, 1), MaximumSegments.byKadane(new int[] {0, 0}));
  }

  @Test
  void signedExtremesDoNotOverflowIntArithmetic() {
    check(new int[] {Integer.MAX_VALUE, Integer.MAX_VALUE});
    check(new int[] {Integer.MIN_VALUE, Integer.MIN_VALUE});
    check(new int[] {Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE});
    check(new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE});
  }

  @Test
  void validationRejectsNullAndEmptyForEveryMethod() {
    for (var method : METHODS) {
      assertThrows(NullPointerException.class, () -> method.apply(null));
      assertThrows(IllegalArgumentException.class, () -> method.apply(new int[0]));
    }
  }

  @Test
  void largeOfficialShapeForBothLinearMethods() {
    int[] values = new int[100000];
    Arrays.fill(values, 10000);
    var expected = new MaximumSegments.Segment(1000000000L, 0, values.length);
    assertEquals(expected, MaximumSegments.byKadane(values));
    assertEquals(expected, MaximumSegments.byMinimumPrefix(values));
    Arrays.fill(values, -10000);
    expected = new MaximumSegments.Segment(-10000, 0, 1);
    assertEquals(expected, MaximumSegments.byKadane(values));
    assertEquals(expected, MaximumSegments.byMinimumPrefix(values));
  }

  @Test
  void minimumPrefixMustBeEarlierThanEnd() {
    assertEquals(
        new MaximumSegments.Segment(-7, 0, 1), MaximumSegments.byMinimumPrefix(new int[] {-7}));
    check(new int[] {4, -9, 7, -1, 7});
  }
}
