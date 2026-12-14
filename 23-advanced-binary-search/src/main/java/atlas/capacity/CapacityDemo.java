package atlas.capacity;

import java.util.Arrays;

/** Prints every number the chapter 23.09 pages quote. */
public final class CapacityDemo {

    private CapacityDemo() {
    }

    public static void main(String[] args) {
        int[] weights = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println("weights " + Arrays.toString(weights));
        System.out.println("days at 15: " + Capacity.daysNeeded(weights, 15));
        System.out.println("capacity for 5: " + Capacity.minimiseCapacity(weights, 5));
        System.out.println("capacity for 4: " + Capacity.minimiseCapacity(weights, 4));
        System.out.println("loads at 15: " + Arrays.toString(Capacity.loadsEach(weights, 15)));
        System.out.println("q1011 first: " + Q1011.shipWithinDays(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, 5));
        System.out.println("q1011 second: " + Q1011.shipWithinDays(new int[] {3, 2, 2, 4, 1, 4}, 3));
        System.out.println("q1011 third: " + Q1011.shipWithinDays(new int[] {1, 2, 3, 1, 1}, 4));
        System.out.println("q2141 first: " + Q2141.maxRunTime(2, new int[] {3, 3, 3}));
        System.out.println("q2141 second: " + Q2141.maxRunTime(2, new int[] {1, 1, 1, 1}));
    }
}
