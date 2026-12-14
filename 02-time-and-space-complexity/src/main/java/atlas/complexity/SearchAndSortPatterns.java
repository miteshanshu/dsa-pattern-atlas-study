package atlas.complexity;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public final class SearchAndSortPatterns {
  private SearchAndSortPatterns() {}

  /** Input must be ascending. This method does not spend O(n) checking that contract. */
  public static int binarySearch(int[] sorted, int target) {
    Objects.requireNonNull(sorted, "sorted");
    int low = 0, high = sorted.length - 1;
    while (low <= high) {
      int middle = low + (high - low) / 2;
      if (sorted[middle] == target) return middle;
      if (sorted[middle] < target) low = middle + 1;
      else high = middle - 1;
    }
    return -1;
  }

  /** Returns a sorted copy. Ties are taken from the left run first. */
  public static int[] mergeSort(int[] values) {
    Objects.requireNonNull(values, "values");
    int[] sorted = values.clone();
    mergeRange(sorted, new int[sorted.length], 0, sorted.length);
    return sorted;
  }

  private static void mergeRange(int[] values, int[] buffer, int from, int to) {
    if (to - from < 2) return;
    int middle = from + (to - from) / 2;
    mergeRange(values, buffer, from, middle);
    mergeRange(values, buffer, middle, to);
    int left = from, right = middle, write = from;
    while (left < middle && right < to)
      buffer[write++] = values[left] <= values[right] ? values[left++] : values[right++];
    while (left < middle) buffer[write++] = values[left++];
    while (right < to) buffer[write++] = values[right++];
    System.arraycopy(buffer, from, values, from, to - from);
  }

  /** Ascending heap sort, mutating the given array with constant auxiliary workspace. */
  public static void heapSortInPlace(int[] values) {
    Objects.requireNonNull(values, "values");
    for (int root = values.length / 2 - 1; root >= 0; root--) siftDown(values, root, values.length);
    for (int end = values.length - 1; end > 0; end--) {
      int greatest = values[0];
      values[0] = values[end];
      values[end] = greatest;
      siftDown(values, 0, end);
    }
  }

  private static void siftDown(int[] heap, int root, int end) {
    // root < end/2 means a left child exists, without overflowing 2*root+1.
    while (root < end / 2) {
      int child = 2 * root + 1;
      if (child + 1 < end && heap[child + 1] > heap[child]) child++;
      if (heap[root] >= heap[child]) return;
      int saved = heap[root];
      heap[root] = heap[child];
      heap[child] = saved;
      root = child;
    }
  }

  /** Expected linear time under the hash-table model. Does not change the input. */
  public static boolean containsDuplicate(int[] values) {
    Objects.requireNonNull(values, "values");
    Set<Integer> seen = new HashSet<>();
    for (int value : values) if (!seen.add(value)) return true;
    return false;
  }

  /** Deterministic O(n log n) worst-case alternative with an O(n) preserved-input copy. */
  public static boolean containsDuplicateSorted(int[] values) {
    Objects.requireNonNull(values, "values");
    int[] copy = Arrays.copyOf(values, values.length);
    heapSortInPlace(copy);
    for (int i = 1; i < copy.length; i++) if (copy[i - 1] == copy[i]) return true;
    return false;
  }
}
