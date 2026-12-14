package atlas.arrays;

import java.util.Arrays;

public final class ZeroCompactionDemo {
  private ZeroCompactionDemo() {}

  public static void main(String[] args) {
    int[] input = {90, 0, 4, 0, 2, 7, 0, 80};
    System.out.println("original: " + Arrays.toString(input));
    System.out.println(
        "fresh selected range: " + Arrays.toString(ZeroCompaction.copiedRange(input, 1, 7)));
    System.out.println("input after copy: " + Arrays.toString(input));
    int[] overwritten = input.clone();
    System.out.println("absolute zero boundary: " + ZeroCompaction.byOverwrite(overwritten, 1, 7));
    System.out.println("overwrite: " + Arrays.toString(overwritten));
    int[] swapped = input.clone();
    ZeroCompaction.bySwapping(swapped, 1, 7);
    System.out.println("swap frontier: " + Arrays.toString(swapped));
    int[] shifted = input.clone();
    ZeroCompaction.byShifting(shifted, 1, 7);
    System.out.println("stable shifts: " + Arrays.toString(shifted));
    int[] official = {0, 1, 0, 3, 12};
    MoveZeroesPractice.moveZeroes(official);
    System.out.println("283: " + Arrays.toString(official));
    int[] operations = {1, 2, 2, 1, 1, 0};
    System.out.println(
        "2460 copied: " + Arrays.toString(ApplyOperationsPractice.byBuffer(operations)));
    System.out.println("2460 original: " + Arrays.toString(operations));
    System.out.println(
        "2460 fused: " + Arrays.toString(ApplyOperationsPractice.applyOperations(operations)));
    System.out.println(
        "do not merge repeatedly: "
            + Arrays.toString(ApplyOperationsPractice.applyOperations(new int[] {2, 2, 4})));
    System.out.println(
        "do not compact before operations: "
            + Arrays.toString(ApplyOperationsPractice.applyOperations(new int[] {2, 0, 2})));
  }
}
