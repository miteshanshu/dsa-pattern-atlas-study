package atlas.greedy;

import java.util.Arrays;
import java.util.Random;

/** Prints the cases the candy row's ledger records. */
public final class CandyDemo {

    private CandyDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[] lesson = {1, 0, 2};
        Candy.Run run = Candy.minimum(lesson);
        System.out.println("lesson sweets " + run.total() + " each " + Arrays.toString(run.sweets())
                + " steps " + run.steps() + " search " + Candy.brute(lesson));

        int[] level = {1, 2, 2};
        System.out.println("a level pair sweets " + Candy.minimum(level).total() + " each "
                + Arrays.toString(Candy.minimum(level).sweets()) + " search " + Candy.brute(level));

        int[] peak = {1, 3, 4, 5, 2};
        Candy.Run peakRun = Candy.minimum(peak);
        System.out.println("a peak sweets " + peakRun.total() + " left " + Arrays.toString(Candy.fromTheLeft(peak))
                + " right " + Arrays.toString(Candy.fromTheRight(peak)) + " search " + Candy.brute(peak));

        int[] one = {7};
        System.out.println("one child sweets " + Candy.minimum(one).total() + " search " + Candy.brute(one));

        Random random = new Random(2110);
        int[] small = new int[60];
        for (int i = 0; i < small.length; i++) {
            small[i] = random.nextInt(5);
        }
        System.out.println("sixty children sweets " + Candy.minimum(small).total() + " steps "
                + Candy.minimum(small).steps() + " search " + Candy.brute(small));

        int[] many = new int[1000];
        for (int i = 0; i < many.length; i++) {
            many[i] = random.nextInt(1000);
        }
        System.out.println("thousand children sweets " + Candy.minimum(many).total() + " steps "
                + Candy.minimum(many).steps());

        System.out.println("941 first " + Q941.validMountainArray(new int[] {2, 1}));
        System.out.println("941 second " + Q941.validMountainArray(new int[] {3, 5, 5}));
        System.out.println("941 third " + Q941.validMountainArray(new int[] {0, 3, 2, 1}));

        System.out.println("376 first " + Q376.wiggleMaxLength(new int[] {1, 7, 4, 9, 2, 5}));
        System.out.println("376 second " + Q376.wiggleMaxLength(new int[] {1, 17, 5, 10, 13, 15, 10, 5, 16, 8}));
        System.out.println("376 third " + Q376.wiggleMaxLength(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9}));
    }
}
