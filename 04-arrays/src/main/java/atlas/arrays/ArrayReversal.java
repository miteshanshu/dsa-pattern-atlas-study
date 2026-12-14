package atlas.arrays;

import java.util.Objects;

/** Reversal preserves occurrences, not sortedness or the caller's old order. */
public final class ArrayReversal {
  private ArrayReversal() {}

  /** A fresh whole-array result; even empty input gets a separate object. */
  public static int[] reversedCopy(int[] values) {
    Objects.requireNonNull(values, "values");
    return copyReversedRange(values, 0, values.length);
  }

  /** Copies only [from,to), in reverse order, without changing any input slot. */
  public static int[] copyReversedRange(int[] values, int from, int to) {
    Objects.requireNonNull(values, "values");
    Objects.checkFromToIndex(from, to, values.length);
    int[] result = new int[to - from];
    for (int offset = 0; offset < result.length; offset++) {
      result[offset] = values[to - 1 - offset];
    }
    return result;
  }

  /** Changes caller-owned storage with constant auxiliary workspace. */
  public static void reverseInPlace(int[] values) {
    Objects.requireNonNull(values, "values");
    reverseRangeInPlace(values, 0, values.length);
  }

  /** Validates the complete half-open range before the first write. */
  public static void reverseRangeInPlace(int[] values, int from, int to) {
    Objects.requireNonNull(values, "values");
    Objects.checkFromToIndex(from, to, values.length);
    int left = from;
    int right = to - 1;
    while (left < right) {
      int saved = values[left];
      values[left] = values[right];
      values[right] = saved;
      left++;
      right--;
    }
  }
}
