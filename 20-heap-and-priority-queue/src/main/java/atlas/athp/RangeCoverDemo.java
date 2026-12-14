package atlas.athp;

import java.util.Random;

/** Runs the range readings and prints what each counted. */
public final class RangeCoverDemo {

    private RangeCoverDemo() {
    }

    public static void main(String[] args) {
        show("four and three", new int[][] {{4, 10, 15, 24, 26}, {0, 9, 12, 20}, {5, 18, 22, 30}});
        show("three equal", new int[][] {{1, 2, 3}, {1, 2, 3}, {1, 2, 3}});
        show("two single", new int[][] {{10}, {11}});
        show("one list", new int[][] {{5, 7, 9}});
        show("overlapping", new int[][] {{1, 5, 9}, {2, 6, 10}, {3, 7, 11}});
        thousand();
        System.out.println("2462 first " + Q2462.totalCost(new int[] {17, 12, 10, 2, 7, 2, 11, 20, 8}, 3, 4));
        System.out.println("2462 second " + Q2462.totalCost(new int[] {1, 2, 4, 1}, 3, 3));
        System.out.println("1942 first " + Q1942.smallestChair(new int[][] {{1, 4}, {2, 3}, {4, 6}}, 1));
        System.out.println("1942 second " + Q1942.smallestChair(new int[][] {{3, 10}, {1, 5}, {2, 6}}, 0));
    }

    private static void show(String name, int[][] lists) {
        RangeCover.Run heap = RangeCover.byHeap(lists);
        RangeCover.Run sweep = RangeCover.bySweep(lists);
        System.out.println(name + " heap " + heap.low() + ".." + heap.high()
                + " width " + heap.width() + " pops " + heap.pops() + " pushes " + heap.pushes()
                + " windows " + heap.windows()
                + " sweep " + sweep.low() + ".." + sweep.high()
                + " width " + sweep.width() + " windows " + sweep.windows()
                + " same width " + (heap.width() == sweep.width()));
    }

    private static void thousand() {
        Random random = new Random(2019);
        int[][] lists = new int[5][200];
        for (int list = 0; list < lists.length; list++) {
            int value = random.nextInt(100);
            for (int i = 0; i < lists[list].length; i++) {
                value += 1 + random.nextInt(20);
                lists[list][i] = value;
            }
        }
        RangeCover.Run heap = RangeCover.byHeap(lists);
        RangeCover.Run sweep = RangeCover.bySweep(lists);
        System.out.println("thousand heap " + heap.low() + ".." + heap.high()
                + " width " + heap.width() + " pops " + heap.pops() + " pushes " + heap.pushes()
                + " sweep width " + sweep.width() + " same width " + (heap.width() == sweep.width()));
    }
}
