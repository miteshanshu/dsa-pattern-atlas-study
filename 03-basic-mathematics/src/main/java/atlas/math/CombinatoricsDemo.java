package atlas.math;

public final class CombinatoricsDemo {
  private CombinatoricsDemo() {}

  public static void main(String[] args) {
    System.out.println("zero factorial = " + CombinatoricsCounts.factorial(0));
    System.out.println("five factorial = " + CombinatoricsCounts.factorial(5));
    System.out.println("ordered choices P(5, 2) = " + CombinatoricsCounts.permutations(5, 2));
    System.out.println("unordered choices C(5, 2) = " + CombinatoricsCounts.combinations(5, 2));
    System.out.println("C(100, 50) = " + CombinatoricsCounts.combinations(100, 50));
    System.out.println("Pascal rows = " + CombinatoricsPractice.pascalByAddition(5));
    System.out.println("3 by 7 paths = " + CombinatoricsPractice.uniquePathsByCombinations(3, 7));
  }
}
