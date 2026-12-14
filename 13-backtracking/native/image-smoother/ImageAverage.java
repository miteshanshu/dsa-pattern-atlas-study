/**
 * Image Smoother (LeetCode 661), standalone: the floor of the average of the pixels in the three by
 * three neighbourhood of each cell, counting only the neighbours inside the image.
 */
public final class ImageAverage {
    private ImageAverage() { }

    public static int[][] smooth(int[][] img) {
        int[][] out = new int[img.length][img[0].length];
        for (int row = 0; row < img.length; row++) {
            for (int column = 0; column < img[row].length; column++) {
                int sum = 0;
                int count = 0;
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        int r = row + dr;
                        int c = column + dc;
                        if (r < 0 || r >= img.length || c < 0 || c >= img[0].length) continue;
                        sum += img[r][c];
                        count++;
                    }
                }
                out[row][column] = sum / count;
            }
        }
        return out;
    }

    public static void main(String[] args) {
        int[][] out = smooth(new int[][] {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}});
        for (int[] row : out) System.out.println(java.util.Arrays.toString(row));
    }
}
