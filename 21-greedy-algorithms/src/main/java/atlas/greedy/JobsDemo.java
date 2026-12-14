package atlas.greedy;

import java.util.Random;

/** Prints the cases the job-sequencing row's ledger records. */
public final class JobsDemo {

    private JobsDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[][] lesson = {{2, 100}, {1, 19}, {2, 27}, {1, 25}, {3, 15}};
        JobSequencing.Run slots = JobSequencing.bySlots(lesson, 3);
        System.out.println("lesson profit " + slots.profit() + " taken " + slots.taken()
                + " steps " + slots.steps() + " union steps " + JobSequencing.byUnionFind(lesson, 3).steps());

        int[][] oneJob = {{1, 40}};
        System.out.println("one job profit " + JobSequencing.bySlots(oneJob, 1).profit());

        int[][] sameDeadline = {{1, 10}, {1, 30}, {1, 20}};
        System.out.println("three jobs on one slot profit " + JobSequencing.bySlots(sameDeadline, 1).profit());

        int[][] late = {{9, 50}, {1, 60}};
        System.out.println("a deadline past the slots profit " + JobSequencing.bySlots(late, 2).profit());

        int[][] empty = {};
        System.out.println("no jobs profit " + JobSequencing.bySlots(empty, 4).profit());

        Random random = new Random(2105);
        int[][] many = new int[1000][2];
        for (int i = 0; i < many.length; i++) {
            many[i][0] = 1 + random.nextInt(400);
            many[i][1] = 1 + random.nextInt(1000);
        }
        JobSequencing.Run thousand = JobSequencing.bySlots(many, 400);
        JobSequencing.Run fast = JobSequencing.byUnionFind(many, 400);
        System.out.println("thousand jobs profit " + thousand.profit() + " taken " + thousand.taken()
                + " steps " + thousand.steps() + " union steps " + fast.steps()
                + " same " + (thousand.profit() == fast.profit()));

        System.out.println("2037 first " + Q2037.minMovesToSeat(new int[] {3, 1, 5}, new int[] {2, 7, 4}));
        System.out.println("2037 second " + Q2037.minMovesToSeat(new int[] {4, 1, 5, 9}, new int[] {1, 3, 2, 6}));
        System.out.println("2037 third " + Q2037.minMovesToSeat(new int[] {2, 2, 6, 6}, new int[] {1, 3, 2, 6}));

        System.out.println("1665 first " + Q1665.minimumEffort(new int[][] {{1, 2}, {2, 4}, {4, 8}}));
        System.out.println("1665 second " + Q1665.minimumEffort(
                new int[][] {{1, 3}, {2, 4}, {10, 11}, {10, 12}, {8, 9}}));
        System.out.println("1665 third " + Q1665.minimumEffort(
                new int[][] {{1, 7}, {2, 8}, {3, 9}, {4, 10}, {5, 11}, {6, 12}}));
    }
}
