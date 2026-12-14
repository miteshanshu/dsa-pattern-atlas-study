package atlas.arrays;

public final class MaximumSubarrayDemo {
  private MaximumSubarrayDemo() {}

  public static void main(String[] args) {
    int[] mixed = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
    System.out.println(MaximumSegments.byKadane(mixed));
    System.out.println(MaximumSegments.byMinimumPrefix(mixed));
    System.out.println(MaximumSegments.byKadane(new int[] {-8, -3, -5}));
    System.out.println(MaximumSegments.byKadane(new int[] {0, 0}));
    System.out.println(
        MaximumSegments.byKadane(new int[] {Integer.MAX_VALUE, Integer.MAX_VALUE}).sum());
    System.out.println(MaximumSubarrayPractice.byDivideAndConquer(mixed));
    System.out.println(CircularMaximums.byComplement(new int[] {5, -3, 5}));
    System.out.println(CircularMaximums.byComplement(new int[] {-3, -2, -3}));
  }
}
