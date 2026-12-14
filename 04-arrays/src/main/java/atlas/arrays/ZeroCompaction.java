package atlas.arrays;

import java.util.Objects;

/** Stable nonzero order in checked ranges, with a completely specified zero suffix. */
public final class ZeroCompaction {
  private ZeroCompaction() {}

  /** Only the selected range is returned; input is unchanged and even empty output is fresh. */
  public static int[] copiedRange(int[] values, int from, int to) {
    check(values, from, to);
    int[] result = new int[to - from];
    int write = 0;
    for (int read = from; read < to; read++) {
      if (values[read] != 0) result[write++] = values[read];
    }
    return result;
  }

  /** Stable adjacent shifts: quadratic worst case, linear scan when no shift is needed. */
  public static int byShifting(int[] values, int from, int to) {
    check(values, from, to);
    int write = from;
    for (int read = from; read < to; read++) {
      if (values[read] != 0) {
        int saved = values[read];
        for (int at = read; at > write; at--) values[at] = values[at - 1];
        values[write++] = saved;
      }
    }
    return write;
  }

  /** Writes each finally different slot once, skipping already-correct values. */
  public static int byOverwrite(int[] values, int from, int to) {
    check(values, from, to);
    int write = from;
    for (int read = from; read < to; read++) {
      int item = values[read];
      if (item != 0) {
        if (values[write] != item) values[write] = item;
        write++;
      }
    }
    for (int at = write; at < to; at++) {
      if (values[at] != 0) values[at] = 0;
    }
    return write;
  }

  /** The processed gap [write,read) stays zero; swaps never read an unread destination. */
  public static int bySwapping(int[] values, int from, int to) {
    check(values, from, to);
    int write = from;
    for (int read = from; read < to; read++) {
      int item = values[read];
      if (item != 0) {
        if (write != read) {
          values[write] = item;
          values[read] = 0;
        }
        write++;
      }
    }
    return write;
  }

  private static void check(int[] values, int from, int to) {
    Objects.requireNonNull(values, "values");
    Objects.checkFromToIndex(from, to, values.length);
  }
}
