package atlas.mergetwo;

/** Practice 2326: write the chain's values into an m by n matrix in clockwise spiral order. */
public final class SpiralMatrix2326 {
    private SpiralMatrix2326() {
    }

    public static int[][] spiral(int rows, int columns, int[] values) {
        int[][] matrix = new int[rows][columns];
        for (int[] row : matrix) {
            java.util.Arrays.fill(row, -1);
        }
        int top = 0;
        int bottom = rows - 1;
        int left = 0;
        int right = columns - 1;
        int at = 0;
        while (top <= bottom && left <= right && at < values.length) {
            for (int column = left; column <= right && at < values.length; column++) {
                matrix[top][column] = values[at++];
            }
            top++;
            for (int row = top; row <= bottom && at < values.length; row++) {
                matrix[row][right] = values[at++];
            }
            right--;
            for (int column = right; column >= left && at < values.length; column--) {
                matrix[bottom][column] = values[at++];
            }
            bottom--;
            for (int row = bottom; row >= top && at < values.length; row--) {
                matrix[row][left] = values[at++];
            }
            left++;
        }
        return matrix;
    }

    public static int[][] spiral(int rows, int columns, MgNode head) {
        return spiral(rows, columns, MgNodeArray.values(head));
    }

    public static String text(int[][] matrix) {
        StringBuilder out = new StringBuilder("[");
        for (int i = 0; i < matrix.length; i++) {
            if (i > 0) {
                out.append(", ");
            }
            out.append(java.util.Arrays.toString(matrix[i]));
        }
        return out.append("]").toString();
    }
}
