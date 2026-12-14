package atlas.math;

import java.util.Objects;

/** LeetCode 2575: one output per decimal prefix, without materialising prefix integers. */
public final class DivisibilityArrayPractice {
  private DivisibilityArrayPractice() {}

  public static int[] divisibilityArray(String word, int modulus) {
    Objects.requireNonNull(word, "word");
    if (word.isEmpty() || word.length() > 100_000 || modulus < 1 || modulus > 1_000_000_000)
      throw new IllegalArgumentException("input outside published 2575 bounds");
    int[] answer = new int[word.length()];
    long remainder = 0;
    for (int index = 0; index < word.length(); index++) {
      int digit = word.charAt(index) - '0';
      if (digit < 0 || digit > 9)
        throw new IllegalArgumentException("ASCII decimal digits required");
      remainder = (remainder * 10 + digit) % modulus;
      answer[index] = remainder == 0 ? 1 : 0;
    }
    return answer;
  }
}
