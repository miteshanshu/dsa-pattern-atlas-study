package atlas.math;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/** Problem-shaped number-theory examples. Each method states its accepted domain. */
public final class NumberTheoryPractice {
  private NumberTheoryPractice() {}

  /** LeetCode 762's inclusive range and published bounds. */
  public static int countPrimeSetBits(int left, int right) {
    if (left < 1 || left > right || right > 1_000_000 || right - left > 10_000)
      throw new IllegalArgumentException("range must satisfy the published 762 constraints");
    int answer = 0;
    for (int value = left; value <= right; value++) {
      if (NumberTheoryPatterns.isPrimeTrial(Integer.bitCount(value))) answer++;
    }
    return answer;
  }

  /** Positive int input; the proper-divisor sum uses long. One is not perfect. */
  public static boolean checkPerfectNumber(int value) {
    requirePositive(value);
    if (value == 1) return false;
    long sum = 1;
    for (int divisor = 2; divisor <= value / divisor; divisor++) {
      if (value % divisor != 0) continue;
      sum += divisor;
      int partner = value / divisor;
      if (partner != divisor) sum += partner;
    }
    return sum == value;
  }

  /** Positive int inputs. Counts the divisors of their GCD without storing them. */
  public static int commonFactors(int first, int second) {
    requirePositive(first);
    requirePositive(second);
    int gcd = Math.toIntExact(NumberTheoryPatterns.gcdEuclid(first, second));
    int answer = 0;
    for (int divisor = 1; divisor <= gcd / divisor; divisor++) {
      if (gcd % divisor == 0) answer += divisor == gcd / divisor ? 1 : 2;
    }
    return answer;
  }

  /** Positive int input; throws if the mathematical result cannot fit an int. */
  public static int smallestEvenMultiple(int value) {
    requirePositive(value);
    return Math.toIntExact(NumberTheoryPatterns.lcm(value, 2));
  }

  /** LeetCode 2521 bounds: 1..10000 entries, each in 2..1000. No product is formed. */
  public static int distinctPrimeFactorsTrial(int[] values) {
    validateFactorArray(values);
    Set<Integer> factors = new HashSet<>();
    for (int value : values) factors.addAll(NumberTheoryPatterns.primeFactorsTrial(value));
    return factors.size();
  }

  /** Same contract as the trial version. Includes building one reusable SPF table. */
  public static int distinctPrimeFactorsSpf(int[] values) {
    int maximum = validateFactorArray(values);
    SmallestPrimeFactors table = new SmallestPrimeFactors(maximum);
    Set<Integer> factors = new HashSet<>();
    for (int value : values) factors.addAll(table.factorize(value));
    return factors.size();
  }

  /** Same checked positive-int result contract, specialised to a fixed second input of two. */
  public static int smallestEvenMultipleByParity(int value) {
    requirePositive(value);
    return value % 2 == 0 ? value : Math.multiplyExact(2, value);
  }

  private static int validateFactorArray(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length < 1 || values.length > 10_000)
      throw new IllegalArgumentException("array length must be in [1,10000]");
    int maximum = 2;
    for (int value : values) {
      if (value < 2 || value > 1000)
        throw new IllegalArgumentException("array values must be in [2,1000]");
      maximum = Math.max(maximum, value);
    }
    return maximum;
  }

  private static void requirePositive(int value) {
    if (value <= 0) throw new IllegalArgumentException("positive input required");
  }
}
