package atlas.math;

import java.util.ArrayList;
import java.util.List;

/** Straight scans for comparison and small-input study, not large-range performance. */
public final class NumberTheoryBaselines {
  private NumberTheoryBaselines() {}

  public static boolean isPrime(int value) {
    if (value < 2) return false;
    for (int divisor = 2; divisor < value; divisor++) if (value % divisor == 0) return false;
    return true;
  }

  public static List<Integer> divisors(int value) {
    requirePositive(value);
    List<Integer> answer = new ArrayList<>();
    // A long cursor can advance beyond Integer.MAX_VALUE without wrapping.
    for (long divisor = 1; divisor <= value; divisor++)
      if (value % divisor == 0) answer.add((int) divisor);
    return answer;
  }

  public static long gcd(int first, int second) {
    long a = Math.abs((long) first), b = Math.abs((long) second);
    if (a == 0) return b;
    if (b == 0) return a;
    for (long divisor = Math.min(a, b); divisor >= 2; divisor--)
      if (a % divisor == 0 && b % divisor == 0) return divisor;
    return 1;
  }

  public static long lcm(int first, int second) {
    if (first == 0 || second == 0) return 0;
    long a = Math.abs((long) first), b = Math.abs((long) second);
    long step = Math.max(a, b), other = Math.min(a, b);
    // The product is a common multiple and is at most 2^62 for signed-int inputs.
    long upper = a * b;
    for (long multiple = step; multiple <= upper; multiple += step)
      if (multiple % other == 0) return multiple;
    throw new AssertionError("positive input product must be a common multiple");
  }

  public static List<Integer> primeFactors(int value) {
    requirePositive(value);
    List<Integer> factors = new ArrayList<>();
    int remaining = value;
    for (long divisor = 2; divisor <= remaining; divisor++) {
      while (remaining % divisor == 0) {
        factors.add((int) divisor);
        remaining /= (int) divisor;
      }
    }
    return factors;
  }

  private static void requirePositive(int value) {
    if (value <= 0) throw new IllegalArgumentException("positive input required");
  }
}
