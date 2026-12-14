package atlas.math;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Inclusive bounded prime flags. The cap is a teaching allocation policy. */
public final class PrimeTable {
  public static final int MAX_BOUND = 5_000_000;
  private final boolean[] prime;
  private final int count;

  public PrimeTable(int bound) {
    if (bound < 0 || bound > MAX_BOUND)
      throw new IllegalArgumentException("bound must be in [0,5000000]");
    prime = new boolean[bound + 1];
    Arrays.fill(prime, true);
    prime[0] = false;
    if (bound >= 1) prime[1] = false;
    for (int candidate = 2; candidate <= bound / candidate; candidate++) {
      if (!prime[candidate]) continue;
      for (long multiple = (long) candidate * candidate; multiple <= bound; multiple += candidate) {
        prime[(int) multiple] = false;
      }
    }
    int total = 0;
    for (int value = 2; value <= bound; value++) if (prime[value]) total++;
    count = total;
  }

  public boolean isPrime(int value) {
    if (value < 0 || value >= prime.length)
      throw new IllegalArgumentException("query outside prepared range");
    return prime[value];
  }

  public int primeCount() {
    return count;
  }

  /** Fresh ascending output, not the internal flag array. */
  public List<Integer> primes() {
    List<Integer> answer = new ArrayList<>();
    for (int value = 2; value < prime.length; value++) if (prime[value]) answer.add(value);
    return answer;
  }
}
