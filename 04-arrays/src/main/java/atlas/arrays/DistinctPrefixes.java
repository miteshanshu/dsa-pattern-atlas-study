package atlas.arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/** Checked half-open ranges. Mutators return absolute ends; tails are unspecified. */
public final class DistinctPrefixes {
  private DistinctPrefixes() {}

  private static void check(int[] values, int from, int to) {
    Objects.requireNonNull(values, "values");
    Objects.checkFromToIndex(from, to, values.length);
  }

  private static void sorted(int[] values, int from, int to) {
    check(values, from, to);
    for (int at = from; at < to; at++) {
      if (at > from && values[at - 1] > values[at])
        throw new IllegalArgumentException("selected range must be nondecreasing");
    }
  }

  /** Two passes including validation. Equal runs need only the last kept representative. */
  public static int sortedUnique(int[] values, int from, int to) {
    sorted(values, from, to);
    int write = from;
    for (int read = from; read < to; read++) {
      int item = values[read];
      if (write == from || values[write - 1] != item) values[write++] = item;
    }
    return write;
  }

  /** Quadratic stable baseline for arbitrary values, using only the established output prefix. */
  public static int stableByPrefixScan(int[] values, int from, int to) {
    check(values, from, to);
    int write = from;
    for (int read = from; read < to; read++) {
      int item = values[read];
      int at = from;
      while (at < write && values[at] != item) at++;
      if (at == write) values[write++] = item;
    }
    return write;
  }

  /** Stable encounter order comes from the scan, never HashSet iteration. */
  public static int stableByHash(int[] values, int from, int to) {
    check(values, from, to);
    Set<Integer> seen = new HashSet<>();
    int write = from;
    for (int read = from; read < to; read++) {
      int item = values[read];
      if (seen.add(item)) values[write++] = item;
    }
    return write;
  }

  /**
   * Leaves caller input untouched. Temporary storage has range length; returned storage is exact.
   */
  public static int[] stableCopy(int[] values, int from, int to) {
    check(values, from, to);
    int[] buffer = Arrays.copyOfRange(values, from, to);
    int end = stableByHash(buffer, 0, buffer.length);
    return Arrays.copyOf(buffer, end);
  }
}
