package atlas.math;

import java.util.Objects;

/** Problem-shaped entry points. Complete helpers are compiled in the same package. */
public final class DigitPractice {
  private DigitPractice() {}

  /** Extends the judge's positive inputs to nonnegative ints and empty arrays. */
  public static int findNumbers(int[] values) {
    Objects.requireNonNull(values, "values");
    int matches = 0;
    for (int value : values) {
      if (value < 0) throw new IllegalArgumentException("negative array element");
      if ((DigitPatterns.countByDivision(value) & 1) == 0) matches++;
    }
    return matches;
  }

  /** LeetCode 7: all production state is int; return zero rather than overflow. */
  public static int reverse(int value) {
    int answer = 0;
    while (value != 0) {
      int digit = value % 10;
      value /= 10;
      if (answer > Integer.MAX_VALUE / 10 || (answer == Integer.MAX_VALUE / 10 && digit > 7))
        return 0;
      if (answer < Integer.MIN_VALUE / 10 || (answer == Integer.MIN_VALUE / 10 && digit < -8))
        return 0;
      answer = answer * 10 + digit;
    }
    return answer;
  }

  public static boolean isPalindrome(int value) {
    return DigitPatterns.palindromeHalf(value);
  }

  public static boolean armstrongNumber(int value) {
    return DigitPatterns.armstrong(value);
  }
}
