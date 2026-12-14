package atlas.athp;

import java.util.Arrays;
import java.util.Random;

/** Runs the room readings and prints what each counted. */
public final class RoomPlannerDemo {

    private RoomPlannerDemo() {
    }

    public static void main(String[] args) {
        show("three overlapping", new int[][] {{0, 30}, {5, 10}, {15, 20}});
        show("two apart", new int[][] {{7, 10}, {2, 4}});
        show("all at once", new int[][] {{1, 5}, {1, 5}, {1, 5}});
        show("touching ends", new int[][] {{1, 2}, {2, 3}});
        show("nested", new int[][] {{1, 10}, {2, 3}, {4, 5}});
        thousand();
        int[][] first = {{1, 4}, {2, 4}, {3, 6}, {4, 4}};
        System.out.println("1851 first " + Arrays.toString(Q1851.minInterval(first, new int[] {2, 3, 4, 5})));
        int[][] second = {{2, 3}, {2, 5}, {1, 8}, {20, 25}};
        System.out.println("1851 second " + Arrays.toString(Q1851.minInterval(second, new int[] {2, 19, 5, 22})));
        int[][] trips = {{2, 1, 5}, {3, 3, 7}};
        System.out.println("1094 first " + Q1094.carPooling(trips, 4));
        System.out.println("1094 second " + Q1094.carPooling(trips, 5));
    }

    private static void show(String name, int[][] meetings) {
        RoomPlanner.Run heap = RoomPlanner.byHeap(meetings);
        RoomPlanner.Run sweep = RoomPlanner.bySweep(meetings);
        System.out.println(name + " rooms " + heap.rooms()
                + " pushes " + heap.pushes() + " pops " + heap.pops()
                + " sweep rooms " + sweep.rooms() + " moves " + sweep.moves()
                + " same " + (heap.rooms() == sweep.rooms()));
    }

    private static void thousand() {
        Random random = new Random(2021);
        int n = 1000;
        int[][] meetings = new int[n][2];
        for (int i = 0; i < n; i++) {
            int start = random.nextInt(1000);
            meetings[i] = new int[] {start, start + 1 + random.nextInt(20)};
        }
        RoomPlanner.Run heap = RoomPlanner.byHeap(meetings);
        RoomPlanner.Run sweep = RoomPlanner.bySweep(meetings);
        System.out.println("thousand rooms " + heap.rooms()
                + " pushes " + heap.pushes() + " pops " + heap.pops()
                + " sweep rooms " + sweep.rooms() + " moves " + sweep.moves()
                + " same " + (heap.rooms() == sweep.rooms()));
    }
}
