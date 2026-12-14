package atlas.rate;

import java.util.Arrays;

/** Prints every number the chapter 23.08 pages quote. */
public final class RateDemo {

    private RateDemo() {
    }

    public static void main(String[] args) {
        int[] piles = {4, 9, 5, 12};
        System.out.println("piles " + Arrays.toString(piles));
        System.out.println("hours at 6: " + Rates.hoursNeeded(piles, 6));
        System.out.println("rate for 6: " + Rates.minimiseRate(piles, 6));
        System.out.println("rate for 5: " + Rates.minimiseRate(piles, 5));
        System.out.println("each at 6: " + Arrays.toString(Rates.hoursEach(piles, 6)));
        System.out.println("q875 first: " + Q875.minEatingSpeed(new int[] {3, 6, 7, 11}, 8));
        System.out.println("q875 second: " + Q875.minEatingSpeed(new int[] {30, 11, 23, 4, 20}, 5));
        System.out.println("q2594 first: " + Q2594.repairCars(new int[] {4, 2, 3, 1}, 10));
        System.out.println("q2594 second: " + Q2594.repairCars(new int[] {5, 1, 8}, 6));
    }
}
