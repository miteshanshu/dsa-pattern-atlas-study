package atlas.arrays;

import java.util.Objects;

/** Four standalone approaches for official 189; every method mutates the supplied object. */
public final class RotateArrayPractice {
  private RotateArrayPractice() {}

  public static void bySteps(int[] values, int distance) {
    int shift = checkedStep(values, distance);
    for (int round = 0; round < shift; round++) {
      int saved = values[values.length - 1];
      for (int i = values.length - 1; i > 0; i--) values[i] = values[i - 1];
      values[0] = saved;
    }
  }

  public static void byBuffer(int[] values, int distance) {
    int shift = checkedStep(values, distance);
    if (shift == 0) return;
    int[] result = new int[values.length];
    for (int source = 0; source < values.length; source++) {
      int destination = (int) (((long) source + shift) % values.length);
      result[destination] = values[source];
    }
    System.arraycopy(result, 0, values, 0, values.length);
  }

  public static void byReversals(int[] values, int distance) {
    int shift = checkedStep(values, distance);
    if (shift == 0) return;
    reverse(values, 0, values.length);
    reverse(values, 0, shift);
    reverse(values, shift, values.length);
  }

  /** The placement count ends the outer loop after all disjoint cycles finish. */
  public static void rotate(int[] values, int distance) {
    int shift = checkedStep(values, distance);
    if (shift == 0) return;
    int placed = 0;
    for (int start = 0; placed < values.length; start++) {
      int current = start;
      int saved = values[start];
      do {
        int next = (int) (((long) current + shift) % values.length);
        int displaced = values[next];
        values[next] = saved;
        saved = displaced;
        current = next;
        placed++;
      } while (current != start);
    }
  }

  private static void reverse(int[] values, int from, int to) {
    int low = from;
    int high = to - 1;
    while (low < high) {
      int saved = values[low];
      values[low++] = values[high];
      values[high--] = saved;
    }
  }

  private static int checkedStep(int[] values, int distance) {
    Objects.requireNonNull(values, "values");
    if (values.length == 0) throw new IllegalArgumentException("nonempty input required");
    if (distance < 0) throw new IllegalArgumentException("nonnegative distance required");
    return distance % values.length;
  }
}
