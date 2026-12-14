package atlas.rotatelist;

/**
 * Problem 2946. Every row is shifted cyclically by k, left on even rows and right on odd ones, so
 * the length of the row decides where each value lands, which is the row's length calculation.
 */
public final class Similarity2946 {
    public boolean areSimilar(int[][] mat, int k) {
        for (int row = 0; row < mat.length; row++) {
            int n = mat[row].length;
            int shift = k % n;
            if (shift == 0) {
                continue;
            }
            for (int j = 0; j < n; j++) {
                int from = row % 2 == 0 ? (j + shift) % n : (j - shift + n) % n;
                if (mat[row][j] != mat[row][from]) {
                    return false;
                }
            }
        }
        return true;
    }
}
