package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Read-only membership queries. Order and stability are explicit caller promises. */
public final class MatrixOrderSearch {
    private MatrixOrderSearch() { }
    /** Dimensions are stable, nonnegative int values; each in-range read is O(1). */
    public interface Matrix {
        int rows();
        int columns();
        int get(int row, int column);
    }
    public record Position(int row, int column) { }
    public static final Position ABSENT = new Position(-1, -1);
    public record FlatProbe(long low, long high, long middle,
                            int row, int column, int value) { }
    public record CornerProbe(int row, int column, int value) { }
    public record FlatTrace(Position position, List<FlatProbe> probes) {
        public FlatTrace { probes = List.copyOf(probes); }
    }
    public record CornerTrace(Position position, List<CornerProbe> probes) {
        public CornerTrace { probes = List.copyOf(probes); }
    }
    public enum Order { ROW_MAJOR, ROW_AND_COLUMN }
    private record Shape(int rows, int columns) { }

    /** O(rows) shape check, O(1) storage. Shares the caller's rows, does not check order. */
    public static Matrix view(int[][] values) {
        Objects.requireNonNull(values, "matrix");
        int columns = values.length == 0 ? 0
                : Objects.requireNonNull(values[0], "row").length;
        for (int[] row : values) {
            Objects.requireNonNull(row, "row");
            if (row.length != columns)
                throw new IllegalArgumentException("rectangular matrix required");
        }
        final int width = columns;
        return new Matrix() {
            public int rows() { return values.length; }
            public int columns() { return width; }
            public int get(int row, int column) { return values[row][column]; }
        };
    }

    /** Defensive rectangular copy and full order check: O(m + mn) time/space. */
    public static Matrix checkedSnapshot(int[][] values, Order order) {
        Objects.requireNonNull(order, "order");
        Matrix original = view(values);
        int[][] copy = new int[original.rows()][];
        for (int r = 0; r < copy.length; r++) copy[r] = values[r].clone();
        Matrix result = view(copy);
        Shape shape = shape(result);
        for (int r = 0; r < shape.rows; r++) {
            for (int c = 0; c < shape.columns; c++) {
                int value = result.get(r, c);
                if (c > 0 && result.get(r, c - 1) > value)
                    throw new IllegalArgumentException("row order violated");
                if (r > 0 && order == Order.ROW_AND_COLUMN
                        && result.get(r - 1, c) > value)
                    throw new IllegalArgumentException("column order violated");
                if (r > 0 && c == 0 && order == Order.ROW_MAJOR
                        && result.get(r - 1, shape.columns - 1) > value)
                    throw new IllegalArgumentException("row boundary violated");
            }
        }
        return result;
    }

    /** No order required. O(mn) reads; first row-major occurrence if present. */
    public static Position scan(Matrix matrix, int target) {
        Shape s = shape(matrix);
        for (int r = 0; r < s.rows; r++)
            for (int c = 0; c < s.columns; c++)
                if (matrix.get(r, c) == target) return new Position(r, c);
        return ABSENT;
    }
    /** Nondecreasing ROW-MAJOR order, not merely sorted rows/columns. O(log(mn+1)). */
    public static Position flattened(Matrix matrix, int target) {
        return flattened(matrix, target, null);
    }
    /** Same probes as flattened, with O(log(mn+1)) retained trace storage. */
    public static FlatTrace traceFlattened(Matrix matrix, int target) {
        List<FlatProbe> probes = new ArrayList<>();
        Position result = flattened(matrix, target, probes);
        return new FlatTrace(result, probes);
    }
    private static Position flattened(Matrix matrix, int target, List<FlatProbe> probes) {
        Shape s = shape(matrix);
        long low = 0, high = (long) s.rows * s.columns;
        while (low < high) {
            long middle = low + (high - low) / 2;
            int row = (int) (middle / s.columns);
            int column = (int) (middle % s.columns);
            int value = matrix.get(row, column);
            if (probes != null)
                probes.add(new FlatProbe(low, high, middle, row, column, value));
            if (value == target) return new Position(row, column);
            if (value < target) low = middle + 1;
            else high = middle;
        }
        return ABSENT;
    }

    /** Nondecreasing rows AND columns. At most m+n-1 reads for nonempty input. */
    public static Position staircase(Matrix matrix, int target) {
        return staircase(matrix, target, null);
    }
    /** Same probes as staircase, with O(m+n) retained trace storage. */
    public static CornerTrace traceStaircase(Matrix matrix, int target) {
        List<CornerProbe> probes = new ArrayList<>();
        Position result = staircase(matrix, target, probes);
        return new CornerTrace(result, probes);
    }
    private static Position staircase(Matrix matrix, int target, List<CornerProbe> probes) {
        Shape s = shape(matrix);
        if (s.rows == 0 || s.columns == 0) return ABSENT;
        int row = 0, column = s.columns - 1;
        while (row < s.rows && column >= 0) {
            int value = matrix.get(row, column);
            if (probes != null) probes.add(new CornerProbe(row, column, value));
            if (value == target) return new Position(row, column);
            if (value > target) column--;
            else row++;
        }
        return ABSENT;
    }

    /** Only rows need be nondecreasing. O(m log(n+1)) reads, constant extra state. */
    public static Position eachRow(Matrix matrix, int target) {
        Shape s = shape(matrix);
        if (s.columns == 0) return ABSENT;
        for (int row = 0; row < s.rows; row++) {
            int low = 0, high = s.columns;
            while (low < high) {
                int middle = low + (high - low) / 2;
                int value = matrix.get(row, middle);
                if (value == target) return new Position(row, middle);
                if (value < target) low = middle + 1;
                else high = middle;
            }
        }
        return ABSENT;
    }
    /** Only columns need be nondecreasing. O(n log(m+1)) reads, constant extra state. */
    public static Position eachColumn(Matrix matrix, int target) {
        Shape s = shape(matrix);
        if (s.rows == 0) return ABSENT;
        for (int column = 0; column < s.columns; column++) {
            int low = 0, high = s.rows;
            while (low < high) {
                int middle = low + (high - low) / 2;
                int value = matrix.get(middle, column);
                if (value == target) return new Position(middle, column);
                if (value < target) low = middle + 1;
                else high = middle;
            }
        }
        return ABSENT;
    }

    /** Both axes non-INCREASING. O(m+n) reads, long count, no sorting or negation. */
    public static long countNegativesDescending(Matrix matrix) {
        Shape s = shape(matrix);
        if (s.rows == 0 || s.columns == 0) return 0;
        int row = s.rows - 1, column = 0;
        long count = 0;
        while (row >= 0 && column < s.columns) {
            if (matrix.get(row, column) < 0) {
                count += (long) s.columns - column;
                row--;
            } else column++;
        }
        return count;
    }
    private static Shape shape(Matrix matrix) {
        Objects.requireNonNull(matrix, "matrix");
        int rows = matrix.rows(), columns = matrix.columns();
        if (rows < 0 || columns < 0)
            throw new IllegalArgumentException("nonnegative dimensions required");
        return new Shape(rows, columns);
    }
}
