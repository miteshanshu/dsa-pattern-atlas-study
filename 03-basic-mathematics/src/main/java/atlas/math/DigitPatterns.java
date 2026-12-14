package atlas.math;

/** Digit transformations with explicit signed-width contracts. */
public final class DigitPatterns {
  private DigitPatterns() {}

  private static final long[] POWERS_OF_TEN = powersOfTen();

  private static long[] powersOfTen() {
    long[] powers = new long[19];
    powers[0] = 1;
    for (int i = 1; i < powers.length; i++) powers[i] = powers[i - 1] * 10;
    return powers;
  }

  /** Decimal magnitude digits for every signed long; zero has one digit. */
  public static int countByDivision(long value) {
    int count = 0;
    do {
      count++;
      value /= 10; // Truncation toward zero also handles Long.MIN_VALUE.
    } while (value != 0);
    return count;
  }

  /** Log estimate repaired with exact thresholds, not an unchecked floating formula. */
  public static int countByCorrectedLog(long value) {
    if (value == 0) return 1;
    if (value == Long.MIN_VALUE) return 19;
    long magnitude = Math.abs(value);
    int estimate = (int) Math.floor(Math.log10(magnitude)) + 1;
    int digits = Math.max(1, Math.min(19, estimate));
    while (digits > 1 && magnitude < POWERS_OF_TEN[digits - 1]) digits--;
    while (digits < 19 && magnitude >= POWERS_OF_TEN[digits]) digits++;
    return digits;
  }

  /** Magnitude digits, least significant first. Output O(d), extra workspace O(1). */
  public static int[] extractLeastFirst(long value) {
    int[] digits = new int[countByDivision(value)];
    long remaining = value;
    for (int i = 0; i < digits.length; i++) {
      int digit = (int) (remaining % 10);
      digits[i] = Math.abs(digit); // Only a remainder in [-9,9], never the whole input.
      remaining /= 10;
    }
    return digits;
  }

  /** Signed decimal reversal; drops trailing zeroes and throws on long overflow. */
  public static long reverseChecked(long value) {
    long reversed = 0;
    long remaining = value;
    while (remaining != 0) {
      reversed = Math.addExact(Math.multiplyExact(reversed, 10), remaining % 10);
      remaining /= 10;
    }
    return reversed;
  }

  /** Signed int judge domain. Nonzero trailing-zero values and negatives fail. */
  public static boolean palindromeHalf(int value) {
    if (value < 0 || (value != 0 && value % 10 == 0)) return false;
    int reversedHalf = 0;
    while (value > reversedHalf) {
      reversedHalf = reversedHalf * 10 + value % 10;
      value /= 10;
    }
    return value == reversedHalf || value == reversedHalf / 10;
  }

  /** Two-pointer comparison includes O(d) storage for the decimal string. */
  public static boolean palindromeString(int value) {
    if (value < 0) return false;
    String digits = Integer.toString(value);
    int left = 0;
    int right = digits.length() - 1;
    while (left < right) {
      if (digits.charAt(left) != digits.charAt(right)) return false;
      left++;
      right--;
    }
    return true;
  }

  /** Nonnegative int equals the sum of kth powers of its k decimal digits. */
  public static boolean armstrong(int value) {
    if (value < 0) return false;
    int digitCount = countByDivision(value);
    long[] digitPowers = new long[10];
    for (int digit = 0; digit < digitPowers.length; digit++) {
      long power = 1;
      for (int i = 0; i < digitCount; i++) power *= digit;
      digitPowers[digit] = power;
    }
    // k <= 10; even 10 * 9^10 fits long, though it need not fit int.
    long sum = 0;
    int remaining = value;
    do {
      sum += digitPowers[remaining % 10];
      remaining /= 10;
    } while (remaining != 0);
    return sum == value;
  }
}
