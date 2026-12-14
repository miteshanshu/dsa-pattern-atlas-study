package atlas.arrays;

import java.util.Objects;

/** Official ASCII inputs fit these methods; empty/all-char inputs are course extensions. */
public final class ReverseStringPractice {
  private ReverseStringPractice() {}

  /** Teaching baseline: correct content/mutation, but not the judge's O(1)-space requirement. */
  public static void byBuffer(char[] letters) {
    Objects.requireNonNull(letters, "letters");
    char[] reversed = new char[letters.length];
    for (int i = 0; i < letters.length; i++) {
      reversed[i] = letters[letters.length - 1 - i];
    }
    for (int i = 0; i < letters.length; i++) {
      letters[i] = reversed[i];
    }
  }

  /** Reverses char units, not general Unicode code points or grapheme clusters. */
  public static void reverseString(char[] letters) {
    Objects.requireNonNull(letters, "letters");
    int left = 0;
    int right = letters.length - 1;
    while (left < right) {
      char saved = letters[left];
      letters[left] = letters[right];
      letters[right] = saved;
      left++;
      right--;
    }
  }
}
