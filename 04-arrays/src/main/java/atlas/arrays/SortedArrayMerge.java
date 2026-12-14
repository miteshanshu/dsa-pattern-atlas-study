package atlas.arrays;

import java.util.Arrays;
import java.util.Objects;

/** Original checked merging helpers. Inputs are non-decreasing meaningful prefixes. */
public final class SortedArrayMerge {
  private SortedArrayMerge() {}

  public record Work(long comparisons, long writes) {}

  public record Item(int key, String label) {}

  /** Copy-and-sort baseline. Does not exploit the ordered-input promise. */
  public static int[] copyAndSort(int[] left, int[] right) {
    Objects.requireNonNull(left, "left");
    Objects.requireNonNull(right, "right");
    int[] result = Arrays.copyOf(left, Math.addExact(left.length, right.length));
    System.arraycopy(right, 0, result, left.length, right.length);
    Arrays.sort(result);
    return result;
  }

  /** Fresh output, caller inputs untouched. Linear time and output storage. */
  public static int[] forward(int[] left, int[] right) {
    Objects.requireNonNull(left, "left");
    Objects.requireNonNull(right, "right");
    sorted(left, left.length);
    sorted(right, right.length);
    int total = Math.addExact(left.length, right.length);
    int[] result = new int[total];
    int i = 0, j = 0, write = 0;
    while (i < left.length && j < right.length) {
      result[write++] = left[i] <= right[j] ? left[i++] : right[j++];
    }
    while (i < left.length) result[write++] = left[i++];
    while (j < right.length) result[write++] = right[j++];
    return result;
  }

  /**
   * Uses the spare tail of destination, preserving cells after m+n. Source must be distinct.
   * Validation completes before writing. Counts merge-loop key comparisons and assignments only.
   */
  public static Work backward(int[] destination, int m, int[] source, int n) {
    Objects.requireNonNull(destination, "destination");
    Objects.requireNonNull(source, "source");
    if (m < 0 || m > destination.length || n < 0 || n > source.length || n > destination.length - m)
      throw new IllegalArgumentException("prefix/capacity");
    if (destination == source) throw new IllegalArgumentException("distinct source required");
    sorted(destination, m);
    sorted(source, n);
    int i = m - 1, j = n - 1, write = m + n - 1;
    long comparisons = 0, writes = 0;
    while (j >= 0) {
      boolean takeLeft = false;
      if (i >= 0) {
        comparisons++;
        takeLeft = destination[i] > source[j];
      }
      if (takeLeft) destination[write--] = destination[i--];
      else destination[write--] = source[j--];
      writes++;
    }
    return new Work(comparisons, writes);
  }

  /** Stable relative to conceptual left-then-right concatenation. Keeps record identities. */
  public static Item[] forwardItems(Item[] left, Item[] right) {
    Objects.requireNonNull(left, "left");
    Objects.requireNonNull(right, "right");
    items(left, left.length);
    items(right, right.length);
    Item[] result = new Item[Math.addExact(left.length, right.length)];
    int i = 0, j = 0, write = 0;
    while (i < left.length && j < right.length) {
      result[write++] = left[i].key() <= right[j].key() ? left[i++] : right[j++];
    }
    while (i < left.length) result[write++] = left[i++];
    while (j < right.length) result[write++] = right[j++];
    return result;
  }

  /** Fill ties from the right input first because output is being filled backward. */
  public static void backwardItems(Item[] destination, int m, Item[] source, int n) {
    Objects.requireNonNull(destination, "destination");
    Objects.requireNonNull(source, "source");
    if (m < 0 || m > destination.length || n < 0 || n > source.length || n > destination.length - m)
      throw new IllegalArgumentException("prefix/capacity");
    if (destination == source) throw new IllegalArgumentException("distinct source required");
    items(destination, m);
    items(source, n);
    int i = m - 1, j = n - 1, write = m + n - 1;
    while (j >= 0) {
      if (i >= 0 && destination[i].key() > source[j].key()) destination[write--] = destination[i--];
      else destination[write--] = source[j--];
    }
  }

  private static void sorted(int[] values, int size) {
    for (int i = 1; i < size; i++) {
      if (values[i - 1] > values[i]) throw new IllegalArgumentException("non-decreasing required");
    }
  }

  private static void items(Item[] values, int size) {
    Objects.requireNonNull(values, "values");
    for (int i = 0; i < size; i++) Objects.requireNonNull(values[i], "item");
    for (int i = 1; i < size; i++) {
      if (values[i - 1].key() > values[i].key()) throw new IllegalArgumentException("ordered keys");
    }
  }
}
