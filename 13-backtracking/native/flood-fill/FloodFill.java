/**
 * Flood Fill (LeetCode 733), standalone: copy the image, mark each pixel of the start region in a
 * visited matrix and repaint it. The mark is set on entry and never cleared, so a pixel is painted
 * once and the copy leaves the caller's image alone.
 */
public final class FloodFill {
    private static final int[][] STEPS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    private FloodFill() { }

    public static int[][] fill(int[][] image, int startRow, int startColumn, int color) {
        int[][] out = new int[image.length][image[0].length];
        for (int row = 0; row < image.length; row++) {
            out[row] = image[row].clone();
        }
        int start = image[startRow][startColumn];
        walk(image, out, startRow, startColumn, start, color, new boolean[image.length][image[0].length]);
        return out;
    }

    private static void walk(int[][] image, int[][] out, int row, int column, int start, int color, boolean[][] visited) {
        if (row < 0 || row >= image.length || column < 0 || column >= image[0].length) {
            return;
        }
        if (visited[row][column] || image[row][column] != start) {
            return;
        }
        visited[row][column] = true;
        out[row][column] = color;
        for (int[] step : STEPS) {
            walk(image, out, row + step[0], column + step[1], start, color, visited);
        }
    }

    public static void main(String[] args) {
        int[][] image = {{1, 1, 1}, {1, 1, 0}, {1, 0, 1}};
        int[][] painted = fill(image, 1, 1, 2);
        for (int[] row : painted) {
            System.out.println(java.util.Arrays.toString(row));
        }
    }
}
