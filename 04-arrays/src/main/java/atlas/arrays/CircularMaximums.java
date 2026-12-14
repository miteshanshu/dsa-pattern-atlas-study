package atlas.arrays;

/** Each circular range is nonempty and visits each physical position at most once. */
public final class CircularMaximums {
  private CircularMaximums() {}

  public static long byEnumeration(int[] values) {
    MaximumSegments.requireNonempty(values);
    long best = values[0];
    for (int start = 0; start < values.length; start++) {
      long sum = 0;
      int at = start;
      for (int used = 0; used < values.length; used++) {
        sum += values[at];
        best = Math.max(best, sum);
        at = at == values.length - 1 ? 0 : at + 1;
      }
    }
    return best;
  }

  public static long byComplement(int[] values) {
    MaximumSegments.requireNonempty(values);
    long total = values[0];
    long maxEnding = total;
    long minEnding = total;
    long maximum = total;
    long minimum = total;
    for (int i = 1; i < values.length; i++) {
      long value = values[i];
      maxEnding = Math.max(value, maxEnding + value);
      minEnding = Math.min(value, minEnding + value);
      maximum = Math.max(maximum, maxEnding);
      minimum = Math.min(minimum, minEnding);
      total += value;
    }
    // Removing the full array would leave the forbidden empty range.
    if (minimum == total) return maximum;
    return Math.max(maximum, total - minimum);
  }

  public static int forOfficialPractice(int[] nums) {
    return Math.toIntExact(byComplement(nums));
  }
}
