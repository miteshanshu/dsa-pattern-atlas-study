package atlas.greedy;

import java.util.List;
import java.util.Random;

/** Prints the cases the minimum-platforms row's ledger records. */
public final class PlatformsDemo {

    private PlatformsDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[] lessonArrivals = {900, 940, 950, 1100, 1500, 1800};
        int[] lessonDepartures = {910, 1200, 1120, 1130, 1900, 2000};
        Platforms.Run lesson = Platforms.byTwoPointers(lessonArrivals, lessonDepartures);
        System.out.println("lesson platforms " + lesson.platforms() + " steps " + lesson.steps()
                + " event steps " + Platforms.byEvents(lessonArrivals, lessonDepartures).steps()
                + " bucket steps " + Platforms.byBuckets(lessonArrivals, lessonDepartures, 2000).steps());

        int[] tieArrivals = {900, 910};
        int[] tieDepartures = {910, 950};
        System.out.println("a tie platforms " + Platforms.byTwoPointers(tieArrivals, tieDepartures).platforms()
                + " handover " + Platforms.byHandover(tieArrivals, tieDepartures).platforms());

        int[] oneArrival = {1000};
        int[] oneDeparture = {1030};
        System.out.println("one train platforms " + Platforms.byTwoPointers(oneArrival, oneDeparture).platforms());

        int[] crowdArrivals = {1000, 1000, 1000};
        int[] crowdDepartures = {1010, 1010, 1010};
        System.out.println("three at once platforms " + Platforms.byTwoPointers(crowdArrivals, crowdDepartures).platforms());

        System.out.println("no trains platforms " + Platforms.byTwoPointers(new int[] {}, new int[] {}).platforms());

        Random random = new Random(2106);
        int[] manyArrivals = new int[1000];
        int[] manyDepartures = new int[1000];
        for (int i = 0; i < manyArrivals.length; i++) {
            manyArrivals[i] = random.nextInt(1000);
            manyDepartures[i] = manyArrivals[i] + 1 + random.nextInt(60);
        }
        Platforms.Run thousand = Platforms.byTwoPointers(manyArrivals, manyDepartures);
        Platforms.Run thousandEvents = Platforms.byEvents(manyArrivals, manyDepartures);
        Platforms.Run thousandBuckets = Platforms.byBuckets(manyArrivals, manyDepartures, 1060);
        System.out.println("thousand trains platforms " + thousand.platforms() + " steps " + thousand.steps()
                + " event steps " + thousandEvents.steps() + " bucket steps " + thousandBuckets.steps()
                + " search " + Platforms.brute(manyArrivals, manyDepartures)
                + " same " + (thousand.platforms() == thousandEvents.platforms()
                        && thousand.platforms() == thousandBuckets.platforms()));

        System.out.println("1943 first " + Q1943.splitPainting(new int[][] {{1, 4, 5}, {4, 7, 7}, {1, 7, 9}}));
        System.out.println("1943 second " + Q1943.splitPainting(new int[][] {{1, 7, 9}, {6, 8, 15}, {8, 10, 7}}));
        System.out.println("1943 third " + Q1943.splitPainting(new int[][] {{1, 4, 5}, {1, 4, 7}, {4, 7, 1}, {4, 7, 11}}));

        System.out.println("2251 first " + java.util.Arrays.toString(
                Q2251.fullBloomFlowers(new int[][] {{1, 6}, {3, 7}, {9, 12}, {4, 13}}, new int[] {2, 3, 7, 11})));
        System.out.println("2251 second " + java.util.Arrays.toString(
                Q2251.fullBloomFlowers(new int[][] {{1, 10}, {3, 3}}, new int[] {3, 3, 2})));

        List<List<Long>> empty = Q1943.splitPainting(new int[][] {});
        System.out.println("1943 no segments " + empty);
    }
}
