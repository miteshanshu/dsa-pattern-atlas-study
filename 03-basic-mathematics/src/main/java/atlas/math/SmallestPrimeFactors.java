package atlas.math;

import java.util.ArrayList;
import java.util.List;

/** Reusable bounded precomputation. The table stays private to preserve its invariant. */
public final class SmallestPrimeFactors {
  // Explicit teaching memory guard, not a mathematical upper bound for the algorithm.
  public static final int MAX_BOUND = 5_000_000;
  private final int[] smallest;

  public SmallestPrimeFactors(int bound) {
    if (bound < 1 || bound > MAX_BOUND)
      throw new IllegalArgumentException("bound must be in [1,5000000]");
    smallest = new int[bound + 1];
    smallest[1] = 1;
    for (int prime = 2; prime <= bound; prime++) {
      if (smallest[prime] != 0) continue;
      smallest[prime] = prime;
      if (prime > bound / prime) continue;
      for (long multiple = (long) prime * prime; multiple <= bound; multiple += prime) {
        int index = (int) multiple;
        if (smallest[index] == 0) smallest[index] = prime;
      }
    }
  }

  /** O(log value) factors per query after the table is built. */
  public List<Integer> factorize(int value) {
    if (value < 1 || value >= smallest.length)
      throw new IllegalArgumentException("value outside precomputed domain");
    List<Integer> factors = new ArrayList<>();
    while (value > 1) {
      int factor = smallest[value];
      factors.add(factor);
      value /= factor;
    }
    return factors;
  }
}
