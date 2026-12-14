package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import java.util.function.BiFunction;
import org.junit.jupiter.api.Test;

class PrefixReversalPracticeTest {
  private static final List<BiFunction<String, Character, String>> METHODS =
      List.of(PrefixReversalPractice::byDirectMapping, PrefixReversalPractice::reversePrefix);

  @Test
  void allThreeOfficialExamples() {
    for (var method : METHODS) {
      assertEquals("dcbaefd", method.apply("abcdefd", 'd'));
      assertEquals("zxyxxe", method.apply("xyxzxe", 'z'));
      assertEquals("abcd", method.apply("abcd", 'z'));
    }
  }

  @Test
  void firstOccurrenceDoesNotMeanLastOccurrence() {
    for (var method : METHODS) {
      assertEquals("abac", method.apply("abac", 'a'));
      assertEquals("bacb", method.apply("abcb", 'b'));
    }
  }

  @Test
  void matchAtEveryPositionAndAbsence() {
    for (char ch : new char[] {'a', 'b', 'c', 'd', 'z'}) check("abcd", ch);
  }

  @Test
  void singletonAndAllEqualWords() {
    check("a", 'a');
    check("a", 'z');
    check("aaaaaa", 'a');
    check("aaaaaa", 'b');
  }

  @Test
  void immutableOriginalHasUnchangedContent() {
    String original = new String(new char[] {'a', 'b', 'c', 'd'});
    for (var method : METHODS) {
      assertEquals("dcba", method.apply(original, 'd'));
      assertEquals("abcd", original);
    }
  }

  @Test
  void suffixAfterTheFirstOccurrenceIsNotReversed() {
    for (var method : METHODS) {
      String result = method.apply("abcdefd", 'd');
      assertEquals("efd", result.substring(4));
      assertEquals(7, result.length());
    }
  }

  @Test
  void completeDomainValidationPrecedesEarlyReturns() {
    for (var method : METHODS) {
      assertThrows(NullPointerException.class, () -> method.apply(null, 'a'));
      for (String word : new String[] {"", "a".repeat(251), "A", "a!", "abZ", "a "})
        for (char ch : new char[] {'a', 'z'})
          assertThrows(IllegalArgumentException.class, () -> method.apply(word, ch));
      for (char ch : new char[] {'A', '!', 0, (char) 65535})
        assertThrows(IllegalArgumentException.class, () -> method.apply("abc", ch));
    }
  }

  @Test
  void maximumOfficialLengthAcrossMatchLocations() {
    check("a".repeat(249) + "z", 'z');
    check("a".repeat(250), 'a');
    check("a".repeat(250), 'z');
  }

  @Test
  void exhaustiveTernaryWordsThroughLengthSevenAndFourQueries() {
    int cases = 3, checked = 0;
    for (int n = 1; n <= 7; n++) {
      for (int code = 0; code < cases; code++) {
        char[] a = new char[n];
        int digits = code;
        for (int i = 0; i < n; i++) {
          a[i] = (char) ('a' + digits % 3);
          digits /= 3;
        }
        for (char ch : new char[] {'a', 'b', 'c', 'x'}) {
          check(new String(a), ch);
          checked++;
        }
      }
      cases *= 3;
    }
    assertEquals(13116, checked);
  }

  @Test
  void seededCompleteLowercaseAlphabet() {
    Random random = new Random(4050303);
    for (int c = 0; c < 3000; c++) {
      char[] a = new char[1 + random.nextInt(250)];
      for (int i = 0; i < a.length; i++) a[i] = (char) ('a' + random.nextInt(26));
      check(new String(a), (char) ('a' + random.nextInt(26)));
    }
  }

  @Test
  void contentIsPreservedAsAMultiset() {
    for (var method : METHODS) {
      char[] before = "cbadcba".toCharArray(), after = method.apply("cbadcba", 'd').toCharArray();
      Arrays.sort(before);
      Arrays.sort(after);
      assertArrayEquals(before, after);
    }
  }

  private static String oracle(String word, char ch) {
    int end = -1;
    for (int i = 0; i < word.length(); i++)
      if (word.charAt(i) == ch) {
        end = i;
        break;
      }
    StringBuilder result = new StringBuilder();
    for (int i = end; i >= 0; i--) result.append(word.charAt(i));
    for (int i = end + 1; i < word.length(); i++) result.append(word.charAt(i));
    return result.toString();
  }

  private static void check(String word, char ch) {
    String expected = oracle(word, ch);
    for (var method : METHODS) {
      assertEquals(expected, method.apply(word, ch));
      assertEquals(word.length(), method.apply(word, ch).length());
    }
  }
}
