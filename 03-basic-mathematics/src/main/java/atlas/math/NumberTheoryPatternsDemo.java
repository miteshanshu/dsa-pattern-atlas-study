package atlas.math;

/** Worked inputs from the number-theory notes, with deterministic console output. */
public final class NumberTheoryPatternsDemo {
  private NumberTheoryPatternsDemo() {}

  public static void main(String[] args) {
    System.out.println("prime 97 = " + NumberTheoryPatterns.isPrimeTrial(97));
    System.out.println("divisors 36 = " + NumberTheoryPatterns.divisors(36));
    System.out.println(
        "gcd minimum int,0 = " + NumberTheoryPatterns.gcdEuclid(Integer.MIN_VALUE, 0));
    System.out.println("lcm -21,6 = " + NumberTheoryPatterns.lcm(-21, 6));
    System.out.println("trial factors 84 = " + NumberTheoryPatterns.primeFactorsTrial(84));
    SmallestPrimeFactors table = new SmallestPrimeFactors(1000);
    System.out.println("table factors 84 = " + table.factorize(84));
    System.out.println("prime bit counts 6..10 = " + NumberTheoryPractice.countPrimeSetBits(6, 10));
    System.out.println("perfect 28 = " + NumberTheoryPractice.checkPerfectNumber(28));
    System.out.println("common factors 12,6 = " + NumberTheoryPractice.commonFactors(12, 6));
    System.out.println("even multiple 5 = " + NumberTheoryPractice.smallestEvenMultiple(5));
    System.out.println(
        "parity multiple 6 = " + NumberTheoryPractice.smallestEvenMultipleByParity(6));
    int[] values = {6, 10, 15};
    System.out.println(
        "distinct factors trial = " + NumberTheoryPractice.distinctPrimeFactorsTrial(values));
    System.out.println(
        "distinct factors table = " + NumberTheoryPractice.distinctPrimeFactorsSpf(values));
  }
}
