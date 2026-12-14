package atlas.greedy;

import java.util.Random;

/** Prints the cases the knapsack row's ledger records. */
public final class FractionalDemo {

    private FractionalDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[][] lesson = {{10, 60}, {20, 100}, {30, 120}};
        System.out.println("lesson value " + show(FractionalKnapsack.byRatio(lesson, 50).value())
                + " steps " + FractionalKnapsack.byRatio(lesson, 50).steps()
                + " whole " + show(FractionalKnapsack.wholeOnly(lesson, 50).value())
                + " best whole " + show(FractionalKnapsack.bruteWholeOnly(lesson, 50)));

        int[][] heavyFirst = {{30, 120}, {20, 100}, {10, 60}};
        System.out.println("the same items in another order "
                + show(FractionalKnapsack.byRatio(heavyFirst, 50).value()));

        int[][] oneItem = {{4, 10}};
        System.out.println("one item of four into a capacity of two "
                + show(FractionalKnapsack.byRatio(oneItem, 2).value()));

        int[][] exact = {{5, 10}, {5, 10}};
        System.out.println("two items that fit exactly " + show(FractionalKnapsack.byRatio(exact, 10).value()));

        int[][] boxes = {{1, 3}, {2, 2}, {3, 1}};
        System.out.println("1710 first " + Q1710.maximumUnits(boxes, 4));
        System.out.println("1710 second " + Q1710.maximumUnits(
                new int[][] {{5, 10}, {2, 5}, {4, 7}, {3, 9}}, 10));

        System.out.println("1833 first " + Q1833.maxIceCream(new int[] {1, 3, 2, 4, 1}, 7));
        System.out.println("1833 second " + Q1833.maxIceCream(new int[] {10, 6, 8, 7, 7, 8}, 5));
        System.out.println("1833 third " + Q1833.maxIceCream(new int[] {1, 6, 3, 1, 2, 5}, 20));

        Random random = new Random(2104);
        int[][] many = new int[1000][2];
        for (int i = 0; i < many.length; i++) {
            many[i][0] = 1 + random.nextInt(50);
            many[i][1] = 1 + random.nextInt(500);
        }
        FractionalKnapsack.Run run = FractionalKnapsack.byRatio(many, 5000);
        System.out.println("thousand items value " + show(run.value()) + " steps " + run.steps()
                + " whole " + show(FractionalKnapsack.wholeOnly(many, 5000).value()));
    }

    private static String show(double value) {
        if (value == Math.rint(value)) {
            return String.valueOf((long) value);
        }
        return String.format("%.2f", value);
    }
}
