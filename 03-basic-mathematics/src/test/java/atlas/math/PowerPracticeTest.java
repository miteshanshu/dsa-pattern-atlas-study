package atlas.math;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PowerPracticeTest {
  @Test
  void officialExamples() {
    assertEquals(5, PowerPractice.countGoodNumbers(1));
    assertEquals(400, PowerPractice.countGoodNumbers(4));
    assertEquals(564908303, PowerPractice.countGoodNumbers(50));
  }

  @Test
  void zeroIndexedParityAndLeadingZeroes() {
    assertEquals(20, PowerPractice.countGoodNumbers(2));
    assertEquals(100, PowerPractice.countGoodNumbers(3));
    assertEquals(2000, PowerPractice.countGoodNumbers(5));
  }

  @Test
  void enumeratedSmallDigitChoicesAreAnIndependentOracle() {
    for (int n = 1; n <= 6; n++) assertEquals(enumerate(0, n), PowerPractice.countGoodNumbers(n));
  }

  @Test
  void seededFullLengthDomainMatchesBigIntegerModPow() {
    Random random = new Random(1922);
    for (int t = 0; t < 500; t++) {
      long n = 1 + Math.floorMod(random.nextLong(), PowerPractice.MAX_LENGTH);
      assertEquals(oracle(n), PowerPractice.countGoodNumbers(n));
    }
  }

  @Test
  void maximumAndAdjacentOddLengthsAreSupported() {
    for (long n :
        new long[] {
          PowerPractice.MAX_LENGTH, PowerPractice.MAX_LENGTH - 1, Long.valueOf(Integer.MAX_VALUE)
        }) assertEquals(oracle(n), PowerPractice.countGoodNumbers(n));
  }

  @Test
  void twoMorePositionsMultiplyByTwentyModuloTheFixedModulus() {
    for (long n = 1; n < 1000; n++)
      assertEquals(
          ModularArithmetic.multiply(PowerPractice.countGoodNumbers(n), 20, PowerPractice.MODULUS),
          PowerPractice.countGoodNumbers(n + 2));
  }

  @Test
  void linearPositionProductsMatchFastPowers() {
    for (int n = 1; n <= 1000; n++)
      assertEquals(PowerBaselines.countGoodLinear(n), PowerPractice.countGoodNumbers(n));
    assertThrows(IllegalArgumentException.class, () -> PowerBaselines.countGoodLinear(0));
    assertThrows(IllegalArgumentException.class, () -> PowerBaselines.countGoodLinear(100001));
  }

  @Test
  void rejectsLengthsOutsideOfficialDomain() {
    for (long n : new long[] {0, -1, PowerPractice.MAX_LENGTH + 1, Long.MAX_VALUE})
      assertThrows(IllegalArgumentException.class, () -> PowerPractice.countGoodNumbers(n));
  }

  private static int enumerate(int index, int length) {
    if (index == length) return 1;
    int count = 0;
    for (int d = 0; d <= 9; d++) {
      boolean allowed = index % 2 == 0 ? d % 2 == 0 : (d == 2 || d == 3 || d == 5 || d == 7);
      if (allowed) count += enumerate(index + 1, length);
    }
    return count;
  }

  private static int oracle(long n) {
    BigInteger m = BigInteger.valueOf(PowerPractice.MODULUS);
    return BigInteger.valueOf(5)
        .modPow(BigInteger.valueOf(n / 2 + n % 2), m)
        .multiply(BigInteger.valueOf(4).modPow(BigInteger.valueOf(n / 2), m))
        .mod(m)
        .intValueExact();
  }
}
