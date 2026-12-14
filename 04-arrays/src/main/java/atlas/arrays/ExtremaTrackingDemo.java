package atlas.arrays;

import java.util.Arrays;

public final class ExtremaTrackingDemo {
  private ExtremaTrackingDemo() {}

  public static void main(String[] args) {
    int[] values = {8, -4, 8, -4, 3};
    System.out.println("separate scans = " + ArrayExtremaTracker.separateScans(values));
    System.out.println("single pass = " + ArrayExtremaTracker.singlePass(values));
    System.out.println("unchanged input = " + Arrays.toString(values));
    System.out.println("all equal = " + ArrayExtremaTracker.singlePass(new int[] {5, 5, 5}));
    System.out.println(
        "negative maximum = " + ArrayExtremaTracker.singlePass(new int[] {-8, -2, -6}));
    System.out.println(
        "three-pass salary average = "
            + SalaryTrackingPractice.averageWithThreePasses(new int[] {4000, 3000, 1000, 2000}));
    System.out.println(
        "single-pass salary average = "
            + SalaryTrackingPractice.average(new int[] {4000, 3000, 1000, 2000}));
    System.out.println(
        "remove one occurrence each = "
            + SalaryTrackingPractice.average(new int[] {2, 2, 10, 10, 6}));
    System.out.println(
        "wide salary sum = "
            + SalaryTrackingPractice.average(
                new int[] {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE}));
    int[] interior = {-3, 3, 3, 90};
    System.out.println(
        "interior by rescanning = " + InteriorCountPractice.countByRescanning(interior));
    System.out.println(
        "interior in two passes = " + InteriorCountPractice.countWithTwoPasses(interior));
    System.out.println(
        "interior by boundary counts = " + InteriorCountPractice.countElements(interior));
    System.out.println(
        "all equal has no strict interior = "
            + InteriorCountPractice.countElements(new int[] {7, 7, 7}));
    System.out.println("empty course count = " + InteriorCountPractice.countElements(new int[0]));
  }
}
