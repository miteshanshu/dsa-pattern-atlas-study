package atlas.arrays;

import java.util.Arrays;

public final class RotationPatternsDemo {
  private RotationPatternsDemo() {}

  public static void main(String[] args) {
    int[] source = {90, 1, 2, 3, 4, 5, 80};
    System.out.println(
        "fresh right range = " + Arrays.toString(RangeRotations.copiedRange(source, 1, 6, 2)));
    System.out.println("original remains = " + Arrays.toString(source));
    int[] alias = source;
    RangeRotations.byReversals(source, 1, 6, 2);
    System.out.println("alias sees range rotation = " + Arrays.toString(alias));
    RangeRotations.byCycles(source, 1, 6, -2);
    System.out.println("inverse restores range = " + Arrays.toString(source));
    int[] cycles = {0, 1, 2, 3, 4, 5};
    RangeRotations.byCycles(cycles, 0, cycles.length, 2);
    System.out.println("two disjoint cycles = " + Arrays.toString(cycles));
    System.out.println("minimum long normalized = " + RangeRotations.step(Long.MIN_VALUE, 5));
    System.out.println(
        "empty fresh length = " + RangeRotations.copiedRange(source, 3, 3, Long.MIN_VALUE).length);
    int[] official = {1, 2, 3, 4, 5, 6, 7};
    RotateArrayPractice.rotate(official, 3);
    System.out.println("189 cyclic replacement = " + Arrays.toString(official));
    int[] repeated = {-1, -100, 3, 99};
    RotateArrayPractice.bySteps(repeated, 2);
    System.out.println("189 repeated shifts = " + Arrays.toString(repeated));
    int[] buffer = {-1, -100, 3, 99};
    RotateArrayPractice.byBuffer(buffer, 2);
    System.out.println("189 buffer copyback = " + Arrays.toString(buffer));
    int[] reverse = {-1, -100, 3, 99};
    RotateArrayPractice.byReversals(reverse, 2);
    System.out.println("189 three reversals = " + Arrays.toString(reverse));
    System.out.println(
        "1752 all cuts = " + SortedRotationPractice.byEveryCut(new int[] {3, 4, 5, 1, 2}));
    System.out.println(
        "1752 circular drops = " + SortedRotationPractice.check(new int[] {3, 4, 5, 1, 2}));
    System.out.println(
        "two drops reject = " + SortedRotationPractice.check(new int[] {2, 1, 3, 4}));
    System.out.println(
        "equal boundaries are legal = " + SortedRotationPractice.check(new int[] {2, 1, 2, 2}));
    System.out.println(
        "already sorted is legal = " + SortedRotationPractice.check(new int[] {1, 2, 3}));
  }
}
