package atlas.wordgrid;

/**
 * Image Smoother (LeetCode 661): replace every pixel by the floor of the average of the pixels in its
 * three by three neighbourhood that lie inside the image. The walk reads a neighbourhood and keeps no
 * mark, because every cell is answered once and nothing has to be refused.
 */
public final class ImageSmoother {
    private ImageSmoother() { }

    public static int[][] imageSmoother(int[][] img) {
        if (img == null || img.length == 0 || img[0].length == 0) {
            throw new IllegalArgumentException("image must not be empty");
        }
        for (int[] row : img) {
            if (row == null || row.length != img[0].length) {
                throw new IllegalArgumentException("every row must be the same length");
            }
        }
        int[][] out = new int[img.length][img[0].length];
        for (int row = 0; row < img.length; row++) {
            for (int column = 0; column < img[row].length; column++) {
                int sum = 0;
                int count = 0;
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        int r = row + dr;
                        int c = column + dc;
                        if (r < 0 || r >= img.length || c < 0 || c >= img[0].length) {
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
