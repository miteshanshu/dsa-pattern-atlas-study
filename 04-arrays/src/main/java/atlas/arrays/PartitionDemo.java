package atlas.arrays;

import java.util.Arrays;

public final class PartitionDemo {
  private PartitionDemo() {}

  public static void main(String[] args) {
    int[] parity = {3, 1, 2, 4};
    int boundary = BinaryPartitions.evensFirstInPlace(parity);
    System.out.println("even boundary=" + boundary + ", values=" + Arrays.toString(parity));
    int[] signs = {4, -1, 0, -3, 2};
    boundary = BinaryPartitions.negativesFirstInPlace(signs);
    System.out.println("negative boundary=" + boundary + ", values=" + Arrays.toString(signs));
    System.out.println(
        "stable parity="
            + Arrays.toString(BinaryPartitions.stableEvensFirstCopy(new int[] {3, 1, 2, 4})));
    System.out.println(
        "stable alternating="
            + Arrays.toString(
                StableSignAlternation.positiveFirstCopy(new int[] {3, 1, -2, -5, 2, -4})));
  }
}
