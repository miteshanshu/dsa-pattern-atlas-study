class Solution {
    public int[][] imageSmoother(int[][] img) {
        int rows = img.length;
        int columns = img[0].length;
        int[][] out = new int[rows][columns];
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                int sum = 0;
                int count = 0;
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        int r = row + dr;
                        int c = column + dc;
                        if (r < 0 || r >= rows || c < 0 || c >= columns) {
                            continue;
                        }
                        sum += img[r][c];
                        count++;
                    }
                }
                out[row][column] = sum / count;
            }
        }
        return out;
    }
}
