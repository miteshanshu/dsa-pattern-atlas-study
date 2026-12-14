package atlas.math;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PowerPatternsTest {
  @Test
  void officialFloatingExamples() {
    for (double actual :
        new double[] {PowerPatterns.powIterative(2, 10), PowerPatterns.powRecursive(2, 10)})
      assertEquals(1024, actual);
    close(9.261, PowerPatterns.powIterative(2.1, 3), 1e-12);
    close(9.261, PowerPatterns.powRecursive(2.1, 3), 1e-12);
    assertEquals(0.25, PowerPatterns.powIterative(2, -2));
    assertEquals(0.25, PowerPatterns.powRecursive(2, -2));
  }

  @Test
  void zeroExponentUsesIdentityForNonzeroBases() {
    for (double x : new double[] {-7, -1, 1, 2, Double.MIN_VALUE}) {
      assertEquals(1, PowerPatterns.powIterative(x, 0));
      assertEquals(1, PowerPatterns.powRecursive(x, 0));
    }
  }

  @Test
  void negativeExponentAndOddSign() {
    assertEquals(-0.125, PowerPatterns.powIterative(-2, -3));
    assertEquals(-0.125, PowerPatterns.powRecursive(-2, -3));
    assertEquals(16, PowerPatterns.powIterative(-2, 4));
  }

  @Test
  void minimumIntExponentIsWidenedBeforeNegation() {
    for (boolean recursive : new boolean[] {false, true}) {
      assertEquals(1, pow(-1, Integer.MIN_VALUE, recursive));
      assertEquals(1, pow(1, Integer.MIN_VALUE, recursive));
      assertEquals(0, pow(2, Integer.MIN_VALUE, recursive));
      assertEquals(Double.POSITIVE_INFINITY, pow(0.5, Integer.MIN_VALUE, recursive));
    }
  }

  @Test
  void zeroPositiveExponentPreservesOddSignedZero() {
    assertEquals(
        Double.doubleToRawLongBits(-0.0),
        Double.doubleToRawLongBits(PowerPatterns.powIterative(-0.0, 3)));
    assertEquals(
        Double.doubleToRawLongBits(-0.0),
        Double.doubleToRawLongBits(PowerPatterns.powRecursive(-0.0, 3)));
    assertEquals(
        Double.doubleToRawLongBits(0.0),
        Double.doubleToRawLongBits(PowerPatterns.powIterative(-0.0, 2)));
  }

  @Test
  void smallIntegerPowersMatchExactBigIntegerResults() {
    for (int base = -4; base <= 4; base++)
      for (int e = 0; e <= 20; e++) {
        if (base == 0 && e == 0) continue;
        double expected = BigInteger.valueOf(base).pow(e).doubleValue();
        assertEquals(expected, PowerPatterns.powIterative(base, e));
        assertEquals(expected, PowerPatterns.powRecursive(base, e));
      }
  }

  @Test
  void seededFloatingInputsAgreeWithinStatedTestTolerance() {
    Random random = new Random(312);
    for (int t = 0; t < 3000; t++) {
      double base = 0.1 + random.nextDouble() * 2.9;
      if (random.nextBoolean()) base = -base;
      int e = random.nextInt(81) - 40;
      double expected = Math.pow(base, e);
      close(expected, PowerPatterns.powIterative(base, e), 1e-12);
      close(expected, PowerPatterns.powRecursive(base, e), 1e-12);
    }
  }

  @Test
  void nearOneAtMinimumExponentUsesAnApproximateComparison() {
    double base = 1.0000000001, expected = Math.pow(base, Integer.MIN_VALUE);
    close(expected, PowerPatterns.powIterative(base, Integer.MIN_VALUE), 1e-6);
    close(expected, PowerPatterns.powRecursive(base, Integer.MIN_VALUE), 1e-6);
  }

  @Test
  void floatingOverflowAndUnderflowAreNotIntegerWraparound() {
    assertEquals(Double.POSITIVE_INFINITY, PowerPatterns.powIterative(2, 1024));
    assertEquals(0, PowerPatterns.powRecursive(2, -1075));
  }

  @Test
  void invalidFloatingInputsAreRejected() {
    for (double base :
        new double[] {Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY}) {
      assertThrows(IllegalArgumentException.class, () -> PowerPatterns.powIterative(base, 2));
      assertThrows(IllegalArgumentException.class, () -> PowerPatterns.powRecursive(base, 2));
    }
    for (int e : new int[] {0, -1, Integer.MIN_VALUE}) {
      assertThrows(IllegalArgumentException.class, () -> PowerPatterns.powIterative(0, e));
      assertThrows(IllegalArgumentException.class, () -> PowerPatterns.powRecursive(0, e));
    }
  }

  @Test
  void modularWorkedCasesAndEmptyProduct() {
    assertEquals(12, PowerPatterns.modIterative(3, 13, 17));
    assertEquals(12, PowerPatterns.modRecursive(3, 13, 17));
    assertEquals(2, PowerPatterns.modIterative(-3, 5, 7));
    for (int m : new int[] {1, 2, 97, Integer.MAX_VALUE}) {
      assertEquals(1 % m, PowerPatterns.modIterative(0, 0, m));
      assertEquals(1 % m, PowerPatterns.modRecursive(0, 0, m));
      assertEquals(0, PowerPatterns.modIterative(0, 100, m));
    }
  }

  @Test
  void modularExtremeDomainsMatchExactModPow() {
    for (long base : new long[] {Long.MIN_VALUE, -1, 0, 1, Long.MAX_VALUE})
      for (long e : new long[] {0, 1, 2, Long.MAX_VALUE})
        for (int m : new int[] {1, 2, 97, Integer.MAX_VALUE}) {
          int expected = oracle(base, e, m);
          assertEquals(expected, PowerPatterns.modIterative(base, e, m));
          assertEquals(expected, PowerPatterns.modRecursive(base, e, m));
        }
  }

  @Test
  void seededLargeModularExponentsMatchBigInteger() {
    Random random = new Random(313);
    for (int t = 0; t < 3000; t++) {
      long base = random.nextLong(), e = random.nextLong() & Long.MAX_VALUE;
      int m = 1 + random.nextInt(Integer.MAX_VALUE), expected = oracle(base, e, m);
      assertEquals(expected, PowerPatterns.modIterative(base, e, m));
      assertEquals(expected, PowerPatterns.modRecursive(base, e, m));
    }
  }

  @Test
  void independentLinearBaselinesMatchSmallPowers() {
    for (int base = -7; base <= 7; base++)
      for (int e = 0; e <= 30; e++) {
        if (base != 0 || e > 0)
          close(PowerBaselines.repeatedDouble(base, e), PowerPatterns.powIterative(base, e), 1e-12);
        if (base != 0)
          close(
              PowerBaselines.repeatedDouble(base, -e), PowerPatterns.powRecursive(base, -e), 1e-12);
        assertEquals(
            PowerBaselines.repeatedMod(base, e, 97), PowerPatterns.modIterative(base, e, 97));
      }
  }

  @Test
  void linearBaselineCapsAndDomainsAreExplicit() {
    assertThrows(
        IllegalArgumentException.class, () -> PowerBaselines.repeatedDouble(1, Integer.MIN_VALUE));
    assertThrows(IllegalArgumentException.class, () -> PowerBaselines.repeatedDouble(1, 100001));
    assertThrows(
        IllegalArgumentException.class, () -> PowerBaselines.repeatedDouble(Double.NaN, 1));
    assertThrows(IllegalArgumentException.class, () -> PowerBaselines.repeatedDouble(0, 0));
    assertThrows(IllegalArgumentException.class, () -> PowerBaselines.repeatedMod(2, 100001, 7));
    assertThrows(IllegalArgumentException.class, () -> PowerBaselines.repeatedMod(2, -1, 7));
    assertThrows(IllegalArgumentException.class, () -> PowerBaselines.repeatedMod(2, 1, 0));
  }

  @Test
  void negativeModularExponentsAndInvalidModuliAreRejected() {
    assertThrows(IllegalArgumentException.class, () -> PowerPatterns.modIterative(2, -1, 7));
    assertThrows(
        IllegalArgumentException.class, () -> PowerPatterns.modRecursive(2, Long.MIN_VALUE, 7));
    for (int m : new int[] {0, -1, Integer.MIN_VALUE}) {
      assertThrows(IllegalArgumentException.class, () -> PowerPatterns.modIterative(2, 3, m));
      assertThrows(IllegalArgumentException.class, () -> PowerPatterns.modRecursive(2, 3, m));
    }
  }

  private static double pow(double x, int n, boolean recursive) {
    return recursive ? PowerPatterns.powRecursive(x, n) : PowerPatterns.powIterative(x, n);
  }

  private static int oracle(long base, long e, int m) {
    return BigInteger.valueOf(base)
        .modPow(BigInteger.valueOf(e), BigInteger.valueOf(m))
        .intValueExact();
  }

  private static void close(double expected, double actual, double relative) {
    assertEquals(expected, actual, Math.max(4 * Math.ulp(expected), Math.abs(expected) * relative));
  }
}
