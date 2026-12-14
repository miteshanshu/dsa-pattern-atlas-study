class Solution {
    private static final int[][] STEPS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        walk(image, sr, sc, image[sr][sc], color);
        return image;
    }

    private void walk(int[][] image, int row, int column, int start, int color) {
        if (row < 0 || row >= image.length || column < 0 || column >= image[0].length) {
            return;
        }
        if (image[row][column] != start) {
            return;
        }
        image[row][column] = color;
        for (int[] step : STEPS) {
            walk(image, row + step[0], column + step[1], start, color);
        }
    }
}
