package atlas.math;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class NumberTheoryBaselinesTest {
  @Test
  void primalityScanMatchesIndependentReviewedPrimitiveOnSmallDomain() {
    for (int value = -100; value <= 3000; value++)
      assertEquals(NumberTheoryPatterns.isPrimeTrial(value), NumberTheoryBaselines.isPrime(value));
    assertFalse(NumberTheoryBaselines.isPrime(Integer.MIN_VALUE));
  }

  @Test
  void fullDivisorScanMatchesPairEnumerationAndRejectsInvalidDomain() {
    for (int value = 1; value <= 1000; value++)
      assertEquals(NumberTheoryPatterns.divisors(value), NumberTheoryBaselines.divisors(value));
    assertEquals(List.of(1), NumberTheoryBaselines.divisors(1));
    assertThrows(IllegalArgumentException.class, () -> NumberTheoryBaselines.divisors(0));
    assertThrows(IllegalArgumentException.class, () -> NumberTheoryBaselines.divisors(-1));
  }

  @Test
  void descendingGcdMatchesEuclidAcrossSignsAndSafeLargeShortcuts() {
    for (int first = -80; first <= 80; first++)
      for (int second = -80; second <= 80; second++)
        assertEquals(
            NumberTheoryPatterns.gcdEuclid(first, second),
            NumberTheoryBaselines.gcd(first, second));
    assertEquals(2_147_483_648L, NumberTheoryBaselines.gcd(Integer.MIN_VALUE, 0));
    assertEquals(2_147_483_648L, NumberTheoryBaselines.gcd(Integer.MIN_VALUE, Integer.MIN_VALUE));
    assertEquals(
        Integer.MAX_VALUE, NumberTheoryBaselines.gcd(Integer.MAX_VALUE, Integer.MAX_VALUE));
  }

  @Test
  void ascendingMultiplesMatchLcmAcrossSmallSignedInputs() {
    for (int first = -50; first <= 50; first++)
      for (int second = -50; second <= 50; second++)
        assertEquals(
            NumberTheoryPatterns.lcm(first, second), NumberTheoryBaselines.lcm(first, second));
    assertEquals(2_147_483_648L, NumberTheoryBaselines.lcm(Integer.MIN_VALUE, 1));
    assertEquals(0, NumberTheoryBaselines.lcm(Integer.MIN_VALUE, 0));
    assertEquals(Integer.MAX_VALUE, NumberTheoryBaselines.lcm(Integer.MAX_VALUE, 1));
  }

  @Test
  void linearFactorisationMatchesSquareRootVersionWithMultiplicity() {
    for (int value = 1; value <= 2000; value++)
      assertEquals(
          NumberTheoryPatterns.primeFactorsTrial(value), NumberTheoryBaselines.primeFactors(value));
    assertEquals(List.of(), NumberTheoryBaselines.primeFactors(1));
    assertEquals(List.of(2, 2, 2, 3, 3, 5), NumberTheoryBaselines.primeFactors(360));
    assertThrows(IllegalArgumentException.class, () -> NumberTheoryBaselines.primeFactors(0));
    assertThrows(IllegalArgumentException.class, () -> NumberTheoryBaselines.primeFactors(-360));
  }
}
