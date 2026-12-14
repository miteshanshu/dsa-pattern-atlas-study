package atlas.arrays;

import java.util.Objects;

/** Binary partitioning is a grouping contract, not sorting or alternation. */
public final class BinaryPartitions {
  private BinaryPartitions() {}

  /** Mutates values, returns first odd index. Order within either group is not promised. */
  public static int evensFirstInPlace(int[] values) {
    Objects.requireNonNull(values, "values");
    int left = 0;
    int right = values.length;
    while (left < right) {
      if ((values[left] & 1) == 0) {
        left++;
      } else {
        int saved = values[left];
        values[left] = values[--right];
        values[right] = saved;
        // The new left value is still unclassified. Do not advance left here.
      }
    }
    return left;
  }

  /** Same-direction partition. Zero belongs to the nonnegative group. */
  public static int negativesFirstInPlace(int[] values) {
    Objects.requireNonNull(values, "values");
    int write = 0;
    for (int read = 0; read < values.length; read++) {
      if (values[read] < 0) {
        int saved = values[write];
        values[write++] = values[read];
        values[read] = saved;
      }
    }
    return write;
  }

  /** Fresh output, even group and odd group each keep input encounter order. */
  public static int[] stableEvensFirstCopy(int[] values) {
    Objects.requireNonNull(values, "values");
    int evens = 0;
    for (int value : values) if ((value & 1) == 0) evens++;
    int[] output = new int[values.length];
    int evenWrite = 0;
    int oddWrite = evens;
    for (int value : values) {
      if ((value & 1) == 0) output[evenWrite++] = value;
      else output[oddWrite++] = value;
    }
    return output;
  }
}
