package atlas.hashing.nativeadapters;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class SubmatrixTarget1074 {
    public int numSubmatrixSumTarget(int[][] matrix, int target) {
        Objects.requireNonNull(matrix, "matrix");
        if (matrix.length == 0) throw new IllegalArgumentException("nonempty matrix required");
        Objects.requireNonNull(matrix[0], "row");
        int columns = matrix[0].length;
        if (columns == 0) throw new IllegalArgumentException("nonempty rows required");
        for (int[] row : matrix) {
            Objects.requireNonNull(row, "row");
            if (row.length != columns) throw new IllegalArgumentException("rectangular matrix required");
        }
        // Official bounds keep every strip sum and total rectangle count in range.
        if (matrix.length > 100 || columns > 100) {
            throw new IllegalArgumentException("at most 100 rows and columns");
        }
        for (int[] row : matrix) for (int value : row) {
            if (value < -1000 || value > 1000) {
                throw new IllegalArgumentException("values must be within -1000..1000");
            }
        }
        long count = 0;
        for (int top = 0; top < matrix.length; top++) {
            long[] strip = new long[columns];
            for (int bottom = top; bottom < matrix.length; bottom++) {
                for (int column = 0; column < columns; column++) {
                    strip[column] += matrix[bottom][column];
                }
                Map<Long, Long> earlier = new HashMap<>();
                earlier.put(0L, 1L);
                long prefix = 0;
                for (long value : strip) {
                    prefix += value;
                    count += earlier.getOrDefault(prefix - target, 0L);
                    earlier.put(prefix, earlier.getOrDefault(prefix, 0L) + 1);
                }
            }
        }
        return Math.toIntExact(count);
    }
}
