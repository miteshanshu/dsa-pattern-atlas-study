package atlas.arrays;

import java.util.Objects;

/**
 * A constrained index-successor graph, not a general integer-array duplicate check. Length is n+1,
 * n >= 1; every value must be in 1..n. Input is never changed.
 */
public final class CycleDuplicate {
  private CycleDuplicate() {}

  /**
   * Returns the repeated value at the cycle entry reachable from index zero. If exactly one value
   * repeats, this is that value. If several values repeat, this returns one of them, not
   * necessarily the smallest or earliest repeated. All shape/range checks run before following any
   * indirect index.
   */
  public static int findRepeated(int[] values) {
    checkShape(values);
    int slow = 0;
    int fast = 0;
    do {
      slow = values[slow];
      fast = values[values[fast]];
    } while (slow != fast);

    int fromStart = 0;
    while (fromStart != slow) {
      fromStart = values[fromStart];
      slow = values[slow];
    }
    return fromStart;
  }

  /** Read-only pair baseline; quadratic time, constant own storage. */
  public static int byPairs(int[] values) {
    checkShape(values);
    for (int second = 1; second < values.length; second++) {
      for (int first = 0; first < second; first++) {
        if (values[first] == values[second]) return values[second];
      }
    }
    throw new AssertionError("validated pigeonhole domain must repeat");
  }

  private static void checkShape(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length < 2) throw new IllegalArgumentException("length must be at least two");
    int n = values.length - 1;
    for (int value : values) {
      if (value < 1 || value > n) {
        throw new IllegalArgumentException("value must be in 1..n");
      }
    }
  }
}
