package atlas.graphs;

import java.util.Arrays;

/** Prints the row's lesson and both practice problems. */
public final class MultiSourceBfsDemo {
    private MultiSourceBfsDemo() {
    }

    /** Runs the lesson and the official examples of 994 and 542. */
    public static void main(String[] args) {
        int[][] lesson = {{2, 1, 1}, {1, 1, 0}, {0, 1, 1}};
        System.out.println("rows: " + lesson.length);
        System.out.println("columns: " + lesson[0].length);
        System.out.println("sources: " + MultiSourceBfs.countSources(lesson, 2));
        System.out.println("minutes: " + MultiSourceBfs.minutesToRot(copy(lesson)));

        int[][] first = {{2, 1, 1}, {1, 1, 0}, {0, 1, 1}};
        int[][] second = {{2, 1, 1}, {0, 1, 1}, {1, 0, 1}};
        System.out.println("q994 first: " + Q994.orangesRotting(first));
        System.out.println("q994 second: " + Q994.orangesRotting(second));

        int[][] zeros = {{0, 0, 0}, {0, 1, 0}, {0, 0, 0}};
        int[][] corner = {{0, 0, 0}, {0, 1, 0}, {1, 1, 1}};
        System.out.println("q542 first: " + Arrays.deepToString(Q542.updateMatrix(zeros)));
        System.out.println("q542 second: " + Arrays.deepToString(Q542.updateMatrix(corner)));
    }

    private static int[][] copy(int[][] grid) {
        int[][] copy = new int[grid.length][];
        for (int row = 0; row < grid.length; row++) {
            copy[row] = grid[row].clone();
        }
        return copy;
    }
}
