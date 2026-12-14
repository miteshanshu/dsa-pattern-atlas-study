package atlas.greedy;

import java.util.Random;

/** Prints the cases the minimum-number-of-arrows row's ledger records. */
public final class ArrowsDemo {

    private ArrowsDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[][] lesson = {{10, 16}, {2, 8}, {1, 6}, {7, 12}};
        System.out.println("lesson " + Arrows.minArrows(lesson) + " chain " + Arrows.minArrowsByChain(lesson)
                + " brute " + Arrows.brute(lesson) + " shots " + Arrows.shotPoints(lesson));

        int[][] touching = {{1, 2}, {2, 3}, {3, 4}};
        System.out.println("touching " + Arrows.minArrows(touching) + " chain " + Arrows.minArrowsByChain(touching));

        int[][] nested = {{1, 10}, {2, 3}, {4, 5}};
        System.out.println("nested " + Arrows.minArrows(nested) + " chain " + Arrows.minArrowsByChain(nested));

        int[][] apart = {{1, 2}, {3, 4}, {5, 6}};
        System.out.println("apart " + Arrows.minArrows(apart) + " chain " + Arrows.minArrowsByChain(apart));

        int[][] one = {{7, 9}};
        System.out.println("one balloon " + Arrows.minArrows(one) + " shots " + Arrows.shotPoints(one));

        int[][] same = {{2, 5}, {2, 5}, {2, 5}};
        System.out.println("three copies " + Arrows.minArrows(same) + " chain " + Arrows.minArrowsByChain(same));

        Random random = new Random(2120);
        int agreed = 0;
        for (int trial = 0; trial < 200; trial++) {
            int count = 1 + random.nextInt(5);
            int[][] points = new int[count][2];
            for (int i = 0; i < count; i++) {
                int a = random.nextInt(9);
                int b = a + random.nextInt(4);
                points[i] = new int[] {a, b};
            }
            int scan = Arrows.minArrows(points);
            if (scan == Arrows.brute(points) && scan == Arrows.minArrowsByChain(points)) {
                agreed++;
            }
        }
        System.out.println("two hundred sets agree " + agreed);

        int[][] q452 = {{10, 16}, {2, 8}, {1, 6}, {7, 12}};
        System.out.println("q452 lesson " + Q452.findMinArrowShots(q452) + " brute " + Arrows.brute(q452));

        int[][] events = {{1, 3, 2}, {4, 5, 2}, {2, 4, 3}};
        int[][] overlap = {{1, 3, 2}, {4, 5, 2}, {1, 5, 5}};
        int[][] copies = {{1, 5, 3}, {1, 5, 3}, {1, 5, 3}};
        System.out.println("q2054 first " + Q2054.maxTwoEvents(events) + " brute " + Q2054.brute(events));
        System.out.println("q2054 second " + Q2054.maxTwoEvents(overlap) + " brute " + Q2054.brute(overlap));
        System.out.println("q2054 third " + Q2054.maxTwoEvents(copies) + " brute " + Q2054.brute(copies));

        System.out.println("q1326 first " + Q1326.minTaps(5, new int[] {3, 4, 1, 1, 0, 0})
                + " brute " + Q1326.brute(5, new int[] {3, 4, 1, 1, 0, 0}));
        System.out.println("q1326 second " + Q1326.minTaps(3, new int[] {0, 0, 0, 0})
                + " brute " + Q1326.brute(3, new int[] {0, 0, 0, 0}));
        System.out.println("q1326 third " + Q1326.minTaps(7, new int[] {1, 2, 1, 0, 2, 1, 0, 1})
                + " brute " + Q1326.brute(7, new int[] {1, 2, 1, 0, 2, 1, 0, 1}));
    }
}
