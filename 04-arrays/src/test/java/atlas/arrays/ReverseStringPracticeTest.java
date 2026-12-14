package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import java.util.function.Consumer;
import org.junit.jupiter.api.Test;

class ReverseStringPracticeTest {
  private static final List<Consumer<char[]>> METHODS =
      List.of(ReverseStringPractice::byBuffer, ReverseStringPractice::reverseString);

  @Test
  void bothOfficialExamples() {
    check("hello".toCharArray());
    check("Hannah".toCharArray());
  }

  @Test
  void explicitOfficialResults() {
    for (var method : METHODS) {
      char[] a = "hello".toCharArray();
      method.accept(a);
      assertArrayEquals("olleh".toCharArray(), a);
    }
  }

  @Test
  void emptySingletonEvenOddAndEqualCourseCases() {
    for (String s : new String[] {"", "x", "ab", "abc", "aaaa", "abca"}) check(s.toCharArray());
  }

  @Test
  void fullCharUnitsAreAnExplicitExtension() {
    check(new char[] {0, (char) 65535, 'x', (char) 32768});
    for (var method : METHODS) {
      char[] a = {(char) 0xD83D, (char) 0xDE00};
      method.accept(a);
      assertArrayEquals(new char[] {(char) 0xDE00, (char) 0xD83D}, a);
    }
  }

  @Test
  void printableAsciiIncludesSpacesPunctuationAndCase() {
    char[] a = new char[95];
    for (int i = 0; i < a.length; i++) a[i] = (char) (32 + i);
    check(a);
  }

  @Test
  void aliasSeesWritesWithoutReplacingTheArray() {
    for (var method : METHODS) {
      char[] a = {'a', 'b', 'c'};
      char[] alias = a;
      method.accept(a);
      assertSame(a, alias);
      assertArrayEquals(new char[] {'c', 'b', 'a'}, alias);
    }
  }

  @Test
  void nullRejects() {
    for (var method : METHODS) assertThrows(NullPointerException.class, () -> method.accept(null));
  }

  @Test
  void exhaustiveThreeCharUnitArraysThroughLengthEight() {
    char[] alphabet = {0, 'x', (char) 65535};
    int cases = 1, checked = 0;
    for (int n = 0; n <= 8; n++) {
      for (int code = 0; code < cases; code++) {
        char[] a = new char[n];
        int digits = code;
        for (int i = 0; i < n; i++) {
          a[i] = alphabet[digits % 3];
          digits /= 3;
        }
        check(a);
        checked++;
      }
      cases *= 3;
    }
    assertEquals(9841, checked);
  }

  @Test
  void seededAllCharAndPrintableInputs() {
    Random random = new Random(4050202);
    for (int c = 0; c < 2000; c++) {
      char[] a = new char[random.nextInt(101)];
      for (int i = 0; i < a.length; i++) a[i] = (char) random.nextInt(65536);
      check(a);
    }
    for (int c = 0; c < 1000; c++) {
      char[] a = new char[1 + random.nextInt(100)];
      for (int i = 0; i < a.length; i++) a[i] = (char) (32 + random.nextInt(95));
      check(a);
    }
  }

  @Test
  void maximumOfficialLength() {
    char[] a = new char[100000];
    for (int i = 0; i < a.length; i++) a[i] = (char) (32 + i % 95);
    check(a);
  }

  @Test
  void missingTemporaryActuallyDestroysAnOriginalValue() {
    char[] broken = {'1', '2', '3', '4'};
    for (int left = 0, right = broken.length - 1; left < right; left++, right--) {
      broken[left] = broken[right];
      broken[right] = broken[left];
    }
    assertArrayEquals(new char[] {'4', '3', '3', '4'}, broken);
    assertFalse(Arrays.equals(new char[] {'4', '3', '2', '1'}, broken));
    check(new char[] {'1', '2', '3', '4'});
  }

  private static void check(char[] original) {
    List<Character> list = new ArrayList<>();
    for (char c : original) list.add(c);
    Collections.reverse(list);
    char[] expected = new char[list.size()];
    for (int i = 0; i < expected.length; i++) expected[i] = list.get(i);
    for (var method : METHODS) {
      char[] a = original.clone();
      method.accept(a);
      assertArrayEquals(expected, a);
      method.accept(a);
      assertArrayEquals(original, a);
    }
  }
}
