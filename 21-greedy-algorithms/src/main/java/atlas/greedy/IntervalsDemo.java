package atlas.greedy;

import java.util.Random;

/** Prints the cases the interval row's ledger records. */
public final class IntervalsDemo {

    private IntervalsDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[][] lesson = {{1, 2}, {2, 3}, {3, 4}, {1, 3}};
        Intervals.Run kept = Intervals.keep(lesson);
        System.out.println("lesson intervals kept " + kept.value() + " removals "
                + Intervals.removals(lesson) + " steps " + kept.steps());

        int[][] touching = {{1, 2}, {2, 3}};
        System.out.println("touching pair kept " + Intervals.keep(touching).value() + " removals "
                + Intervals.removals(touching));

        int[][] copies = {{1, 2}, {1, 2}, {1, 2}};
        System.out.println("three copies kept " + Intervals.keep(copies).value() + " removals "
                + Intervals.removals(copies));

        int[][] nested = {{1, 10}, {2, 3}};
        System.out.println("nested pair kept " + Intervals.keep(nested).value() + " removals "
                + Intervals.removals(nested));

        int[][] balloons = {{10, 16}, {2, 8}, {1, 6}, {7, 12}};
        System.out.println("arrows lesson " + Intervals.points(balloons).value() + " steps "
                + Intervals.points(balloons).steps());

        int[][] apart = {{1, 2}, {3, 4}, {5, 6}, {7, 8}};
        System.out.println("arrows apart " + Intervals.points(apart).value());

        int[][] chain = {{1, 2}, {2, 3}, {3, 4}, {4, 5}};
        System.out.println("arrows chain " + Intervals.points(chain).value());

        Random random = new Random(2103);
        int[][] many = new int[1000][2];
        for (int i = 0; i < many.length; i++) {
            int start = random.nextInt(10_000);
            many[i][0] = start;
            many[i][1] = start + 1 + random.nextInt(50);
        }
        System.out.println("thousand intervals kept " + Intervals.keep(many).value() + " removals "
                + Intervals.removals(many) + " steps " + Intervals.keep(many).steps()
                + " arrows " + Intervals.points(many).value() + " arrows steps "
                + Intervals.points(many).steps());

        System.out.println("435 first " + Q435.eraseOverlapIntervals(lesson));
        System.out.println("435 second " + Q435.eraseOverlapIntervals(copies));
        System.out.println("435 third " + Q435.eraseOverlapIntervals(touching));
        System.out.println("452 first " + Q452.findMinArrowShots(balloons));
        System.out.println("452 second " + Q452.findMinArrowShots(apart));
        System.out.println("452 third " + Q452.findMinArrowShots(chain));
    }
}
