package atlas.math;

import java.util.ArrayList;
import java.util.List;

/** Integer-domain number theory. Signs and zero are handled by each method's contract. */
public final class NumberTheoryPatterns {
  private NumberTheoryPatterns() {}

  public static boolean isPrimeTrial(int value) {
    if (value < 2) return false;
    if ((value & 1) == 0) return value == 2;
    for (int candidate = 3; candidate <= value / candidate; candidate += 2)
      if (value % candidate == 0) return false;
    return true;
  }

  /** Sorted positive divisors. Zero and negative inputs do not have this contract. */
  public static List<Integer> divisors(int value) {
    requirePositive(value);
    List<Integer> small = new ArrayList<>();
    List<Integer> large = new ArrayList<>();
    for (int candidate = 1; candidate <= value / candidate; candidate++) {
      if (value % candidate != 0) continue;
      small.add(candidate);
      int partner = value / candidate;
      if (partner != candidate) large.add(partner);
    }
    for (int i = large.size() - 1; i >= 0; i--) small.add(large.get(i));
    return small;
  }

  /** Nonnegative long result includes abs(Integer.MIN_VALUE). Convention gcd(0,0)=0. */
  public static long gcdEuclid(int first, int second) {
    long a = Math.abs((long) first), b = Math.abs((long) second);
    while (b != 0) {
      long remainder = a % b;
      a = b;
      b = remainder;
    }
    return a;
  }

  public static long gcdRecursive(int first, int second) {
    return gcdPositive(Math.abs((long) first), Math.abs((long) second));
  }

  private static long gcdPositive(long a, long b) {
    return b == 0 ? a : gcdPositive(b, a % b);
  }

  /** LCM is zero if either input is zero. Divide before multiplying. */
  public static long lcm(int first, int second) {
    if (first == 0 || second == 0) return 0;
    long a = Math.abs((long) first), b = Math.abs((long) second);
    return Math.multiplyExact(a / gcdEuclid(first, second), b);
  }

  /** Ascending factors, with multiplicity. One has an empty factorisation. */
  public static List<Integer> primeFactorsTrial(int value) {
    requirePositive(value);
    List<Integer> factors = new ArrayList<>();
    int remaining = value;
    for (int candidate = 2; candidate <= remaining / candidate; candidate++) {
      while (remaining % candidate == 0) {
        factors.add(candidate);
        remaining /= candidate;
      }
    }
    if (remaining > 1) factors.add(remaining);
    return factors;
  }

  private static void requirePositive(int value) {
    if (value <= 0) throw new IllegalArgumentException("positive input required");
  }
}
