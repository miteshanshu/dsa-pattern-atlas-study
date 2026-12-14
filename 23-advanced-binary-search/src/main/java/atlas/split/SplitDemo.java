package atlas.split;

import java.util.Arrays;

/** Prints every number the chapter 23.10 pages quote. */
public final class SplitDemo {

    private SplitDemo() {
    }

    public static void main(String[] args) {
        int[] nums = {7, 2, 5, 10, 8};
        System.out.println("nums " + Arrays.toString(nums));
        System.out.println("pieces at 18: " + Split.piecesNeeded(nums, 18));
        System.out.println("largest sum for 2: " + Split.minimiseLargestSum(nums, 2));
        System.out.println("largest sum for 3: " + Split.minimiseLargestSum(nums, 3));
        System.out.println("loads at 18: " + Arrays.toString(Split.loadsEach(nums, 18)));
        System.out.println("q410 first: " + Q410.splitArray(new int[] {7, 2, 5, 10, 8}, 2));
        System.out.println("q410 second: " + Q410.splitArray(new int[] {1, 2, 3, 4, 5}, 2));
        System.out.println("q1802 first: " + Q1802.maxValue(4, 2, 6));
        System.out.println("q1802 second: " + Q1802.maxValue(6, 1, 10));
    }
}
