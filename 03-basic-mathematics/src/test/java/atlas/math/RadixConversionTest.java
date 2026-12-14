package atlas.math;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.Locale;
import java.util.Random;
import org.junit.jupiter.api.Test;

class RadixConversionTest {
  @Test
  void signedExamplesHavePositionalValues() {
    assertEquals("146", RadixConversion.toBase(83, 7));
    assertEquals("-1a", RadixConversion.toBase(-26, 16));
    assertEquals(-26, RadixConversion.fromBase("-1A", 16));
    assertEquals(83, RadixConversion.fromBase("146", 7));
    assertEquals("146", RadixConversion.convert("1010011", 2, 7));
  }

  @Test
  void zeroIsOneDigitInEveryBase() {
    for (int b = 2; b <= 36; b++) {
      assertEquals("0", RadixConversion.toBase(0, b));
      assertEquals(0, RadixConversion.fromBase("-000", b));
      assertEquals("0", RadixConversion.convert("+000", b, 10));
    }
  }

  @Test
  void signedExtremaRoundTripInEveryBase() {
    for (int b = 2; b <= 36; b++)
      for (long n :
          new long[] {
            Long.MIN_VALUE, Long.MIN_VALUE + 1, -1, 0, 1, Long.MAX_VALUE - 1, Long.MAX_VALUE
          }) {
        String expected = Long.toString(n, b);
        assertEquals(expected, RadixConversion.toBase(n, b));
        assertEquals(n, RadixConversion.fromBase(expected, b));
      }
  }

  @Test
  void seededFormattingMatchesJdkAndExactOracle() {
    Random random = new Random(131301);
    for (int b = 2; b <= 36; b++)
      for (int i = 0; i < 500; i++) {
        long n = random.nextLong();
        String actual = RadixConversion.toBase(n, b);
        assertEquals(Long.toString(n, b), actual);
        assertEquals(BigInteger.valueOf(n).toString(b), actual);
      }
  }

  @Test
  void seededParsingAcceptsSharedAsciiDomain() {
    Random random = new Random(131302);
    for (int b = 2; b <= 36; b++)
      for (int i = 0; i < 500; i++) {
        long n = random.nextLong();
        String text = Long.toString(n, b).toUpperCase(Locale.ROOT);
        if (n >= 0) text = "+" + text;
        assertEquals(Long.parseLong(text, b), RadixConversion.fromBase(text, b));
      }
  }

  @Test
  void crossBaseConversionsPreserveTheSignedValue() {
    Random random = new Random(131303);
    for (int i = 0; i < 2000; i++) {
      long n = random.nextLong();
      int from = 2 + random.nextInt(35), to = 2 + random.nextInt(35);
      assertEquals(Long.toString(n, to), RadixConversion.convert(Long.toString(n, from), from, to));
    }
  }

  @Test
  void signsLeadingZeroesAndCaseAreExplicit() {
    assertEquals(255, RadixConversion.fromBase("+00fF", 16));
    assertEquals(-255, RadixConversion.fromBase("-00Ff", 16));
    assertEquals("ff", RadixConversion.convert("+00fF", 16, 16));
    assertEquals(0, RadixConversion.fromBase("-0", 2));
  }

  @Test
  void parserIsDeliberatelyAsciiNotAllCharacterDigits() {
    assertEquals(1, Long.parseLong("\u0661", 10));
    for (String s : new String[] {"\u0661", "\uff11", "\u22121", "1\u00a0"})
      assertThrows(IllegalArgumentException.class, () -> RadixConversion.fromBase(s, 10));
  }

  @Test
  void prefixLookingLettersAreOrdinaryDigitsWhenValid() {
    assertEquals(new BigInteger("0x10", 36).longValueExact(), RadixConversion.fromBase("0x10", 36));
    assertEquals(new BigInteger("0b10", 16).longValueExact(), RadixConversion.fromBase("0b10", 16));
    assertThrows(IllegalArgumentException.class, () -> RadixConversion.fromBase("0x10", 16));
    assertThrows(IllegalArgumentException.class, () -> RadixConversion.fromBase("0b10", 2));
  }

  @Test
  void allEntryPointsRejectInvalidRadices() {
    for (int b : new int[] {Integer.MIN_VALUE, -1, 0, 1, 37, Integer.MAX_VALUE}) {
      assertThrows(IllegalArgumentException.class, () -> RadixConversion.toBase(0, b));
      assertThrows(IllegalArgumentException.class, () -> RadixConversion.fromBase("0", b));
      assertThrows(IllegalArgumentException.class, () -> RadixConversion.convert("0", 10, b));
      assertThrows(IllegalArgumentException.class, () -> RadixConversion.convert("0", b, 10));
    }
  }

  @Test
  void malformedDigitsAreRejectedWithoutTrimming() {
    for (String s : new String[] {null, "", "+", "-", " 1", "1 ", "-+1", "+-1", "1_0", "a", "--1"})
      assertThrows(IllegalArgumentException.class, () -> RadixConversion.fromBase(s, 10));
    assertThrows(IllegalArgumentException.class, () -> RadixConversion.fromBase("2", 2));
    assertThrows(IllegalArgumentException.class, () -> RadixConversion.fromBase("z", 35));
  }

  @Test
  void exactOverflowNeighboursFailInEveryBase() {
    assertThrows(
        ArithmeticException.class, () -> RadixConversion.fromBase("9223372036854775808x", 10));
    assertThrows(
        IllegalArgumentException.class, () -> RadixConversion.fromBase("x9223372036854775808", 10));
    BigInteger above = BigInteger.valueOf(Long.MAX_VALUE).add(BigInteger.ONE);
    BigInteger below = BigInteger.valueOf(Long.MIN_VALUE).subtract(BigInteger.ONE);
    for (int b = 2; b <= 36; b++) {
      int radix = b;
      assertThrows(
          ArithmeticException.class, () -> RadixConversion.fromBase(above.toString(radix), radix));
      assertThrows(
          ArithmeticException.class, () -> RadixConversion.fromBase(below.toString(radix), radix));
      assertThrows(
          ArithmeticException.class,
          () -> RadixConversion.fromBase("+" + above.toString(radix), radix));
    }
  }

  @Test
  void longZeroPrefixesDoNotOverflowAZeroAccumulator() {
    String zeroes = "0".repeat(100_000);
    assertEquals(Long.MAX_VALUE, RadixConversion.fromBase(zeroes + Long.MAX_VALUE, 10));
    assertEquals(
        Long.MIN_VALUE, RadixConversion.fromBase("-" + zeroes + "9223372036854775808", 10));
    assertEquals(0, RadixConversion.fromBase(zeroes, 36));
  }

  @Test
  void subtractionBaselineAgreesOnADenseSmallDomain() {
    for (int n = -1000; n <= 1000; n++)
      for (int b : new int[] {2, 7, 10, 16, 36})
        assertEquals(Long.toString(n, b), RadixBaselines.formatBySubtraction(n, b));
  }

  @Test
  void weightedExactBaselineAgreesAcrossBases() {
    Random random = new Random(131304);
    for (int b = 2; b <= 36; b++) {
      assertEquals(
          Long.MIN_VALUE, RadixBaselines.parseByWeights(Long.toString(Long.MIN_VALUE, b), b));
      assertEquals(
          Long.MAX_VALUE, RadixBaselines.parseByWeights(Long.toString(Long.MAX_VALUE, b), b));
      for (int i = 0; i < 50; i++) {
        long n = random.nextLong();
        assertEquals(n, RadixBaselines.parseByWeights(Long.toString(n, b), b));
      }
    }
    assertEquals(-255, RadixBaselines.parseByWeights("-00fF", 16));
    assertEquals(0, RadixBaselines.parseByWeights("+000", 10));
  }

  @Test
  void baselineCapsAndErrorsStayExplicit() {
    for (long n : new long[] {-100_001, 100_001, Long.MIN_VALUE, Long.MAX_VALUE})
      assertThrows(IllegalArgumentException.class, () -> RadixBaselines.formatBySubtraction(n, 10));
    for (long n : new long[] {-100_000, 100_000})
      assertEquals(Long.toString(n), RadixBaselines.formatBySubtraction(n, 10));
    for (String s : new String[] {null, "", "+", "-", "1_0", "0".repeat(129)})
      assertThrows(IllegalArgumentException.class, () -> RadixBaselines.parseByWeights(s, 10));
    assertThrows(
        ArithmeticException.class, () -> RadixBaselines.parseByWeights("9223372036854775808", 10));
    assertThrows(
        ArithmeticException.class, () -> RadixBaselines.parseByWeights("-9223372036854775809", 10));
    assertThrows(IllegalArgumentException.class, () -> RadixBaselines.parseByWeights("0", 1));
    assertThrows(IllegalArgumentException.class, () -> RadixBaselines.formatBySubtraction(0, 37));
  }
}
