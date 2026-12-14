package atlas.atbst;

import java.util.Arrays;

/** Prints the eleventh row's counters: what the predecessor costs and what each problem answers. */
public final class PredecessorDemo {

    private PredecessorDemo() {
    }

    public static void main(String[] args) {
        BstPredecessor search = new BstPredecessor();
        BstNode lesson = new BstInsert().build(new int[] {50, 30, 70, 20, 40, 60, 80});
        for (int value : new int[] {50, 40, 20, 80, 45}) {
            search.reset();
            Integer previous = search.predecessor(lesson, value);
            int previousSteps = search.steps();
            System.out.println("lesson predecessor " + value + " value " + show(previous) + " steps " + previousSteps
                    + " path " + Arrays.toString(search.visited()));
            search.reset();
            Integer byWalk = search.predecessorByWalk(lesson, value);
            System.out.println("lesson walk " + value + " value " + show(byWalk) + " visits " + search.steps());
        }
        search.reset();
        System.out.println("recursive predecessor 40 value " + show(search.predecessorRecursive(lesson, 40, null))
                + " steps " + search.steps());
        System.out.println("lesson routes 50 " + search.routes(lesson, 50));
        System.out.println("lesson routes 40 " + search.routes(lesson, 40));
        search.reset();
        System.out.println("empty predecessor 50 " + show(search.predecessor(null, 50)) + " steps " + search.steps());
        System.out.println("empty routes 50 " + search.routes(null, 50));

        System.out.println("414 first " + Q414.thirdMax(new int[] {3, 2, 1}));
        System.out.println("414 second " + Q414.thirdMax(new int[] {1, 2}));
        System.out.println("414 third " + Q414.thirdMax(new int[] {2, 2, 3, 1}));
        System.out.println("1475 first " + Arrays.toString(Q1475.finalPrices(new int[] {8, 4, 6, 2, 3})));
        System.out.println("1475 second " + Arrays.toString(Q1475.finalPrices(new int[] {1, 2, 3, 4, 5})));
        System.out.println("1475 third " + Arrays.toString(Q1475.finalPrices(new int[] {10, 1, 1, 6})));
    }

    private static String show(Integer value) {
        return value == null ? "none" : value.toString();
    }
}
