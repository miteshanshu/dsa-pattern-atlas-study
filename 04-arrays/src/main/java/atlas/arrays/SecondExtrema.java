package atlas.arrays;

import java.util.Objects;
import java.util.OptionalInt;

/** Second ranks under explicit distinct-value and sorted-position policies; input is read-only. */
public final class SecondExtrema {
  private SecondExtrema() {}

  public record SecondRanks(OptionalInt secondSmallest, OptionalInt secondLargest) {
    public SecondRanks {
      Objects.requireNonNull(secondSmallest, "secondSmallest");
      Objects.requireNonNull(secondLargest, "secondLargest");
    }
  }

  public static SecondRanks distinctByTwoScans(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length < 2) return absent();
    int smallest = values[0];
    int largest = values[0];
    for (int value : values) {
      if (value < smallest) smallest = value;
      if (value > largest) largest = value;
    }
    boolean hasSmall = false;
    boolean hasLarge = false;
    int secondSmall = 0;
    int secondLarge = 0;
    for (int value : values) {
      if (value > smallest && (!hasSmall || value < secondSmall)) {
        secondSmall = value;
        hasSmall = true;
      }
      if (value < largest && (!hasLarge || value > secondLarge)) {
        secondLarge = value;
        hasLarge = true;
      }
    }
    return ranks(hasSmall, secondSmall, hasLarge, secondLarge);
  }

  public static SecondRanks distinctByTracking(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length < 2) return absent();
    int smallest = values[0];
    int largest = values[0];
    int secondSmall = 0;
    int secondLarge = 0;
    boolean hasSmall = false;
    boolean hasLarge = false;
    for (int i = 1; i < values.length; i++) {
      int value = values[i];
      if (value < smallest) {
        secondSmall = smallest;
        hasSmall = true;
        smallest = value;
      } else if (value > smallest && (!hasSmall || value < secondSmall)) {
        secondSmall = value;
        hasSmall = true;
      }
      if (value > largest) {
        // The old maximum becomes the second rank before the maximum changes.
        secondLarge = largest;
        hasLarge = true;
        largest = value;
      } else if (value < largest && (!hasLarge || value > secondLarge)) {
        secondLarge = value;
        hasLarge = true;
      }
    }
    return ranks(hasSmall, secondSmall, hasLarge, secondLarge);
  }

  public static SecondRanks positionalByTwoScans(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length < 2) return absent();
    int smallestIndex = 0;
    int largestIndex = 0;
    for (int i = 1; i < values.length; i++) {
      if (values[i] < values[smallestIndex]) smallestIndex = i;
      if (values[i] > values[largestIndex]) largestIndex = i;
    }
    boolean hasSmall = false;
    boolean hasLarge = false;
    int secondSmall = 0;
    int secondLarge = 0;
    for (int i = 0; i < values.length; i++) {
      // Only the chosen occurrence is excluded, not every equal value.
      if (i != smallestIndex && (!hasSmall || values[i] < secondSmall)) {
        secondSmall = values[i];
        hasSmall = true;
      }
      if (i != largestIndex && (!hasLarge || values[i] > secondLarge)) {
        secondLarge = values[i];
        hasLarge = true;
      }
    }
    return ranks(hasSmall, secondSmall, hasLarge, secondLarge);
  }

  public static SecondRanks positionalByTracking(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length < 2) return absent();
    int smallest = Math.min(values[0], values[1]);
    int secondSmall = Math.max(values[0], values[1]);
    int largest = Math.max(values[0], values[1]);
    int secondLarge = Math.min(values[0], values[1]);
    for (int i = 2; i < values.length; i++) {
      int value = values[i];
      if (value <= smallest) {
        secondSmall = smallest;
        smallest = value;
      } else if (value < secondSmall) {
        secondSmall = value;
      }
      if (value >= largest) {
        secondLarge = largest;
        largest = value;
      } else if (value > secondLarge) {
        secondLarge = value;
      }
    }
    return new SecondRanks(OptionalInt.of(secondSmall), OptionalInt.of(secondLarge));
  }

  private static SecondRanks absent() {
    return new SecondRanks(OptionalInt.empty(), OptionalInt.empty());
  }

  private static SecondRanks ranks(boolean hasSmall, int small, boolean hasLarge, int large) {
    return new SecondRanks(
        hasSmall ? OptionalInt.of(small) : OptionalInt.empty(),
        hasLarge ? OptionalInt.of(large) : OptionalInt.empty());
  }
}
