package atlas.arrays;

import java.util.Objects;

/** Balanced nonzero signs, stable within each sign, fresh positive-first output. */
public final class StableSignAlternation {
  private StableSignAlternation() {}

  public static int[] positiveFirstCopy(int[] values) {
    Objects.requireNonNull(values, "values");
    if ((values.length & 1) != 0) throw new IllegalArgumentException("even length required");
    int positives = 0;
    for (int value : values) {
      if (value == 0) throw new IllegalArgumentException("zero has no allowed sign");
      if (value > 0) positives++;
    }
    if (positives != values.length / 2)
      throw new IllegalArgumentException("equal positive and negative counts required");
    int[] output = new int[values.length];
    // Counts are bounded by n/2. Derive an index only when an element is written,
    // so no final one-past odd pointer can overflow for a theoretical huge array.
    int positiveCount = 0;
    int negativeCount = 0;
    for (int value : values) {
      if (value > 0) output[2 * positiveCount++] = value;
      else output[2 * negativeCount++ + 1] = value;
    }
    return output;
  }
}
