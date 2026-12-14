package atlas.math;

import java.util.Arrays;

public final class SieveModularDemo {
  private SieveModularDemo() {}

  public static void main(String[] args) {
    PrimeTable table = new PrimeTable(20);
    System.out.println("primes through 20 = " + table.primes());
    System.out.println("19 is prime = " + table.isPrime(19));
    System.out.println("primes below 11 = " + SievePractice.countPrimes(11));
    System.out.println("normalize -12 modulo 5 = " + ModularArithmetic.normalize(-12, 5));
    System.out.println(
        "sum modulo 7 = " + ModularArithmetic.add(Long.MAX_VALUE, Long.MAX_VALUE, 7));
    System.out.println(
        "product modulo 1000000007 = "
            + ModularArithmetic.multiply(1_000_000_006, 1_000_000_006, 1_000_000_007));
    System.out.println(
        "prefix divisibility = "
            + Arrays.toString(DivisibilityArrayPractice.divisibilityArray("1400", 7)));
  }
}
