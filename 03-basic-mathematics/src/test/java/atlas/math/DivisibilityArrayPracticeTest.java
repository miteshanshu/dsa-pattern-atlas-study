package atlas.math;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class DivisibilityArrayPracticeTest {
  @Test
  void officialExamples() {
    assertArrayEquals(
        new int[] {1, 1, 0, 0, 0, 1, 1, 0, 0},
        DivisibilityArrayPractice.divisibilityArray("998244353", 3));
    assertArrayEquals(
        new int[] {0, 1, 0, 1}, DivisibilityArrayPractice.divisibilityArray("1010", 10));
  }

  @Test
  void zeroPrefixesAndLeadingZeroesAreStillNumbers() {
    assertArrayEquals(new int[] {1, 1, 1}, DivisibilityArrayPractice.divisibilityArray("000", 17));
    assertArrayEquals(
        oracle("001400", 7), DivisibilityArrayPractice.divisibilityArray("001400", 7));
    assertArrayEquals(
        new int[] {0, 1, 1, 1}, DivisibilityArrayPractice.divisibilityArray("1400", 7));
  }

  @Test
  void wideIntermediateAndPrefixesBeyondLong() {
    for (String word :
        new String[] {"9999999370", "100000000000000000000000", "999999999999999999999999"})
      assertArrayEquals(
          oracle(word, 999_999_937),
          DivisibilityArrayPractice.divisibilityArray(word, 999_999_937));
  }

  @Test
  void seededBigIntegerPrefixOracle() {
    Random random = new Random(2575);
    for (int trial = 0; trial < 300; trial++) {
      int length = 1 + random.nextInt(100), m = 1 + random.nextInt(1_000_000_000);
      StringBuilder text = new StringBuilder();
      for (int i = 0; i < length; i++) text.append(random.nextInt(10));
      String word = text.toString();
      assertArrayEquals(oracle(word, m), DivisibilityArrayPractice.divisibilityArray(word, m));
    }
  }

  @Test
  void maximumLengthAndModulusAreSupported() {
    String word = "9".repeat(100_000);
    int[] answer = DivisibilityArrayPractice.divisibilityArray(word, 1_000_000_000);
    assertEquals(100_000, answer.length);
    assertTrue(Arrays.stream(answer).allMatch(x -> x == 0));
    int[] zeroes = DivisibilityArrayPractice.divisibilityArray("0".repeat(100_000), 1_000_000_000);
    assertTrue(Arrays.stream(zeroes).allMatch(x -> x == 1));
  }

  @Test
  void modulusOneAcceptsEveryPrefix() {
    int[] answer = DivisibilityArrayPractice.divisibilityArray("9876543210", 1);
    assertTrue(Arrays.stream(answer).allMatch(x -> x == 1));
  }

  @Test
  void eachCallReturnsIndependentOutput() {
    int[] first = DivisibilityArrayPractice.divisibilityArray("1400", 7);
    first[0] = 1;
    assertArrayEquals(
        new int[] {0, 1, 1, 1}, DivisibilityArrayPractice.divisibilityArray("1400", 7));
  }

  @Test
  void rejectsNullLengthsModuliAndNonAsciiDigits() {
    assertThrows(
        NullPointerException.class, () -> DivisibilityArrayPractice.divisibilityArray(null, 7));
    for (String word : new String[] {"", "1".repeat(100_001), "-1", "1a", "1.0", "\u0661"})
      assertThrows(
          IllegalArgumentException.class,
          () -> DivisibilityArrayPractice.divisibilityArray(word, 7));
    for (int m : new int[] {0, -1, 1_000_000_001, Integer.MAX_VALUE})
      assertThrows(
          IllegalArgumentException.class,
          () -> DivisibilityArrayPractice.divisibilityArray("1", m));
  }

  private static int[] oracle(String word, int m) {
    int[] answer = new int[word.length()];
    BigInteger prefix = BigInteger.ZERO, mod = BigInteger.valueOf(m);
    for (int i = 0; i < word.length(); i++) {
      prefix = prefix.multiply(BigInteger.TEN).add(BigInteger.valueOf(word.charAt(i) - '0'));
      answer[i] = prefix.mod(mod).signum() == 0 ? 1 : 0;
    }
    return answer;
  }
}
