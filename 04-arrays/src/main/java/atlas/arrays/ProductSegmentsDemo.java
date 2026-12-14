package atlas.arrays;

public final class ProductSegmentsDemo {
  private ProductSegmentsDemo() {}

  public static void main(String[] args) {
    int[] values = {-2, 3, -4, 0, -1};
    ProductSegments.Segment best = ProductSegments.maximum(values);
    System.out.println(
        "maximum=" + best.product() + " range=[" + best.from() + "," + best.toExclusive() + ")");
    System.out.println("prefix-suffix=" + ProductSegments.prefixSuffix(values));
    System.out.println("checked-long=" + ProductSegments.maximumCheckedLong(values));
    System.out.println(
        "positive-length=" + ProductPractice.longestPositive(new int[] {0, 1, -2, -3, -4}));
    System.out.println("any-three=" + ProductPractice.maximumThree(new int[] {-10, 4, -10, 5}));
  }
}
