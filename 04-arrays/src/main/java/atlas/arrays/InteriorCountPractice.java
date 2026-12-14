package atlas.arrays;

import java.util.Objects;

/** Counts occurrences, not distinct values, with a strict smaller and greater witness. */
public final class InteriorCountPractice {
  private InteriorCountPractice() {}

  public static int countByRescanning(int[] values) {
    Objects.requireNonNull(values, "values");
    int result = 0;
    for (int candidate : values) {
      boolean smaller = false;
      boolean greater = false;
      for (int other : values) {
        if (other < candidate) smaller = true;
        if (other > candidate) greater = true;
        if (smaller && greater) break;
      }
      if (smaller && greater) result++;
    }
    return result;
  }

  public static int countWithTwoPasses(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length == 0) return 0;
    int minimum = values[0];
    int maximum = values[0];
    for (int i = 1; i < values.length; i++) {
      if (values[i] < minimum) minimum = values[i];
      if (values[i] > maximum) maximum = values[i];
    }
    int result = 0;
    for (int value : values) {
      if (minimum < value && value < maximum) result++;
    }
    return result;
  }

  public static int countElements(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length == 0) return 0;
    int minimum = values[0];
    int maximum = values[0];
    int minimumCount = 1;
    int maximumCount = 1;
    for (int i = 1; i < values.length; i++) {
      int value = values[i];
      if (value < minimum) {
        minimum = value;
        minimumCount = 1;
      } else if (value == minimum) {
        minimumCount++;
      }
      if (value > maximum) {
        maximum = value;
        maximumCount = 1;
      } else if (value == maximum) {
        maximumCount++;
      }
    }
    if (minimum == maximum) return 0;
    return values.length - minimumCount - maximumCount;
  }
}
