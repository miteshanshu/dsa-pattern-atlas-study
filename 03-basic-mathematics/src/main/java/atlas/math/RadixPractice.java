package atlas.math;

/** Original bounded adapters for the two distinct official output contracts. */
public final class RadixPractice {
  private static final String HEX_DIGITS = "0123456789abcdef";

  private RadixPractice() {}

  public static String baseSeven(int value) {
    if (value < -10_000_000 || value > 10_000_000)
      throw new IllegalArgumentException("official Base 7 input range exceeded");
    return RadixConversion.toBase(value, 7);
  }

  public static String hexByDivision(int value) {
    long unsigned = value & 0xffff_ffffL;
    return RadixConversion.toBase(unsigned, 16);
  }

  public static String hexByBits(int value) {
    int remaining = value;
    StringBuilder reversed = new StringBuilder();
    do {
      reversed.append(HEX_DIGITS.charAt(remaining & 15));
      remaining >>>= 4; // Fill with zeroes, not copies of a negative sign bit.
    } while (remaining != 0);
    return reversed.reverse().toString();
  }
}
