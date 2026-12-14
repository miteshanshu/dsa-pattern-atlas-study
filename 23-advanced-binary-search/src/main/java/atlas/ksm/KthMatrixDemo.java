package atlas.ksm;

import java.util.List;

/** Prints the row's lesson and both practice answers. */
public final class KthMatrixDemo {

    private KthMatrixDemo() {
    }

    public static void main(String[] args) {
        int[][] lesson = {{1, 5, 9}, {10, 11, 13}, {12, 13, 15}};
        System.out.println("kth of the three by three at 8: " + KthMatrix.kthSmallest(lesson, 8));
        System.out.println("kth of the three by three at 1: " + KthMatrix.kthSmallest(lesson, 1));
        System.out.println("kth of the three by three at 9: " + KthMatrix.kthSmallest(lesson, 9));
        System.out.println("kth of minus five alone: " + KthMatrix.kthSmallest(new int[][] {{-5}}, 1));
        System.out.println("q1508 first: " + Q1508.rangeSum(new int[] {1, 2, 3, 4}, 4, 1, 5));
        System.out.println("q1508 second: " + Q1508.rangeSum(new int[] {1, 2, 3, 4}, 4, 3, 4));
        System.out.println("q1508 third: " + Q1508.rangeSum(new int[] {1, 2, 3, 4}, 4, 1, 10));
        System.out.println("q2812 first: " + Q2812.maximumSafenessFactor(List.of(List.of(1, 0, 0), List.of(0, 0, 0), List.of(0, 0, 1))));
        System.out.println("q2812 second: " + Q2812.maximumSafenessFactor(List.of(List.of(0, 0, 1), List.of(0, 0, 0), List.of(0, 0, 0))));
        System.out.println("q2812 third: " + Q2812.maximumSafenessFactor(List.of(List.of(0, 0, 0, 1), List.of(0, 0, 0, 0), List.of(0, 0, 0, 0), List.of(1, 0, 0, 0))));
    }
}
