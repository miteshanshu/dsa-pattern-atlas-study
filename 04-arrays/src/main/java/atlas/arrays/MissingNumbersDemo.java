package atlas.arrays;

import java.util.Arrays;

public final class MissingNumbersDemo {
  private MissingNumbersDemo() {}

  public static void main(String[] args) {
    int[] one = {3, 0, 1};
    System.out.println(MissingNumberPractice.byScanning(one));
    System.out.println(MissingNumberPractice.missingNumber(one));
    System.out.println(MissingNumberPractice.bySum(one));
    int[] placed = one.clone();
    System.out.println(MissingNumberPractice.byCyclic(placed));
    System.out.println(Arrays.toString(placed));
    int[] many = {4, 3, 2, 7, 8, 2, 3, 1};
    System.out.println(DisappearedNumbersPractice.byPresence(many));
    System.out.println(DisappearedNumbersPractice.findDisappearedNumbers(many));
    System.out.println(Arrays.toString(many));
  }
}
