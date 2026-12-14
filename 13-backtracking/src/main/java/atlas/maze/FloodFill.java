package atlas.maze;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Flood Fill (LeetCode 733): repaint the region of equal pixels that contains the start pixel. The
 * walk marks each pixel when it enters it and never clears the mark, because a pixel belongs to one
 * region and the question is which pixels the region holds, not which paths it allows.
 */
public final class FloodFill {
    private static final int[][] STEPS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    private FloodFill() { }

    public static int[][] fill(int[][] image, int startRow, int startColumn, int color) {
        if (image == null || image.length == 0 || image[0].length == 0) {
            throw new IllegalArgumentException("image must not be empty");
        }
        for (int[] row : image) {
            if (row == null || row.length != image[0].length) {
                throw new IllegalArgumentException("every row must be the same length");
            }
        }
        if (startRow < 0 || startRow >= image.length || startColumn < 0 || startColumn >= image[0].length) {
            throw new IllegalArgumentException("start must be inside the image");
        }
        int start = image[startRow][startColumn];
        boolean[][] visited = new boolean[image.length][image[0].length];
        walk(image, startRow, startColumn, start, color, visited);
        return image;
    }

    private static void walk(int[][] image, int row, int column, int start, int color, boolean[][] visited) {
        if (row < 0 || row >= image.length || column < 0 || column >= image[0].length) {
            return;
        }
        if (visited[row][column] || image[row][column] != start) {
            return;
        }
        visited[row][column] = true;
        image[row][column] = color;
        for (int[] step : STEPS) {
            walk(image, row + step[0], column + step[1], start, color, visited);
        }
    }

    /** The same region found with a queue instead of the recursion, used as a reference. */
    public static int[][] byQueue(int[][] image, int startRow, int startColumn, int color) {
        int[][] out = new int[image.length][image[0].length];
        for (int row = 0; row < image.length; row++) {
            out[row] = image[row].clone();
        }
        int start = image[startRow][startColumn];
        boolean[][] seen = new boolean[image.length][image[0].length];
        Deque<int[]> open = new ArrayDeque<>();
        open.add(new int[] {startRow, startColumn});
        seen[startRow][startColumn] = true;
        out[startRow][startColumn] = color;
        while (!open.isEmpty()) {
            int[] pixel = open.poll();
            for (int[] step : STEPS) {
                int row = pixel[0] + step[0];
                int column = pixel[1] + step[1];
                if (row < 0 || row >= image.length || column < 0 || column >= image[0].length) {
                    continue;
                }
                if (seen[row][column] || image[row][column] != start) {
                    continue;
                }
                seen[row][column] = true;
                out[row][column] = color;
                open.add(new int[] {row, column});
            }
        }
        return out;
    }
}
