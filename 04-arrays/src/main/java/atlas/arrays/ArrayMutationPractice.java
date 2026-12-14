package atlas.arrays;

import java.util.Objects;

/** Each method states its own fixed-length or returned-prefix output contract. */
public final class ArrayMutationPractice {
  private ArrayMutationPractice() {}

  /** Repeated right shifts, skipping each inserted zero. Mutates in quadratic worst-case time. */
  public static void duplicateZerosByShifting(int[] values) {
    Objects.requireNonNull(values, "values");
    for (int i = 0; i < values.length; i++) {
      if (values[i] == 0) {
        if (i == values.length - 1) break;
        for (int read = values.length - 2; read >= i; read--) values[read + 1] = values[read];
        i++;
      }
    }
  }

  /** Linear-time extra-array alternative. Copies the whole required fixed-length output back. */
  public static void duplicateZerosWithCopy(int[] values) {
    Objects.requireNonNull(values, "values");
    int[] result = new int[values.length];
    int write = 0;
    for (int value : values) {
      if (write == result.length) break;
      result[write++] = value;
      if (value == 0 && write < result.length) result[write++] = 0;
    }
    System.arraycopy(result, 0, values, 0, values.length);
  }

  /** Backfills the virtual expanded sequence, writing only positions inside original capacity. */
  public static void duplicateZerosBackward(int[] values) {
    Objects.requireNonNull(values, "values");
    int zeroes = 0;
    for (int value : values) if (value == 0) zeroes++;
    long write = (long) values.length + zeroes - 1;
    for (int read = values.length - 1; read >= 0; read--) {
      int original = values[read];
      if (write < values.length) values[(int) write] = original;
      write--;
      if (original == 0) {
        if (write < values.length) values[(int) write] = 0;
        write--;
      }
    }
  }

  /** Stable baseline. Checks sortedness first, then repeatedly closes duplicate gaps. */
  public static int uniqueByDeleting(int[] sorted) {
    requireSorted(sorted);
    int size = sorted.length;
    int read = 1;
    while (read < size) {
      if (sorted[read] == sorted[read - 1])
        size = ArrayRangeEdits.eraseInterval(sorted, size, read, read + 1);
      else read++;
    }
    return size;
  }

  /**
   * Two linear passes: validate nondecreasing input, then retain one representative of each run.
   */
  public static int uniqueByCompaction(int[] sorted) {
    requireSorted(sorted);
    if (sorted.length == 0) return 0;
    int write = 1;
    for (int read = 1; read < sorted.length; read++) {
      if (sorted[read] != sorted[write - 1]) sorted[write++] = sorted[read];
    }
    return write;
  }

  private static void requireSorted(int[] sorted) {
    Objects.requireNonNull(sorted, "sorted");
    for (int i = 1; i < sorted.length; i++) {
      if (sorted[i - 1] > sorted[i])
        throw new IllegalArgumentException("input must be nondecreasing");
    }
  }
}
