package atlas.intervals;

import java.util.Arrays;

/**
 * Prints what {@link StabbingPoints}, {@link Q495} and {@link Q3111} answer on the row's cases, so
 * every number the pages quote comes from the run rather than from arithmetic done by hand.
 */
public final class StabbingPointsDemo {

    private StabbingPointsDemo() {
    }

    /** Run the demo. */
    public static void main(String[] args) {
        int[][] lesson = {{1, 4}, {2, 5}, {5, 9}, {7, 10}};
        int[][] touching = {{1, 2}, {2, 3}};
        int[][] apart = {{1, 2}, {5, 6}};
        int[][] nested = {{1, 10}, {2, 3}, {4, 5}};
        System.out.println("points lesson " + StabbingPoints.minPoints(lesson)
                + " touching " + StabbingPoints.minPoints(touching)
                + " apart " + StabbingPoints.minPoints(apart)
                + " nested " + StabbingPoints.minPoints(nested)
                + " none " + StabbingPoints.minPoints(new int[][] {}));
        System.out.println("at lesson " + Arrays.toString(StabbingPoints.pointsUsed(lesson))
                + " touching " + Arrays.toString(StabbingPoints.pointsUsed(touching))
                + " nested " + Arrays.toString(StabbingPoints.pointsUsed(nested)));
        System.out.println("kept lesson " + StabbingPoints.maxNonOverlapping(lesson)
                + " touching " + StabbingPoints.maxNonOverlapping(touching)
                + " nested " + StabbingPoints.maxNonOverlapping(nested));
        System.out.println("q495 " + Q495.findPoisonedDuration(new int[] {1, 4}, 2)
                + " then " + Q495.findPoisonedDuration(new int[] {1, 2}, 2)
                + " then " + Q495.findPoisonedDuration(new int[] {1, 2, 3, 4, 5}, 5));
        System.out.println("q3111 " + Q3111.minRectanglesToCoverPoints(new int[][] {{2, 1}, {1, 0}, {1, 4}, {1, 8}, {3, 5}, {4, 6}}, 1)
                + " then " + Q3111.minRectanglesToCoverPoints(new int[][] {{0, 0}, {1, 1}, {2, 2}, {3, 3}, {4, 4}, {5, 5}, {6, 6}}, 2)
                + " then " + Q3111.minRectanglesToCoverPoints(new int[][] {{2, 3}, {1, 2}}, 0));
    }
}
