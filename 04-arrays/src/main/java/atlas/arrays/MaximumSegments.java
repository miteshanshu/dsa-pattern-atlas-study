package atlas.arrays;

import java.util.Objects;

/** Nonempty contiguous ranges. Equal sums prefer the earlier start, then earlier end. */
public final class MaximumSegments {
  private MaximumSegments() {}

  public record Segment(long sum, int startInclusive, int endExclusive) {}

  static void requireNonempty(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length == 0) throw new IllegalArgumentException("a nonempty array is required");
  }

  private static Segment better(Segment best, long sum, int start, int end) {
    if (sum > best.sum()
        || (sum == best.sum()
            && (start < best.startInclusive()
                || (start == best.startInclusive() && end < best.endExclusive())))) {
      return new Segment(sum, start, end);
    }
    return best;
  }

  public static Segment byRecomputation(int[] values) {
    requireNonempty(values);
    Segment best = new Segment(values[0], 0, 1);
    for (int start = 0; start < values.length; start++) {
      for (int end = start; end < values.length; end++) {
        long sum = 0;
        for (int i = start; i <= end; i++) sum += values[i];
        best = better(best, sum, start, end + 1);
      }
    }
    return best;
  }

  public static Segment byRunningSums(int[] values) {
    requireNonempty(values);
    Segment best = new Segment(values[0], 0, 1);
    for (int start = 0; start < values.length; start++) {
      long sum = 0;
      for (int end = start; end < values.length; end++) {
        sum += values[end];
        best = better(best, sum, start, end + 1);
      }
    }
    return best;
  }

  public static Segment byPrefixTable(int[] values) {
    requireNonempty(values);
    long[] prefixThrough = new long[values.length];
    long total = 0;
    for (int i = 0; i < values.length; i++) {
      total += values[i];
      prefixThrough[i] = total;
    }
    Segment best = new Segment(values[0], 0, 1);
    for (int start = 0; start < values.length; start++) {
      long before = start == 0 ? 0 : prefixThrough[start - 1];
      for (int end = start; end < values.length; end++) {
        best = better(best, prefixThrough[end] - before, start, end + 1);
      }
    }
    return best;
  }

  public static Segment byMinimumPrefix(int[] values) {
    requireNonempty(values);
    Segment best = new Segment(values[0], 0, 1);
    long prefix = 0;
    long minimum = 0;
    int minimumBoundary = 0;
    for (int i = 0; i < values.length; i++) {
      prefix += values[i];
      // Only boundaries before i + 1 are eligible for this nonempty candidate.
      best = better(best, prefix - minimum, minimumBoundary, i + 1);
      if (prefix < minimum) {
        minimum = prefix;
        minimumBoundary = i + 1;
      }
    }
    return best;
  }

  public static Segment byKadane(int[] values) {
    requireNonempty(values);
    long ending = values[0];
    int start = 0;
    Segment best = new Segment(ending, 0, 1);
    for (int i = 1; i < values.length; i++) {
      // Extending a zero sum preserves the earlier start on a tie.
      if (ending < 0) {
        ending = values[i];
        start = i;
      } else {
        ending += values[i];
      }
      best = better(best, ending, start, i + 1);
    }
    return best;
  }
}
