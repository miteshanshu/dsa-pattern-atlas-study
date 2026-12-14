package atlas.arrays;

import java.util.Objects;

/** Direction follows data dependencies. All int values and empty arrays are accepted. */
public final class ArrayTraversalPatterns {
  private ArrayTraversalPatterns() {}

  /** Read-only baseline; repeated candidate sums can take quadratic time. */
  public static int pivotByRescan(int[] values) {
    Objects.requireNonNull(values, "values");
    for (int candidate = 0; candidate < values.length; candidate++) {
      long left = 0, right = 0;
      for (int i = 0; i < candidate; i++) left += values[i];
      for (int i = candidate + 1; i < values.length; i++) right += values[i];
      if (left == right) return candidate;
    }
    return -1;
  }

  /** Two passes, constant auxiliary state, and the first matching index. */
  public static int pivotWithTotal(int[] values) {
    Objects.requireNonNull(values, "values");
    long total = 0;
    for (int value : values) total += value;
    long left = 0;
    for (int i = 0; i < values.length; i++) {
      long right = total - left - values[i];
      if (left == right) return i;
      left += values[i];
    }
    return -1;
  }

  /** Mutates from left to right, but each suffix read is still original. */
  public static int[] replaceRightByRescan(int[] values) {
    Objects.requireNonNull(values, "values");
    for (int i = 0; i < values.length - 1; i++) {
      int best = values[i + 1];
      for (int j = i + 2; j < values.length; j++) best = Math.max(best, values[j]);
      values[i] = best;
    }
    if (values.length > 0) values[values.length - 1] = -1;
    return values;
  }

  /** Fresh-output alternative; the sentinel belongs only to the final output slot. */
  public static int[] rightMaximumCopy(int[] values) {
    Objects.requireNonNull(values, "values");
    int[] result = new int[values.length];
    if (values.length == 0) return result;
    result[values.length - 1] = -1;
    int rightMaximum = values[values.length - 1];
    for (int i = values.length - 2; i >= 0; i--) {
      result[i] = rightMaximum;
      rightMaximum = Math.max(rightMaximum, values[i]);
    }
    return result;
  }

  /** Save each old value before writing, then extend the original suffix summary. */
  public static int[] replaceRightInPlace(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length == 0) return values;
    int rightMaximum = values[values.length - 1];
    values[values.length - 1] = -1;
    for (int i = values.length - 2; i >= 0; i--) {
      int original = values[i];
      values[i] = rightMaximum;
      rightMaximum = Math.max(rightMaximum, original);
    }
    return values;
  }
}
