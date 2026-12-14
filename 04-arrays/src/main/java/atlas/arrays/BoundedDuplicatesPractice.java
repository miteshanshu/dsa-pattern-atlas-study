package atlas.arrays;

import java.util.Objects;

/** Official80 keeps at most two copies of each sorted value. Course also accepts empty/all ints. */
public final class BoundedDuplicatesPractice {
  private BoundedDuplicatesPractice() {}

  private static void check(int[] values) {
    Objects.requireNonNull(values, "values");
    for (int i = 1; i < values.length; i++) {
      if (values[i - 1] > values[i])
        throw new IllegalArgumentException("input must be nondecreasing");
    }
  }

  /** Quadratic constant-state baseline. Recheck a replacement after deleting a third copy. */
  public static int byDeleting(int[] values) {
    check(values);
    int end = values.length;
    int read = 2;
    while (read < end) {
      if (values[read] == values[read - 2]) {
        for (int at = read + 1; at < end; at++) values[at - 1] = values[at];
        end--;
      } else read++;
    }
    return end;
  }

  /** Linear run-counter alternative; validation occurs before all writes. */
  public static int byRunCount(int[] values) {
    check(values);
    int write = 0;
    int previous = 0;
    int copies = 0;
    for (int read = 0; read < values.length; read++) {
      int item = values[read];
      if (read == 0 || item != previous) copies = 0;
      previous = item;
      if (copies < 2) {
        values[write++] = item;
        copies++;
      }
    }
    return write;
  }

  /** Linear constant-state retained-prefix test, not a comparison with original read minus two. */
  public static int atMostTwo(int[] values) {
    check(values);
    int write = 0;
    for (int read = 0; read < values.length; read++) {
      int item = values[read];
      if (write < 2 || values[write - 2] != item) values[write++] = item;
    }
    return write;
  }
}
