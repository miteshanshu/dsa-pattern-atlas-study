package atlas.math;

/** Signed integer representations, deliberately separate from fixed-width unsigned bits. */
public final class RadixConversion {
  private static final String DIGITS = "0123456789abcdefghijklmnopqrstuvwxyz";

  private RadixConversion() {}

  public static String toBase(long value, int radix) {
    requireRadix(radix);
    // The negative range has one extra value. Never form abs(Long.MIN_VALUE).
    long remaining = value > 0 ? -value : value;
    StringBuilder reversed = new StringBuilder();
    do {
      int digit = (int) -(remaining % radix);
      reversed.append(DIGITS.charAt(digit));
      remaining /= radix;
    } while (remaining != 0);
    if (value < 0) reversed.append('-');
    return reversed.reverse().toString();
  }

  public static long fromBase(String text, int radix) {
    requireRadix(radix);
    if (text == null || text.isEmpty()) throw new IllegalArgumentException("digits required");
    char first = text.charAt(0);
    boolean negative = first == '-';
    int index = negative || first == '+' ? 1 : 0;
    if (index == text.length()) throw new IllegalArgumentException("sign needs digits");
    long limit = negative ? Long.MIN_VALUE : -Long.MAX_VALUE;
    long beforeMultiply = limit / radix;
    long result = 0;
    for (; index < text.length(); index++) {
      int digit = asciiDigit(text.charAt(index));
      if (digit < 0 || digit >= radix) throw new IllegalArgumentException("invalid ASCII digit");
      if (result < beforeMultiply) throw new ArithmeticException("signed long overflow");
      result *= radix;
      if (result < limit + digit) throw new ArithmeticException("signed long overflow");
      result -= digit;
    }
    return negative ? result : -result;
  }

  public static String convert(String text, int sourceRadix, int targetRadix) {
    requireRadix(sourceRadix);
    requireRadix(targetRadix);
    return toBase(fromBase(text, sourceRadix), targetRadix);
  }

  static void requireRadix(int radix) {
    if (radix < 2 || radix > 36) throw new IllegalArgumentException("radix must be 2..36");
  }

  static int asciiDigit(char c) {
    if (c >= '0' && c <= '9') return c - '0';
    if (c >= 'a' && c <= 'z') return c - 'a' + 10;
    if (c >= 'A' && c <= 'Z') return c - 'A' + 10;
    return -1;
  }
}
