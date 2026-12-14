package atlas.previoussmaller;

import java.util.Arrays;

/** The references: plain loops that share no code with any of the compiled routes. */
public final class PsOracle {
    private PsOracle() {
    }

    public static int[] previousSmaller(int[] a) {
        int[] answers = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            answers[i] = -1;
            for (int j = i - 1; j >= 0; j--) {
                if (a[j] < a[i]) {
                    answers[i] = j;
                    break;
                }
            }
        }
        return answers;
    }

    /** Every rectangle of the matrix, checked cell by cell with a prefix sum, which is the statement read literally. */
    public static int numSubmat(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;
        int[][] sums = new int[rows + 1][cols + 1];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sums[i + 1][j + 1] = mat[i][j] + sums[i][j + 1] + sums[i + 1][j] - sums[i][j];
            }
        }
        int total = 0;
        for (int top = 0; top < rows; top++) {
            for (int bottom = top; bottom < rows; bottom++) {
                for (int left = 0; left < cols; left++) {
                    for (int right = left; right < cols; right++) {
                        int cells = (bottom - top + 1) * (right - left + 1);
                        int ones = sums[bottom + 1][right + 1] - sums[top][right + 1] - sums[bottom + 1][left] + sums[top][left];
                        if (ones == cells) {
                            total++;
                        }
                    }
                }
            }
        }
        return total;
    }

    /** Every band of rows, its columns that are all ones, and the best area that band can give. */
    public static int largestSubmatrix(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int best = 0;
        for (int top = 0; top < rows; top++) {
            int[] allOnes = new int[cols];
            Arrays.fill(allOnes, 1);
            for (int bottom = top; bottom < rows; bottom++) {
                int ones = 0;
                for (int j = 0; j < cols; j++) {
                    allOnes[j] &= matrix[bottom][j];
                    ones += allOnes[j];
                }
                best = Math.max(best, ones * (bottom - top + 1));
            }
        }
        return best;
    }
}
