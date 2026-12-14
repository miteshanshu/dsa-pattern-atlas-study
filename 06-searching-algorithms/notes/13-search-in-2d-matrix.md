# Search the order the matrix actually promises

[Searching Algorithms](../README.md) | [Repository](../../README.md)

![Diagram: Search the order the matrix actually promises](../diagrams/13-search-in-2d-matrix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Read the order promise first"]
 B["Whole row-major sequence sorted\nFlattened binary search\nHalve virtual offsets"]
 C["Only rows and columns sorted\nStaircase search\nRemove one active side"]
 D["Only one axis sorted\nBinary search each row or column"]
 E["No order promise\nFull scan baseline"]
 A ~~~ B
 B ~~~ C
 C ~~~ D
 D ~~~ E
```

</details>

For `[[2,5,9],[4,8,13],[7,11,16]]`, I can move right or down without seeing a smaller value. That does not make its reading order sorted. The first row ends at 9 and the next begins at 4. A binary search over one flattened index range needs a stronger promise than sorted rows and columns.

The source maps this row to Flattened Binary Search and Staircase Search. Both find membership, but they discard different candidate sets. This lesson derives those decisions, shows the exact probes and separates query cost from the cost of checking the input. The earlier [Arrays lesson](../../04-arrays/notes/29-search-in-matrix.md) and its implementations remain independent and unchanged. This later source occurrence is not complete merely because that earlier lesson exists.

## Read the promise before choosing the loop

A row-major rectangle has nondecreasing rows and each next row begins at or above the previous row's end. Its virtual sequence is sorted. A row-and-column rectangle only promises order along each axis. The row ranges may overlap. Every row-major rectangle is row-and-column ordered, but the converse fails. Equality at a row boundary is valid for our generic binary query, even though official 74 gives a strictly greater boundary.

Read [binary search](02-binary-search.md), [iterative interval updates](03-iterative-binary-search.md), [matrix traversal](../../04-arrays/notes/26-matrix-traversal.md) and the [complexity chapter](../../02-time-and-space-complexity/README.md). Here m means rows and n means columns. A candidate is a cell not yet proved unequal. A query must not mutate cells or row references. If another thread changes values while I search, the proof no longer describes one stable matrix.

A useful result contract is one matching coordinate, or `Position(-1,-1)` if absent. Neither optimized search promises the first duplicate. The scan baseline happens to return the first row-major occurrence. Do not test all methods for the same duplicate coordinate when that is not their contract.

## Start with a scan, then remove justified work

A scan checks every cell until it finds equality. It works on arbitrary rectangular values. Worst-case work is mn reads, and the query uses constant state. It is a useful independent oracle because it makes no sorting assumption.

If only rows are sorted, binary search every row. This takes O(m log(n+1)) reads. If only columns are sorted, search every column in O(n log(m+1)) reads. These are also meaningful alternatives on a very wide or tall matrix. Row/column monotonicity does not make the staircase method the fastest choice for every aspect ratio.

## Flattened Binary Search removes half an ordered virtual range

Do not allocate a flat array. Virtual offset k maps to `(k/n,k%n)`. Keep `[low,high)` over the mn offsets. Initially it contains every cell. Probe `middle=low+(high-low)/2`. A too-small value proves all offsets through middle are too small. Set low to middle+1. A too-large value proves all offsets from middle onward are too large. Set high to middle. Equality returns that cell. Each mismatch strictly shrinks the interval.

For `[[2,5,9],[12,14,18],[23,28,31]]`, target 18 probes offset 4, value 14; offset 7, value 28; offset 6, value 23; then offset 5, value 18. The active intervals before those probes are `[0,9)`, `[5,9)`, `[5,7)` and `[5,6)`. The result is `(1,2)`. The [dedicated pattern](../../patterns/searching-matrix-flat-interval.md) explains why the division is safe, including empty width and long offset products.

## Staircase Search removes one complete active row or column

For rows and columns in nondecreasing order, begin at top right. At active corner `(r,c)`, the candidates are rows r through m-1 and columns 0 through c. If the corner exceeds target, every active cell below it in that column is at least as large. Remove column c. If the corner is smaller, every active cell to its left in that row is at most as small. Remove row r. Equality returns before either elimination.

For the overlapping-range matrix in the introduction, target 11 probes `(0,2)=9`, `(1,2)=13`, `(1,1)=8`, then `(2,1)=11`. That is down, left, down. The measure `(m-r)+(c+1)` falls by one on each mismatch. At most m+n-1 cells are read for nonempty input. Empty dimensions return absent without reading a cell. The [dedicated pattern](../../patterns/searching-matrix-corner-candidates.md) includes the candidate-rectangle proof and a different counting boundary.

## A view is not a checked immutable snapshot

Our [library](../src/main/java/atlas/searching/MatrixOrderSearch.java) exposes two ways to supply data. `view(int[][])` checks rectangular shape once in O(m) time, then borrows the original array. Its later query calls do not rescan shapes. The caller must keep the values and every row reference stable. This avoids silently charging O(m) shape work to every logarithmic query.

`checkedSnapshot(values,order)` copies every row and checks the chosen nondecreasing order. It costs O(m+mn) time and space because even zero-width input still has m row references. It returns a private immutable copy through the read-only interface. Later mutation or replacement of the original rows cannot change it. The copy is not an atomic snapshot of concurrently changing input; the caller must also keep input stable while copying.

`Matrix` can also represent synthetic data with huge dimensions. Its row/column counts must be stable nonnegative ints, and an in-range get must return a stable value in O(1). Query complexity is expressed in those reads. Slow remote reads or changing dimensions would be a different model. The query checks dimensions, not the entire ordering promise.

## Compiled implementation

The exact library file is embedded below, not a second simplified version. Plain queries retain constant auxiliary state. Trace methods retain every probe and therefore use more memory.

```java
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
```

The [demo](../src/main/java/atlas/searching/MatrixOrderSearchDemo.java) prints both successful coordinates and the actual four probes of each example above. From the repository root, run `mvn -pl 06-searching-algorithms test`, then `java -cp 06-searching-algorithms/target/classes atlas.searching.MatrixOrderSearchDemo`. The full repository command is `mvn clean verify`.

## Count passes, products and retained traces

With an already supplied Matrix, flattened membership uses O(log(mn+1)) reads and O(1) auxiliary state. Staircase uses O(m+n) reads and O(1) state. A match at the first probe takes one cell read. Constructing a borrowed Java-array view first adds O(m) shape work. Constructing a checked snapshot first adds O(m+mn) work and owned storage. Reusing either object amortizes only work already done; it does not make later caller mutation safe.

A FlatTrace stores O(log(mn+1)) probe records. A CornerTrace stores O(m+n) records. Do not claim constant trace space because the underlying search needs constant state. Virtual offset arithmetic uses `(long)rows*columns`, with the cast before multiplication. The largest possible product of two nonnegative int dimensions fits in long. Midpoints and counts also use long where needed. Comparisons use `<` and `>` directly, not subtraction that can overflow on signed extremes.

## Failure cases are part of recognition

`[[1,4,7],[2,5,8]]` is row/column ordered. Flattening and searching for 4 probes values 2,8,5 and wrongly returns absent because its precondition is false. `[[10,20],[1,2]]` has sorted rows but not columns. Top-right staircase can miss 1. A scan works in both; per-row binary works in the second. Top left cannot choose between right and down for a larger target. One comparison does not justify deleting both a row and a column.

Null outer arrays or rows are rejected by view. Ragged rows are rejected before any query. Empty outer arrays and zero-width rectangles are supported by the generic API, unlike the nonempty official inputs. Shared row references are allowed when the order promise holds. Borrowing does not break those aliases or copy them. A checked snapshot copies each row into separate private storage.

## Practice and checks before moving on

[Practice](../../problem-sets/searching-matrix-contract-practice.md) separates Easy 1351 from Medium 74 and 240, with increasing hints and [original exact standalone solutions](../../solutions/searching-matrix-74-240-1351.md). 1351 changes both axes to non-increasing order and asks for a count. That needs its own accumulation proof. It is not a membership loop with a counter added at equality. No closely matching Hard is added just to fill a difficulty heading.

Two clean Java 17 repository builds passed 1199 tests in 128 suites. Seven new JUnit methods include exhaustive small monotone rectangles with duplicates, full-int random data, wrong-promise counterexamples, immutable trace/snapshot checks, read bounds and synthetic maximum dimensions without huge allocations. Each exact standalone source independently passed 60010 oracle cases. These are local results, not online acceptance or a personal solve claim.

For revision, derive the candidate set before writing an update. Explain why flattened search needs row boundaries, why the corner removes only one direction, why shape validation can dominate a tiny query, and why a single sorted row favors binary search. Interview checks: what changes for jagged rows; must the first duplicate be returned; can input mutate; which costs belong to preparation; and can mn overflow int? The [worked traces](../../worked-examples/searching-matrix-probe-ledger.md) and [comparison](../../comparisons/searching-matrix-query-and-preparation.md) answer these without relying on the implementation alone.
