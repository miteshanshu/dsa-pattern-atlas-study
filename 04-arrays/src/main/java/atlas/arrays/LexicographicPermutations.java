package atlas.arrays;

import java.util.Arrays;
import java.util.Objects;

/** Ascending signed-int lexicographic order; equal values are indistinguishable. */
public final class LexicographicPermutations {
  private LexicographicPermutations() {}

  /**
   * Mutates the same array to its immediate greater arrangement, or wraps to its smallest
   * arrangement. Returns true only when a greater arrangement existed. Empty and singleton arrays
   * return false unchanged. Null is rejected. Worst-case O(n) time, O(1) auxiliary words.
   * Comparisons never subtract values.
   */
  public static boolean nextInPlace(int[] values) {
    Objects.requireNonNull(values, "values");
    int pivot = values.length - 2;
    while (pivot >= 0 && values[pivot] >= values[pivot + 1]) pivot--;
    boolean advanced = pivot >= 0;
    if (advanced) {
      int successor = values.length - 1;
      // The suffix is non-increasing, so the rightmost strict greater is smallest.
      while (values[successor] <= values[pivot]) successor--;
      swap(values, pivot, successor);
    }
    // Also handles no pivot: the entire non-increasing array wraps to minimum.
    reverse(values, pivot + 1, values.length - 1);
    return advanced;
  }

  /**
   * Intermediate approach: same pivot, full suffix scan, then general suffix sort. Same
   * mutation/status contract. O(n log n) worst-case time for primitive sort. This method does not
   * promise constant sort workspace or satisfy problem31's extra-memory requirement; use
   * nextInPlace for the optimized solution.
   */
  public static boolean nextWithSuffixSort(int[] values) {
    Objects.requireNonNull(values, "values");
    int pivot = values.length - 2;
    while (pivot >= 0 && values[pivot] >= values[pivot + 1]) pivot--;
    if (pivot < 0) {
      Arrays.sort(values);
      return false;
    }
    int successor = -1;
    for (int j = pivot + 1; j < values.length; j++) {
      if (values[j] > values[pivot] && (successor < 0 || values[j] < values[successor]))
        successor = j;
    }
    swap(values, pivot, successor);
    Arrays.sort(values, pivot + 1, values.length);
    return true;
  }

  /**
   * Teaching baseline. Enumerates positional permutations, streaming the least greater arrangement.
   * Equal values may produce redundant candidates. O(n*n!) worst-case time and O(n) auxiliary
   * cells/frames, not a stored factorial list. Lengths above eight are rejected before mutation.
   * Same wrap/status contract.
   */
  public static boolean nextByEnumeration(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length > 8) throw new IllegalArgumentException("enumeration limit is eight");
    int[] work = values.clone();
    int[] minimum = values.clone();
    int[] best = values.clone();
    boolean[] found = {false};
    enumerate(work, 0, values, minimum, best, found);
    System.arraycopy(found[0] ? best : minimum, 0, values, 0, values.length);
    return found[0];
  }

  private static void enumerate(
      int[] work, int fixed, int[] original, int[] minimum, int[] best, boolean[] found) {
    if (fixed == work.length) {
      if (Arrays.compare(work, minimum) < 0) System.arraycopy(work, 0, minimum, 0, work.length);
      if (Arrays.compare(work, original) > 0 && (!found[0] || Arrays.compare(work, best) < 0)) {
        System.arraycopy(work, 0, best, 0, work.length);
        found[0] = true;
      }
      return;
    }
    for (int j = fixed; j < work.length; j++) {
      swap(work, fixed, j);
      enumerate(work, fixed + 1, original, minimum, best, found);
      swap(work, fixed, j);
    }
  }

  /**
   * Positive int with the same decimal digits, smallest strictly greater result. No wrap: absent or
   * int-overflowing result is -1. Nonpositive input rejected. O(d) time and O(d) storage for d
   * digits, at most ten for this API.
   */
  public static int nextGreaterDecimal(int number) {
    if (number <= 0) throw new IllegalArgumentException("number must be positive");
    char[] decimal = Integer.toString(number).toCharArray();
    int[] digits = new int[decimal.length];
    for (int i = 0; i < digits.length; i++) digits[i] = decimal[i] - '0';
    if (!nextInPlace(digits)) return -1;
    long candidate = 0;
    for (int digit : digits) candidate = candidate * 10 + digit;
    // Ten decimal digits fit long even when they do not fit int.
    return candidate <= Integer.MAX_VALUE ? (int) candidate : -1;
  }

  private static void reverse(int[] values, int left, int right) {
    while (left < right) swap(values, left++, right--);
  }

  private static void swap(int[] values, int left, int right) {
    int saved = values[left];
    values[left] = values[right];
    values[right] = saved;
  }
}
