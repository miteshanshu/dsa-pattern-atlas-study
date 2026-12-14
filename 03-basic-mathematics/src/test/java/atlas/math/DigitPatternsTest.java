package atlas.math;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.Random;
import org.junit.jupiter.api.Test;

class DigitPatternsTest {
  @Test
  void zeroHasOneDigit() {
    assertEquals(1, DigitPatterns.countByDivision(0));
    assertEquals(1, DigitPatterns.countByCorrectedLog(0));
    assertArrayEquals(new int[] {0}, DigitPatterns.extractLeastFirst(0));
  }

  @Test
  void divisionCountIgnoresSign() {
    assertEquals(4, DigitPatterns.countByDivision(-1200));
    assertEquals(4, DigitPatterns.countByDivision(1200));
  }

  @Test
  void minimumLongHasNineteenDigits() {
    assertEquals(19, DigitPatterns.countByDivision(Long.MIN_VALUE));
    assertEquals(19, DigitPatterns.countByCorrectedLog(Long.MIN_VALUE));
  }

  @Test
  void logarithmNeedsRepairAtLongBoundary() {
    long below = 999999999999999999L;
    assertEquals(19, (int) Math.floor(Math.log10(below)) + 1);
    assertEquals(18, DigitPatterns.countByCorrectedLog(below));
  }

  @Test
  void bothCountsMatchStringOracle() {
    Random r = new Random(803);
    for (int i = 0; i < 5000; i++) {
      long n = r.nextLong();
      int expected = Long.toString(n).length() - (n < 0 ? 1 : 0);
      assertEquals(expected, DigitPatterns.countByDivision(n));
      assertEquals(expected, DigitPatterns.countByCorrectedLog(n));
    }
  }

  @Test
  void everyPowerOfTenAndItsNeighbors() {
    long p = 1;
    for (int k = 0; k <= 18; k++) {
      for (long n : new long[] {p - 1, p, p + 1, -p}) {
        int expected = Long.toString(n).length() - (n < 0 ? 1 : 0);
        assertEquals(expected, DigitPatterns.countByDivision(n));
        assertEquals(expected, DigitPatterns.countByCorrectedLog(n));
      }
      if (k < 18) p *= 10;
    }
  }

  @Test
  void extractionKeepsTrailingZeroDigits() {
    assertArrayEquals(new int[] {0, 0, 2, 1}, DigitPatterns.extractLeastFirst(1200));
    assertArrayEquals(new int[] {0, 0, 2, 1}, DigitPatterns.extractLeastFirst(-1200));
  }

  @Test
  void extractionHandlesSignedMinimum() {
    int[] digits = DigitPatterns.extractLeastFirst(Long.MIN_VALUE);
    assertEquals(19, digits.length);
    assertEquals(8, digits[0]);
    assertEquals(9, digits[18]);
  }

  @Test
  void extractedDigitsReconstructMagnitude() {
    Random r = new Random(17);
    for (int i = 0; i < 1000; i++) {
      long n = r.nextLong();
      BigInteger expected = BigInteger.valueOf(n).abs(),
          actual = BigInteger.ZERO,
          place = BigInteger.ONE;
      for (int digit : DigitPatterns.extractLeastFirst(n)) {
        assertTrue(digit >= 0 && digit <= 9);
        actual = actual.add(place.multiply(BigInteger.valueOf(digit)));
        place = place.multiply(BigInteger.TEN);
      }
      assertEquals(expected, actual);
    }
  }

  @Test
  void reversalExamplesAndZero() {
    assertEquals(321, DigitPatterns.reverseChecked(123));
    assertEquals(-321, DigitPatterns.reverseChecked(-123));
    assertEquals(21, DigitPatterns.reverseChecked(1200));
    assertEquals(0, DigitPatterns.reverseChecked(0));
  }

  @Test
  void reversalAcceptsMinimumResult() {
    assertEquals(Long.MIN_VALUE, DigitPatterns.reverseChecked(-8085774586302733229L));
  }

  @Test
  void reversalRejectsPositiveOverflow() {
    assertThrows(
        ArithmeticException.class, () -> DigitPatterns.reverseChecked(8085774586302733229L));
  }

  @Test
  void reversalAcceptsMinimumInput() {
    assertEquals(-8085774586302733229L, DigitPatterns.reverseChecked(Long.MIN_VALUE));
  }

  @Test
  void reversalMatchesBigIntegerOracle() {
    Random r = new Random(998);
    BigInteger min = BigInteger.valueOf(Long.MIN_VALUE), max = BigInteger.valueOf(Long.MAX_VALUE);
    for (int i = 0; i < 1000; i++) {
      long n = r.nextLong();
      String magnitude = BigInteger.valueOf(n).abs().toString();
      BigInteger expected = new BigInteger(new StringBuilder(magnitude).reverse().toString());
      if (n < 0) expected = expected.negate();
      if (expected.compareTo(min) >= 0 && expected.compareTo(max) <= 0)
        assertEquals(expected.longValueExact(), DigitPatterns.reverseChecked(n));
      else assertThrows(ArithmeticException.class, () -> DigitPatterns.reverseChecked(n));
    }
  }

  @Test
  void palindromeOfficialExamples() {
    assertTrue(DigitPatterns.palindromeHalf(121));
    assertFalse(DigitPatterns.palindromeHalf(-121));
    assertFalse(DigitPatterns.palindromeHalf(10));
  }

  @Test
  void palindromeZeroOddEvenAndMiddle() {
    for (int n : new int[] {0, 1, 9, 11, 121, 1221, 12321, 2000000002, 2147447412})
      assertTrue(DigitPatterns.palindromeHalf(n));
  }

  @Test
  void nonpalindromesAndNegativeInputs() {
    for (int n : new int[] {-1, Integer.MIN_VALUE, 12, 120, 1231, 2000000001, Integer.MAX_VALUE})
      assertFalse(DigitPatterns.palindromeHalf(n));
  }

  @Test
  void palindromeMethodsAgreeExhaustively() {
    for (int n = -1000; n <= 100000; n++)
      assertEquals(DigitPatterns.palindromeString(n), DigitPatterns.palindromeHalf(n), "n=" + n);
  }

  @Test
  void palindromeMethodsAgreeOnRandomIntRange() {
    Random r = new Random(87);
    for (int i = 0; i < 10000; i++) {
      int n = r.nextInt();
      assertEquals(DigitPatterns.palindromeString(n), DigitPatterns.palindromeHalf(n));
    }
  }

  @Test
  void allSingleDigitsAreArmstrong() {
    for (int n = 0; n <= 9; n++) assertTrue(DigitPatterns.armstrong(n));
  }

  @Test
  void armstrongExamplesAcrossDigitCounts() {
    for (int n :
        new int[] {
          153, 370, 371, 407, 1634, 8208, 9474, 54748, 548834, 1741725, 24678050, 912985153
        }) assertTrue(DigitPatterns.armstrong(n), "n=" + n);
  }

  @Test
  void armstrongUsesDigitCountNotAlwaysCube() {
    assertTrue(DigitPatterns.armstrong(9474));
    assertFalse(DigitPatterns.armstrong(4150));
  }

  @Test
  void armstrongRejectsNegativeAndLargeNonmatches() {
    for (int n : new int[] {-153, Integer.MIN_VALUE, 10, 100, 1000000000, Integer.MAX_VALUE})
      assertFalse(DigitPatterns.armstrong(n));
  }

  @Test
  void armstrongMatchesIndependentBigIntegerOracle() {
    Random r = new Random(412);
    for (int i = 0; i < 2000; i++) {
      int n = r.nextInt(Integer.MAX_VALUE);
      String text = Integer.toString(n);
      BigInteger sum = BigInteger.ZERO;
      for (char c : text.toCharArray())
        sum = sum.add(BigInteger.valueOf(c - '0').pow(text.length()));
      assertEquals(sum.equals(BigInteger.valueOf(n)), DigitPatterns.armstrong(n));
    }
  }
}
