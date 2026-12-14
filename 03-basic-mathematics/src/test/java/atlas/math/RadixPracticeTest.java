package atlas.math;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.Random;
import org.junit.jupiter.api.Test;

class RadixPracticeTest {
  @Test
  void baseSevenOfficialExamples() {
    assertEquals("202", RadixPractice.baseSeven(100));
    assertEquals("-10", RadixPractice.baseSeven(-7));
  }

  @Test
  void baseSevenZeroSignAndBoundaries() {
    for (int n : new int[] {-10_000_000, -1, 0, 1, 10_000_000})
      assertEquals(Integer.toString(n, 7), RadixPractice.baseSeven(n));
  }

  @Test
  void baseSevenDenseAndSeededAgreement() {
    for (int n = -1000; n <= 1000; n++)
      assertEquals(Integer.toString(n, 7), RadixPractice.baseSeven(n));
    Random random = new Random(13504);
    for (int i = 0; i < 2000; i++) {
      int n = random.nextInt(20_000_001) - 10_000_000;
      assertEquals(Integer.toString(n, 7), RadixPractice.baseSeven(n));
    }
  }

  @Test
  void baseSevenRejectsValuesOutsideOfficialRange() {
    for (int n : new int[] {Integer.MIN_VALUE, -10_000_001, 10_000_001, Integer.MAX_VALUE})
      assertThrows(IllegalArgumentException.class, () -> RadixPractice.baseSeven(n));
  }

  @Test
  void hexadecimalOfficialExamplesAndZero() {
    assertEquals("1a", RadixPractice.hexByBits(26));
    assertEquals("ffffffff", RadixPractice.hexByBits(-1));
    assertEquals("0", RadixPractice.hexByBits(0));
  }

  @Test
  void hexadecimalSignedExtremaAndNibbleTransitions() {
    for (int n :
        new int[] {
          Integer.MIN_VALUE,
          Integer.MIN_VALUE + 1,
          -26,
          -16,
          -1,
          0,
          1,
          15,
          16,
          255,
          256,
          Integer.MAX_VALUE
        }) {
      String expected = Integer.toHexString(n);
      assertEquals(expected, RadixPractice.hexByBits(n));
      assertEquals(expected, RadixPractice.hexByDivision(n));
      assertEquals(BigInteger.valueOf(n & 0xffff_ffffL).toString(16), expected);
    }
    for (int bit = 0; bit < 32; bit++)
      assertEquals(Integer.toHexString(1 << bit), RadixPractice.hexByBits(1 << bit));
  }

  @Test
  void hexadecimalDenseAndSeededAgreement() {
    for (int n = -4096; n <= 4096; n++) {
      assertEquals(Integer.toHexString(n), RadixPractice.hexByBits(n));
      assertEquals(Integer.toHexString(n), RadixPractice.hexByDivision(n));
    }
    Random random = new Random(13405);
    for (int i = 0; i < 10_000; i++) {
      int n = random.nextInt();
      assertEquals(Integer.toHexString(n), RadixPractice.hexByBits(n));
      assertEquals(Integer.toHexString(n), RadixPractice.hexByDivision(n));
    }
  }

  @Test
  void hexadecimalOutputIsCanonicalAndKeepsExactly32Bits() {
    Random random = new Random(13406);
    for (int i = 0; i < 5000; i++) {
      int n = random.nextInt();
      String text = RadixPractice.hexByBits(n);
      assertTrue(text.length() >= 1 && text.length() <= 8);
      assertTrue(text.length() == 1 || text.charAt(0) != '0');
      assertTrue(text.chars().allMatch(c -> c >= '0' && c <= '9' || c >= 'a' && c <= 'f'));
      assertEquals(n & 0xffff_ffffL, Long.parseLong(text, 16));
      if (n < 0) assertEquals(8, text.length());
    }
    assertNotEquals(RadixConversion.toBase(-1, 16), RadixPractice.hexByBits(-1));
  }
}
