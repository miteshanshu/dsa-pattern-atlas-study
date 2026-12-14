package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ReverseTraversalTest {
  @Test
  void bothOfficialExamplesMatchEveryContract() {
    check(new int[] {17, 18, 5, 4, 6, 1}, new int[] {18, 6, 6, 6, 1, -1});
    check(new int[] {400}, new int[] {-1});
  }

  @Test
  void emptyAndSingletonExtensionsKeepIdentityPolicies() {
    check(new int[0], new int[0]);
    check(new int[] {Integer.MIN_VALUE}, new int[] {-1});
  }

  @Test
  void theCurrentValueIsExcludedFromItsOwnAnswer() {
    check(new int[] {100, 2, 1}, new int[] {2, 1, -1});
    check(new int[] {1, 2, 100}, new int[] {100, 100, -1});
  }

  @Test
  void repeatedMaximaAreRetained() {
    check(new int[] {6, 6, 6}, new int[] {6, 6, -1});
  }

  @Test
  void sentinelDoesNotPolluteAnActualNegativeSuffix() {
    check(new int[] {-5, -7}, new int[] {-7, -1});
    check(new int[] {-1, -2, -3}, new int[] {-2, -3, -1});
    check(new int[] {-4, -1, -8}, new int[] {-1, -8, -1});
  }

  @Test
  void extremaAndZeroNeedNoArithmetic() {
    check(
        new int[] {Integer.MIN_VALUE, 0, Integer.MAX_VALUE, Integer.MIN_VALUE},
        new int[] {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, -1});
  }

  @Test
  void preserveOldValueBeforeOverwritingIt() {
    check(new int[] {2, 9, 1}, new int[] {9, 1, -1});
  }

  @Test
  void maximumOfficialLengthAndValueWorkForLinearMethods() {
    int[] values = new int[10000];
    Arrays.fill(values, 100000);
    int[] expected = values.clone();
    expected[9999] = -1;
    assertArrayEquals(expected, ArrayTraversalPatterns.rightMaximumCopy(values));
    assertEquals(100000, values[9999]);
    assertSame(values, ArrayTraversalPatterns.replaceRightInPlace(values));
    assertArrayEquals(expected, values);
  }

  @Test
  void exhaustiveSmallSignedArraysMatchIndependentSuffixOracles() {
    int[] alphabet = {-2, -1, 0, 2};
    for (int length = 0, combinations = 1; length <= 6; length++, combinations *= alphabet.length) {
      for (int code = 0; code < combinations; code++) {
        int[] values = new int[length];
        int remaining = code;
        for (int i = 0; i < length; i++) {
          values[i] = alphabet[remaining % alphabet.length];
          remaining /= alphabet.length;
        }
        check(values, oracle(values));
      }
    }
  }

  @Test
  void seededFullIntArraysMatchIndependentSuffixOracles() {
    Random random = new Random(12990401);
    for (int trial = 0; trial < 4000; trial++) {
      int[] values = random.ints(random.nextInt(49)).toArray();
      check(values, oracle(values));
    }
  }

  @Test
  void everyEntryPointRejectsNull() {
    assertThrows(
        NullPointerException.class, () -> ArrayTraversalPatterns.replaceRightByRescan(null));
    assertThrows(NullPointerException.class, () -> ArrayTraversalPatterns.rightMaximumCopy(null));
    assertThrows(
        NullPointerException.class, () -> ArrayTraversalPatterns.replaceRightInPlace(null));
  }

  private static int[] oracle(int[] values) {
    int[] result = new int[values.length];
    for (int i = 0; i < values.length; i++)
      result[i] =
          i == values.length - 1
              ? -1
              : Arrays.stream(values, i + 1, values.length).max().orElseThrow();
    return result;
  }

  private static void check(int[] values, int[] expected) {
    int[] before = values.clone();
    int[] copy = ArrayTraversalPatterns.rightMaximumCopy(values);
    assertArrayEquals(expected, copy);
    assertNotSame(values, copy);
    assertArrayEquals(before, values);
    int[] direct = values.clone();
    assertSame(direct, ArrayTraversalPatterns.replaceRightByRescan(direct));
    assertArrayEquals(expected, direct);
    int[] reverse = values.clone();
    assertSame(reverse, ArrayTraversalPatterns.replaceRightInPlace(reverse));
    assertArrayEquals(expected, reverse);
    assertArrayEquals(before, values);
  }
}
