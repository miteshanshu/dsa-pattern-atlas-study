package atlas.arrays;

import java.math.BigInteger;
import java.util.Objects;

/** Transfer exercises: length by sign and three unrestricted indices are different objectives. */
public final class ProductPractice {
  private ProductPractice() {}

  /** Largest length with positive product. No product is formed. Empty input returns zero. */
  public static int longestPositive(int[] values) {
    Objects.requireNonNull(values, "values");
    int positive = 0;
    int negative = 0;
    int best = 0;
    for (int value : values) {
      if (value == 0) {
        positive = 0;
        negative = 0;
      } else if (value > 0) {
        positive++;
        if (negative > 0) negative++;
      } else {
        int oldPositive = positive;
        positive = negative == 0 ? 0 : negative + 1;
        negative = oldPositive + 1;
      }
      best = Math.max(best, positive);
    }
    return best;
  }

  /** Exact maximum from any three distinct positions, without sorting or changing input. */
  public static BigInteger maximumThree(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length < 3) throw new IllegalArgumentException("three positions required");
    long largest = Long.MIN_VALUE;
    long second = Long.MIN_VALUE;
    long third = Long.MIN_VALUE;
    long smallest = Long.MAX_VALUE;
    long nextSmallest = Long.MAX_VALUE;
    for (int value : values) {
      if (value >= largest) {
        third = second;
        second = largest;
        largest = value;
      } else if (value >= second) {
        third = second;
        second = value;
      } else if (value > third) {
        third = value;
      }
      if (value <= smallest) {
        nextSmallest = smallest;
        smallest = value;
      } else if (value < nextSmallest) {
        nextSmallest = value;
      }
    }
    BigInteger top = BigInteger.valueOf(largest);
    BigInteger allLargest =
        top.multiply(BigInteger.valueOf(second)).multiply(BigInteger.valueOf(third));
    BigInteger twoSmallest =
        top.multiply(BigInteger.valueOf(smallest)).multiply(BigInteger.valueOf(nextSmallest));
    return allLargest.max(twoSmallest);
  }
}
