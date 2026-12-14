package atlas.math;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimeTableTest {
  @Test
  void zeroAndOneHaveNoPrimes() {
    PrimeTable zero = new PrimeTable(0), one = new PrimeTable(1);
    assertFalse(zero.isPrime(0));
    assertFalse(one.isPrime(1));
    assertEquals(0, zero.primeCount());
    assertEquals(List.of(), one.primes());
  }

  @Test
  void inclusiveEndpointAndSmallKnownLists() {
    assertEquals(List.of(2), new PrimeTable(2).primes());
    assertEquals(List.of(2, 3, 5, 7, 11, 13, 17, 19), new PrimeTable(20).primes());
    assertTrue(new PrimeTable(19).isPrime(19));
  }

  @Test
  void everyFlagMatchesIndependentTrialDivision() {
    PrimeTable table = new PrimeTable(100_000);
    int expected = 0;
    for (int value = 0; value <= 100_000; value++) {
      boolean prime = NumberTheoryPatterns.isPrimeTrial(value);
      assertEquals(prime, table.isPrime(value), "value=" + value);
      if (prime) expected++;
    }
    assertEquals(expected, table.primeCount());
  }

  @Test
  void squareStartMarksSquareAndLaterMultiples() {
    PrimeTable table = new PrimeTable(121);
    for (int composite : new int[] {4, 9, 25, 35, 49, 77, 121})
      assertFalse(table.isPrime(composite));
    assertTrue(table.isPrime(11));
    assertTrue(table.isPrime(113));
  }

  @Test
  void fullTeachingBoundHasSafeEndpointAndCount() {
    PrimeTable table = new PrimeTable(PrimeTable.MAX_BOUND);
    assertFalse(table.isPrime(PrimeTable.MAX_BOUND));
    assertEquals(
        NumberTheoryPatterns.isPrimeTrial(PrimeTable.MAX_BOUND - 1),
        table.isPrime(PrimeTable.MAX_BOUND - 1));
    assertEquals(table.primes().size(), table.primeCount());
  }

  @Test
  void returnedListsCannotCorruptPreparedTable() {
    PrimeTable table = new PrimeTable(10);
    List<Integer> first = table.primes();
    first.clear();
    assertEquals(List.of(2, 3, 5, 7), table.primes());
    assertEquals(4, table.primeCount());
    assertTrue(table.isPrime(7));
  }

  @Test
  void rejectsAllocationAndQueryDomainViolations() {
    for (int value : new int[] {-1, PrimeTable.MAX_BOUND + 1, Integer.MAX_VALUE})
      assertThrows(IllegalArgumentException.class, () -> new PrimeTable(value));
    PrimeTable table = new PrimeTable(10);
    assertThrows(IllegalArgumentException.class, () -> table.isPrime(-1));
    assertThrows(IllegalArgumentException.class, () -> table.isPrime(11));
  }

  @Test
  void repeatedTrialBaselineMatchesSmallTables() {
    for (int bound = 0; bound <= 300; bound++) {
      boolean[] expected = PrimeTableBaselines.flagsByTrial(bound);
      PrimeTable table = new PrimeTable(bound);
      for (int value = 0; value <= bound; value++)
        assertEquals(expected[value], table.isPrime(value));
    }
    assertThrows(IllegalArgumentException.class, () -> PrimeTableBaselines.flagsByTrial(-1));
    assertThrows(
        IllegalArgumentException.class,
        () -> PrimeTableBaselines.flagsByTrial(PrimeTable.MAX_BOUND + 1));
  }
}
