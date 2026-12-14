package atlas.arrays;

import java.util.Objects;

/** Recognizes a rotated nondecreasing order without rearranging or sorting the input. */
public final class SortedRotationPractice {
  private SortedRotationPractice() {}

  public static boolean byEveryCut(int[] values) {
    requireNonempty(values);
    for (int start = 0; start < values.length; start++) {
      int previous = start;
      boolean sorted = true;
      for (int used = 1; used < values.length; used++) {
        int next = previous + 1 == values.length ? 0 : previous + 1;
        if (values[previous] > values[next]) {
          sorted = false;
          break;
        }
        previous = next;
      }
      if (sorted) return true;
    }
    return false;
  }

  public static boolean check(int[] values) {
    requireNonempty(values);
    int drops = 0;
    for (int i = 0; i < values.length; i++) {
      int next = i + 1 == values.length ? 0 : i + 1;
      if (values[i] > values[next] && ++drops > 1) return false;
    }
    return true;
  }

  private static void requireNonempty(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length == 0) throw new IllegalArgumentException("nonempty input required");
  }
}
