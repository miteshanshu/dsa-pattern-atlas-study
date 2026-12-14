package atlas.math;

public final class PowerPatternsDemo {
  private PowerPatternsDemo() {}

  public static void main(String[] args) {
    System.out.println("2 to -3 = " + PowerPatterns.powIterative(2, -3));
    System.out.println("recursive 2 to 10 = " + PowerPatterns.powRecursive(2, 10));
    System.out.println("3 to 13 modulo 17 = " + PowerPatterns.modIterative(3, 13, 17));
    System.out.println("recursive residue = " + PowerPatterns.modRecursive(3, 13, 17));
    System.out.println(
        "minimum exponent, base -1 = " + PowerPatterns.powIterative(-1, Integer.MIN_VALUE));
    System.out.println("modulus-one empty power = " + PowerPatterns.modIterative(0, 0, 1));
    System.out.println("good strings length 5 = " + PowerPractice.countGoodNumbers(5));
    System.out.println("good strings length 50 = " + PowerPractice.countGoodNumbers(50));
  }
}
