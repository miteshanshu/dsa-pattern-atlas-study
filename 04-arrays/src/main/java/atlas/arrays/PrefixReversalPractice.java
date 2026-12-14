package atlas.arrays;

import java.util.Objects;

/** Both methods use the official nonempty lowercase domain and preserve the input String. */
public final class PrefixReversalPractice {
  private PrefixReversalPractice() {}

  public static String byDirectMapping(String word, char ch) {
    validate(word, ch);
    int end = word.indexOf(ch);
    if (end <= 0) return word;
    char[] result = new char[word.length()];
    for (int i = 0; i < result.length; i++) {
      result[i] = word.charAt(i <= end ? end - i : i);
    }
    return new String(result);
  }

  /** The swaps use constant state, but the complete String result still needs linear copying. */
  public static String reversePrefix(String word, char ch) {
    validate(word, ch);
    int right = word.indexOf(ch);
    if (right <= 0) return word;
    char[] result = word.toCharArray();
    int left = 0;
    while (left < right) {
      char saved = result[left];
      result[left] = result[right];
      result[right] = saved;
      left++;
      right--;
    }
    return new String(result);
  }

  private static void validate(String word, char ch) {
    Objects.requireNonNull(word, "word");
    if (word.isEmpty() || word.length() > 250) {
      throw new IllegalArgumentException("word length must be between 1 and 250");
    }
    if (ch < 'a' || ch > 'z') throw new IllegalArgumentException("ch must be lowercase English");
    for (int i = 0; i < word.length(); i++) {
      char letter = word.charAt(i);
      if (letter < 'a' || letter > 'z') {
        throw new IllegalArgumentException("word must contain only lowercase English letters");
      }
    }
  }
}
