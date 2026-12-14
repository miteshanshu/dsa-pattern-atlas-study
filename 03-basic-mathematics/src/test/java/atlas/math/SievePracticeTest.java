package atlas.math;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;
import org.junit.jupiter.api.Test;

class SievePracticeTest {
  @Test
  void officialExamples() {
    assertEquals(4, SievePractice.countPrimes(10));
    assertEquals(0, SievePractice.countPrimes(0));
    assertEquals(0, SievePractice.countPrimes(1));
  }

  @Test
  void primeEndpointIsExcluded() {
    assertEquals(0, SievePractice.countPrimes(2));
    assertEquals(1, SievePractice.countPrimes(3));
    assertEquals(4, SievePractice.countPrimes(11));
    assertEquals(5, SievePractice.countPrimes(12));
  }

  @Test
  void denseAndSeededIndependentTrialCounts() {
    for (int limit = 0; limit <= 500; limit++)
      assertEquals(oracle(limit), SievePractice.countPrimes(limit));
    Random random = new Random(204);
    for (int trial = 0; trial < 80; trial++) {
      int limit = random.nextInt(10_000);
      assertEquals(oracle(limit), SievePractice.countPrimes(limit));
    }
  }

  @Test
  void acceptsMaximumPublishedLimitAndRejectsInvalidInputs() {
    int answer = SievePractice.countPrimes(PrimeTable.MAX_BOUND);
    assertTrue(answer > 0);
    assertTrue(answer < PrimeTable.MAX_BOUND);
    assertThrows(IllegalArgumentException.class, () -> SievePractice.countPrimes(-1));
    assertThrows(
        IllegalArgumentException.class, () -> SievePractice.countPrimes(PrimeTable.MAX_BOUND + 1));
  }

  private static int oracle(int limit) {
    int count = 0;
    for (int value = 2; value < limit; value++)
      if (NumberTheoryPatterns.isPrimeTrial(value)) count++;
    return count;
  }
}
