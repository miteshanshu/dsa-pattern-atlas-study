package atlas.math;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class NumberTheoryPatternsTest {
  @Test
  void primalitySmallDomain() {
    for (int n : new int[] {Integer.MIN_VALUE, -1, 0, 1, 4, 9, 25, 49, 121})
      assertFalse(NumberTheoryPatterns.isPrimeTrial(n));
    for (int n : new int[] {2, 3, 5, 97, 46349, Integer.MAX_VALUE})
      assertTrue(NumberTheoryPatterns.isPrimeTrial(n));
  }

  @Test
  void primalityMatchesIndependentSmallOracle() {
    for (int n = 0; n < 1000; n++) {
      int count = 0;
      for (int d = 1; d <= n; d++) if (n % d == 0) count++;
      assertEquals(count == 2, NumberTheoryPatterns.isPrimeTrial(n));
    }
  }

  @Test
  void divisorPairsAreSortedAndSquareRootIsUnique() {
    assertEquals(List.of(1), NumberTheoryPatterns.divisors(1));
    assertEquals(List.of(1, 2, 3, 4, 6, 9, 12, 18, 36), NumberTheoryPatterns.divisors(36));
    assertEquals(List.of(1, 97), NumberTheoryPatterns.divisors(97));
  }

  @Test
  void divisorsRejectInfiniteOrSignedDomain() {
    assertThrows(IllegalArgumentException.class, () -> NumberTheoryPatterns.divisors(0));
    assertThrows(IllegalArgumentException.class, () -> NumberTheoryPatterns.divisors(-12));
  }

  @Test
  void divisorsMatchSimpleEnumeration() {
    for (int n = 1; n <= 500; n++) {
      var expected = new java.util.ArrayList<Integer>();
      for (int d = 1; d <= n; d++) if (n % d == 0) expected.add(d);
      assertEquals(expected, NumberTheoryPatterns.divisors(n));
    }
  }

  @Test
  void maximumIntDivisorGuardDoesNotOverflow() {
    assertEquals(List.of(1, Integer.MAX_VALUE), NumberTheoryPatterns.divisors(Integer.MAX_VALUE));
  }

  @Test
  void gcdZeroAndSigns() {
    assertEquals(0, NumberTheoryPatterns.gcdEuclid(0, 0));
    assertEquals(6, NumberTheoryPatterns.gcdEuclid(-54, 24));
    assertEquals(24, NumberTheoryPatterns.gcdRecursive(0, -24));
    assertEquals(2147483648L, NumberTheoryPatterns.gcdEuclid(Integer.MIN_VALUE, 0));
    assertEquals(
        2147483648L, NumberTheoryPatterns.gcdRecursive(Integer.MIN_VALUE, Integer.MIN_VALUE));
  }

  @Test
  void gcdMethodsMatchBigIntegerOracle() {
    Random r = new Random(319);
    for (int i = 0; i < 2000; i++) {
      int a = r.nextInt(), b = r.nextInt();
      long expected = BigInteger.valueOf(a).gcd(BigInteger.valueOf(b)).longValueExact();
      assertEquals(expected, NumberTheoryPatterns.gcdEuclid(a, b));
      assertEquals(expected, NumberTheoryPatterns.gcdRecursive(a, b));
    }
  }

  @Test
  void lcmHandlesZerosAndSigns() {
    assertEquals(0, NumberTheoryPatterns.lcm(0, 0));
    assertEquals(0, NumberTheoryPatterns.lcm(Integer.MIN_VALUE, 0));
    assertEquals(72, NumberTheoryPatterns.lcm(-24, 18));
    assertEquals(2147483648L, NumberTheoryPatterns.lcm(Integer.MIN_VALUE, -1));
  }

  @Test
  void lcmMatchesBigIntegerIncludingLargestMagnitudes() {
    int[] values = {Integer.MIN_VALUE, Integer.MAX_VALUE, -46341, -1, 0, 1, 2, 46341};
    for (int a : values)
      for (int b : values) {
        BigInteger x = BigInteger.valueOf(a).abs(), y = BigInteger.valueOf(b).abs();
        long expected = a == 0 || b == 0 ? 0 : x.divide(x.gcd(y)).multiply(y).longValueExact();
        assertEquals(expected, NumberTheoryPatterns.lcm(a, b));
      }
  }

  @Test
  void trialFactorizationKeepsMultiplicity() {
    assertEquals(List.of(), NumberTheoryPatterns.primeFactorsTrial(1));
    assertEquals(List.of(2, 2, 2, 3, 3, 5), NumberTheoryPatterns.primeFactorsTrial(360));
    assertEquals(List.of(97), NumberTheoryPatterns.primeFactorsTrial(97));
  }

  @Test
  void factorizationRejectsNonpositiveInputs() {
    assertThrows(IllegalArgumentException.class, () -> NumberTheoryPatterns.primeFactorsTrial(0));
    assertThrows(IllegalArgumentException.class, () -> NumberTheoryPatterns.primeFactorsTrial(-12));
  }

  @Test
  void primeAtIntBoundaryRemainsAResidualFactor() {
    assertEquals(
        List.of(Integer.MAX_VALUE), NumberTheoryPatterns.primeFactorsTrial(Integer.MAX_VALUE));
  }

  @Test
  void spfBuilderEnforcesItsExplicitMemoryDomain() {
    assertThrows(IllegalArgumentException.class, () -> new SmallestPrimeFactors(0));
    assertThrows(IllegalArgumentException.class, () -> new SmallestPrimeFactors(Integer.MAX_VALUE));
    assertThrows(IllegalArgumentException.class, () -> new SmallestPrimeFactors(5_000_001));
    assertEquals(List.of(), new SmallestPrimeFactors(1).factorize(1));
  }

  @Test
  void spfQueriesStayInTheirTable() {
    var table = new SmallestPrimeFactors(12);
    assertThrows(IllegalArgumentException.class, () -> table.factorize(0));
    assertThrows(IllegalArgumentException.class, () -> table.factorize(13));
    assertEquals(List.of(2, 2, 3), table.factorize(12));
    assertEquals(List.of(11), table.factorize(11));
  }

  @Test
  void spfMatchesTrialAcrossDenseDomain() {
    var table = new SmallestPrimeFactors(10000);
    for (int n = 1; n <= 10000; n++)
      assertEquals(NumberTheoryPatterns.primeFactorsTrial(n), table.factorize(n), "n=" + n);
  }

  @Test
  void largestPermittedTableIncludesItsUpperEndpoint() {
    var table = new SmallestPrimeFactors(SmallestPrimeFactors.MAX_BOUND);
    assertEquals(
        NumberTheoryPatterns.primeFactorsTrial(SmallestPrimeFactors.MAX_BOUND),
        table.factorize(SmallestPrimeFactors.MAX_BOUND));
  }

  @Test
  void returnedFactorsAreFreshRatherThanInternalState() {
    var table = new SmallestPrimeFactors(100);
    var result = table.factorize(60);
    result.clear();
    assertEquals(List.of(2, 2, 3, 5), table.factorize(60));
  }

  @Test
  void primeProductsReconstructEachInput() {
    var table = new SmallestPrimeFactors(10000);
    for (int n = 1; n <= 10000; n++) {
      int product = 1, previous = 1;
      for (int p : table.factorize(n)) {
        assertTrue(NumberTheoryPatterns.isPrimeTrial(p));
        assertTrue(p >= previous);
        previous = p;
        product = Math.multiplyExact(product, p);
      }
      assertEquals(n, product);
    }
  }
}
