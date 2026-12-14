package atlas.arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Read-only inputs; unique output follows second-input encounter order, stronger than official349.
 */
public final class UniqueIntersectionPractice {
  private UniqueIntersectionPractice() {}

  private static void check(int[] first, int[] second) {
    Objects.requireNonNull(first, "first");
    Objects.requireNonNull(second, "second");
  }

  /** Nested membership and output-prefix scans. No set and no sorting of caller input. */
  public static int[] byScanning(int[] first, int[] second) {
    check(first, second);
    int[] output = new int[Math.min(first.length, second.length)];
    int write = 0;
    for (int item : second) {
      boolean present = false;
      for (int value : first)
        if (value == item) {
          present = true;
          break;
        }
      if (!present) continue;
      int at = 0;
      while (at < write && output[at] != item) at++;
      if (at == write) output[write++] = item;
    }
    return Arrays.copyOf(output, write);
  }

  /** Successful removal is both a membership test and a one-output-per-value guard. */
  public static int[] intersection(int[] first, int[] second) {
    check(first, second);
    Set<Integer> available = new HashSet<>();
    for (int item : first) available.add(item);
    int[] output = new int[Math.min(first.length, second.length)];
    int write = 0;
    for (int item : second) if (available.remove(item)) output[write++] = item;
    return Arrays.copyOf(output, write);
  }
}
