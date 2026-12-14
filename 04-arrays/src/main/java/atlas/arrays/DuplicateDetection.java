package atlas.arrays;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/** Read-only duplicate existence checks. Null is rejected; empty input has no duplicate. */
public final class DuplicateDetection {
  private DuplicateDetection() {}

  /** Compares each unordered pair, without sorting or changing the input. */
  public static boolean byPairs(int[] values) {
    Objects.requireNonNull(values, "values");
    for (int second = 1; second < values.length; second++) {
      for (int first = 0; first < second; first++) {
        if (values[first] == values[second]) return true;
      }
    }
    return false;
  }

  /** Hash dispersion governs the expected operation cost. Every int value is accepted. */
  public static boolean bySet(int[] values) {
    Objects.requireNonNull(values, "values");
    Set<Integer> seen = new HashSet<>();
    for (int value : values) {
      if (!seen.add(value)) return true;
    }
    return false;
  }

  /**
   * Uses an explicit dense domain [0, domainSize). Validates the entire input before allocating
   * counts or returning a duplicate. A huge domain can exhaust memory; it is not a suitable
   * replacement for a set on sparse or signed integer values.
   */
  public static boolean byFrequency(int[] values, int domainSize) {
    Objects.requireNonNull(values, "values");
    if (domainSize < 0) throw new IllegalArgumentException("negative domain size");
    for (int value : values) {
      if (value < 0 || value >= domainSize) {
        throw new IllegalArgumentException("value outside dense domain");
      }
    }
    if (values.length < 2) return false;
    int[] counts = new int[domainSize];
    for (int value : values) {
      counts[value]++;
      if (counts[value] == 2) return true;
    }
    return false;
  }
}
