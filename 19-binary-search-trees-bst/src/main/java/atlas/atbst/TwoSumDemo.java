package atlas.atbst;

import java.util.Arrays;

/** Prints the thirteenth row's lesson counters and both practice problems. */
public final class TwoSumDemo {

    private TwoSumDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        BstTwoSum two = new BstTwoSum();
        BstNode lesson = BstEngine.of(50, 30, 70, 20, 40, 60, 80).root();
        int[] targets = {60, 90, 100, 95};
        for (int target : targets) {
            two.reset();
            int[] pair = two.pair(lesson, target);
            System.out.println("lesson pair " + target + " value " + (pair == null ? "none" : Arrays.toString(pair))
                    + " visits " + two.visits() + " moves " + two.steps());
        }
        System.out.println("lesson order " + two.order());
        for (int target : targets) {
            two.reset();
            boolean found = two.pairBySet(lesson, target);
            System.out.println("set " + target + " value " + found + " reads " + two.visits() + " lookups " + two.steps());
        }
        System.out.println("routes 60 " + two.routes(lesson, 60));
        System.out.println("routes 95 " + two.routes(lesson, 95));
        two.reset();
        System.out.println("empty pair 60 value " + Arrays.toString(two.pair(null, 60)) + " visits " + two.visits());
        System.out.println("empty routes 60 " + two.routes(null, 60));

        System.out.println("167 first " + Arrays.toString(Q167.twoSum(new int[] {2, 7, 11, 15}, 9)));
        System.out.println("167 second " + Arrays.toString(Q167.twoSum(new int[] {2, 3, 4}, 6)));
        System.out.println("167 third " + Arrays.toString(Q167.twoSum(new int[] {-1, 0}, -1)));
        System.out.println("1 first " + Arrays.toString(Q1.twoSum(new int[] {2, 7, 11, 15}, 9)));
        System.out.println("1 second " + Arrays.toString(Q1.twoSum(new int[] {3, 2, 4}, 6)));
        System.out.println("1 third " + Arrays.toString(Q1.twoSum(new int[] {3, 3}, 6)));
    }
}
