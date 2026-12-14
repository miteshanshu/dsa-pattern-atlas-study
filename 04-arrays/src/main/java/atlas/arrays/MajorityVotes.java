package atlas.arrays;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.OptionalInt;

/** Read-only strict-majority searches over arbitrary ints. Empty input has no majority. */
public final class MajorityVotes {
  private MajorityVotes() {}

  /** O(n squared) worst-case time, O(1) auxiliary storage. */
  public static OptionalInt byRescanning(int[] values) {
    Objects.requireNonNull(values, "values");
    for (int value : values) {
      int copies = 0;
      for (int item : values) if (item == value) copies++;
      if (copies > values.length / 2) return OptionalInt.of(value);
    }
    return OptionalInt.empty();
  }

  /** Expected O(n) time under suitable hash dispersion, O(d) distinct-key storage. */
  public static OptionalInt byFrequency(int[] values) {
    Objects.requireNonNull(values, "values");
    Map<Integer, Integer> counts = new HashMap<>();
    for (int value : values) {
      int copies = counts.getOrDefault(value, 0) + 1;
      counts.put(value, copies);
      // The denominator is the complete input length, not the prefix length.
      if (copies > values.length / 2) return OptionalInt.of(value);
    }
    return OptionalInt.empty();
  }

  /** O(n) time, O(1) auxiliary storage; verifies existence in a second pass. */
  public static OptionalInt byVoting(int[] values) {
    Objects.requireNonNull(values, "values");
    int candidate = 0;
    int balance = 0;
    for (int value : values) {
      if (balance == 0) {
        candidate = value;
        balance = 1;
      } else if (value == candidate) {
        balance++;
      } else {
        balance--;
      }
    }
    // A zero residual proves that every occurrence was paired with a different one.
    if (balance == 0) return OptionalInt.empty();
    int copies = 0;
    for (int value : values) if (value == candidate) copies++;
    return copies > values.length / 2 ? OptionalInt.of(candidate) : OptionalInt.empty();
  }
}
