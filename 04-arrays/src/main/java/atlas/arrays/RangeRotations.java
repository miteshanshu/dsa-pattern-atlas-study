package atlas.arrays;

import java.util.Objects;

/** Signed right rotations of checked half-open ranges; payloads may be any int. */
public final class RangeRotations {
  private RangeRotations() {}

  public static int step(long distance, int length) {
    if (length < 0) throw new IllegalArgumentException("negative length");
    return length == 0 ? 0 : (int) Math.floorMod(distance, (long) length);
  }

  /** Returns only the rotated range in a fresh object, including an empty result. */
  public static int[] copiedRange(int[] values, int from, int to, long distance) {
    int length = checkedLength(values, from, to);
    int[] result = new int[length];
    int shift = step(distance, length);
    for (int old = 0; old < length; old++) {
      int destination = (int) (((long) old + shift) % length);
      result[destination] = values[from + old];
    }
    return result;
  }

  public static void bySteps(int[] values, int from, int to, long distance) {
    int length = checkedLength(values, from, to);
    int shift = step(distance, length);
    for (int round = 0; round < shift; round++) {
      int savedLast = values[to - 1];
      for (int at = to - 1; at > from; at--) values[at] = values[at - 1];
      values[from] = savedLast;
    }
  }

  public static void byReversals(int[] values, int from, int to, long distance) {
    int length = checkedLength(values, from, to);
    int shift = step(distance, length);
    if (shift == 0) return;
    int split = to - shift;
    reverse(values, from, split);
    reverse(values, split, to);
    reverse(values, from, to);
  }

  private static void reverse(int[] values, int from, int to) {
    for (int left = from, right = to - 1; left < right; left++, right--) {
      int saved = values[left];
      values[left] = values[right];
      values[right] = saved;
    }
  }

  public static void byCycles(int[] values, int from, int to, long distance) {
    int length = checkedLength(values, from, to);
    int shift = step(distance, length);
    if (shift == 0) return;
    int cycles = gcd(length, shift);
    for (int start = 0; start < cycles; start++) {
      int position = start;
      int carried = values[from + start];
      do {
        int destination = (int) (((long) position + shift) % length);
        int displaced = values[from + destination];
        values[from + destination] = carried;
        carried = displaced;
        position = destination;
      } while (position != start);
    }
  }

  private static int gcd(int a, int b) {
    while (b != 0) {
      int remainder = a % b;
      a = b;
      b = remainder;
    }
    return a;
  }

  private static int checkedLength(int[] values, int from, int to) {
    Objects.requireNonNull(values, "values");
    Objects.checkFromToIndex(from, to, values.length);
    return to - from;
  }
}
