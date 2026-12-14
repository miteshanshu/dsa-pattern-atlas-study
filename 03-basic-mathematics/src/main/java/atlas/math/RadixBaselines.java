package atlas.math;

import java.math.BigInteger;

/** Slow or wider-state comparisons, not unrestricted fast entry points. */
public final class RadixBaselines {
  public static final long SUBTRACTION_LIMIT = 100_000;
  public static final int WEIGHTED_TEXT_LIMIT = 128;
  private static final String DIGITS = "0123456789abcdefghijklmnopqrstuvwxyz";

  private RadixBaselines() {}

  public static String formatBySubtraction(long value, int radix) {
    RadixConversion.requireRadix(radix);
    if (value < -SUBTRACTION_LIMIT || value > SUBTRACTION_LIMIT)
      throw new IllegalArgumentException("linear subtraction baseline cap exceeded");
    long magnitude = value < 0 ? -value : value; // Safe only after the explicit small cap.
    StringBuilder reversed = new StringBuilder();
    do {
      long quotient = 0;
      while (magnitude >= radix) {
        magnitude -= radix;
        quotient++;
      }
      reversed.append(DIGITS.charAt((int) magnitude));
      magnitude = quotient;
    } while (magnitude != 0);
    if (value < 0) reversed.append('-');
    return reversed.reverse().toString();
  }

  public static long parseByWeights(String text, int radix) {
    RadixConversion.requireRadix(radix);
    if (text == null || text.isEmpty() || text.length() > WEIGHTED_TEXT_LIMIT)
      throw new IllegalArgumentException("weighted baseline needs 1..128 characters");
    boolean negative = text.charAt(0) == '-';
    int start = negative || text.charAt(0) == '+' ? 1 : 0;
    if (start == text.length()) throw new IllegalArgumentException("sign needs digits");
    BigInteger total = BigInteger.ZERO;
    BigInteger place = BigInteger.ONE;
    BigInteger base = BigInteger.valueOf(radix);
    for (int i = text.length() - 1; i >= start; i--) {
      int digit = RadixConversion.asciiDigit(text.charAt(i));
      if (digit < 0 || digit >= radix) throw new IllegalArgumentException("invalid ASCII digit");
      total = total.add(place.multiply(BigInteger.valueOf(digit)));
      if (i != start) place = place.multiply(base);
    }
    return (negative ? total.negate() : total).longValueExact();
  }
}
