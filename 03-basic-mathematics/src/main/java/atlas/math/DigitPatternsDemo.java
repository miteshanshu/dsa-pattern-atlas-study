package atlas.math;

import java.util.Arrays;

public final class DigitPatternsDemo {
  private DigitPatternsDemo() {}

  public static void main(String[] args) {
    System.out.println("digits of minimum long = " + DigitPatterns.countByDivision(Long.MIN_VALUE));
    System.out.println(
        "corrected count = " + DigitPatterns.countByCorrectedLog(999999999999999999L));
    System.out.println("least first = " + Arrays.toString(DigitPatterns.extractLeastFirst(-1200)));
    System.out.println("reversed = " + DigitPatterns.reverseChecked(-1200));
    System.out.println("palindrome = " + DigitPractice.isPalindrome(1221));
    System.out.println("armstrong = " + DigitPractice.armstrongNumber(1634));
    System.out.println(
        "even digit entries = " + DigitPractice.findNumbers(new int[] {12, 345, 2, 6, 7896}));
  }
}
