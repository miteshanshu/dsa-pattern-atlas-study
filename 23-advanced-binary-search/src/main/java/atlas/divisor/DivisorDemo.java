package atlas.divisor;

import java.util.Arrays;

/** Prints every number the chapter 23.12 pages quote. */
public final class DivisorDemo {

    private DivisorDemo() {
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 5, 9};
        System.out.println("nums " + Arrays.toString(nums));
        System.out.println("sum at 1: " + Divisor.sumWithDivisor(nums, 1));
        System.out.println("sum at 4: " + Divisor.sumWithDivisor(nums, 4));
        System.out.println("sum at 5: " + Divisor.sumWithDivisor(nums, 5));
        System.out.println("smallest divisor for 6: " + Divisor.smallestDivisor(nums, 6));
        System.out.println("q1283 first: " + Q1283.smallestDivisor(new int[] {1, 2, 5, 9}, 6));
        System.out.println("q1283 second: " + Q1283.smallestDivisor(new int[] {44, 22, 33, 11, 1}, 5));
        System.out.println("q1201 first: " + Q1201.nthUglyNumber(3, 2, 3, 5));
        System.out.println("q1201 second: " + Q1201.nthUglyNumber(4, 2, 3, 4));
        System.out.println("q1201 third: " + Q1201.nthUglyNumber(5, 2, 11, 13));
    }
}
