package atlas.arrays;

import java.util.Objects;

/** Read-only extrema with the first original index for each tied extreme. */
public final class ArrayExtremaTracker {
  private ArrayExtremaTracker() {}

  public record Snapshot(int minimum, int minimumIndex, int maximum, int maximumIndex) {}

  public static Snapshot separateScans(int[] values) {
    requireValues(values);
    int minimumIndex = 0;
    for (int i = 1; i < values.length; i++) {
      if (values[i] < values[minimumIndex]) minimumIndex = i;
    }
    int maximumIndex = 0;
    for (int i = 1; i < values.length; i++) {
      if (values[i] > values[maximumIndex]) maximumIndex = i;
    }
    return new Snapshot(values[minimumIndex], minimumIndex, values[maximumIndex], maximumIndex);
  }

  public static Snapshot singlePass(int[] values) {
    requireValues(values);
    int minimum = values[0];
    int maximum = values[0];
    int minimumIndex = 0;
    int maximumIndex = 0;
    for (int i = 1; i < values.length; i++) {
      if (values[i] < minimum) {
        minimum = values[i];
        minimumIndex = i;
      }
      if (values[i] > maximum) {
        maximum = values[i];
        maximumIndex = i;
      }
    }
    return new Snapshot(minimum, minimumIndex, maximum, maximumIndex);
  }

  private static void requireValues(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length == 0) throw new IllegalArgumentException("an extreme needs a value");
  }
}
