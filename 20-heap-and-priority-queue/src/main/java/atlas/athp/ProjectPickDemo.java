package atlas.athp;

import java.util.Random;

/** Runs the project readings and prints what each counted. */
public final class ProjectPickDemo {

    private ProjectPickDemo() {
    }

    public static void main(String[] args) {
        show("two rounds", 2, 0, new int[] {1, 2, 3}, new int[] {0, 1, 1});
        show("three rounds", 3, 0, new int[] {1, 2, 3}, new int[] {0, 1, 2});
        show("nothing affordable", 1, 0, new int[] {1, 2, 3}, new int[] {1, 1, 2});
        show("one to start", 2, 1, new int[] {1, 2, 3}, new int[] {1, 1, 2});
        show("one round only", 1, 0, new int[] {5, 4, 3}, new int[] {0, 0, 0});
        thousand();
        int[] speed = {2, 10, 3, 1, 5, 8};
        int[] efficiency = {5, 4, 3, 9, 7, 2};
        System.out.println("1383 first " + Q1383.maxPerformance(6, speed, efficiency, 2));
        System.out.println("1383 second " + Q1383.maxPerformance(6, speed, efficiency, 3));
        System.out.println("1383 third " + Q1383.maxPerformance(6, speed, efficiency, 4));
        System.out.println("2402 first " + Q2402.mostBooked(2, new int[][] {{0, 10}, {1, 5}, {2, 7}, {3, 4}}));
        System.out.println("2402 second " + Q2402.mostBooked(3, new int[][] {{1, 20}, {2, 10}, {3, 5}, {4, 9}, {6, 8}}));
    }

    private static void show(String name, int k, int capital, int[] profits, int[] required) {
        ProjectPick.Run heap = ProjectPick.bySortAndHeap(k, capital, profits, required);
        ProjectPick.Run scan = ProjectPick.byScan(k, capital, profits, required);
        System.out.println(name + " heap capital " + heap.capital()
                + " rounds " + heap.rounds() + " pushes " + heap.pushes() + " pops " + heap.pops()
                + " scan capital " + scan.capital() + " scans " + scan.scans()
                + " same " + (heap.capital() == scan.capital()));
    }

    private static void thousand() {
        Random random = new Random(2020);
        int n = 1000;
        int[] profits = new int[n];
        int[] required = new int[n];
        for (int i = 0; i < n; i++) {
            profits[i] = 1 + random.nextInt(50);
            required[i] = random.nextInt(500);
        }
        ProjectPick.Run heap = ProjectPick.bySortAndHeap(200, 0, profits, required);
        ProjectPick.Run scan = ProjectPick.byScan(200, 0, profits, required);
        System.out.println("thousand heap capital " + heap.capital()
                + " rounds " + heap.rounds() + " pushes " + heap.pushes() + " pops " + heap.pops()
                + " scan capital " + scan.capital() + " scans " + scan.scans()
                + " same " + (heap.capital() == scan.capital()));
    }
}
