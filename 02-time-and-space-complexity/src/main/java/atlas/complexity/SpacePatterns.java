package atlas.complexity;

import java.util.Objects;

public final class SpacePatterns {
  private SpacePatterns() {}

  /** Reverse the same array using only indices and a saved value. */
  public static void reverseInPlace(int[] values) {
    Objects.requireNonNull(values, "values");
    int left = 0, right = values.length - 1;
    while (left < right) {
      int saved = values[left];
      values[left++] = values[right];
      values[right--] = saved;
    }
  }

  /** Return an independent reversed array. The required output has linear size. */
  public static int[] reversedCopy(int[] values) {
    Objects.requireNonNull(values, "values");
    int[] result = new int[values.length];
    for (int i = 0; i < values.length; i++) result[values.length - 1 - i] = values[i];
    return result;
  }
}
