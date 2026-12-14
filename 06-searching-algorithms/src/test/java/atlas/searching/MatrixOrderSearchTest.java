package atlas.searching;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import org.junit.jupiter.api.Test;

class MatrixOrderSearchTest {
    private static boolean present(MatrixOrderSearch.Position p) {
        return !p.equals(MatrixOrderSearch.ABSENT);
    }
    private static void checkPosition(int[][] a, int target, MatrixOrderSearch.Position p) {
        boolean expected = false;
        for (int[] row : a) for (int v : row) if (v == target) expected = true;
        assertEquals(expected, present(p));
        if (present(p)) {
            assertTrue(p.row() >= 0 && p.row() < a.length);
            assertTrue(p.column() >= 0 && p.column() < a[p.row()].length);
            assertEquals(target, a[p.row()][p.column()]);
        }
    }
    private static void check(int[][] a, boolean rowMajor) {
        int[][] before = Arrays.stream(a).map(int[]::clone).toArray(int[][]::new);
        var matrix = MatrixOrderSearch.view(a);
        for (int target = -2; target <= 4; target++) {
            checkPosition(a, target, MatrixOrderSearch.scan(matrix, target));
            checkPosition(a, target, MatrixOrderSearch.staircase(matrix, target));
            checkPosition(a, target, MatrixOrderSearch.eachRow(matrix, target));
            checkPosition(a, target, MatrixOrderSearch.eachColumn(matrix, target));
            var corner = MatrixOrderSearch.traceStaircase(matrix, target);
            checkPosition(a, target, corner.position());
            assertTrue(corner.probes().size() <= (a.length == 0 || a[0].length == 0 ? 0
                    : a.length + a[0].length - 1));
            int row = 0, column = a.length == 0 ? -1 : a[0].length - 1;
            for (var q : corner.probes()) {
                assertEquals(row, q.row()); assertEquals(column, q.column());
                assertEquals(a[row][column], q.value());
                if (q.value() > target) column--;
                else if (q.value() < target) row++;
            }
            if (rowMajor) {
                checkPosition(a, target, MatrixOrderSearch.flattened(matrix, target));
                var flat = MatrixOrderSearch.traceFlattened(matrix, target);
                checkPosition(a, target, flat.position());
                long low = 0, high = (long) a.length * (a.length == 0 ? 0 : a[0].length);
                for (var q : flat.probes()) {
                    assertEquals(low, q.low()); assertEquals(high, q.high());
                    assertEquals(low + (high - low) / 2, q.middle());
                    assertEquals(q.middle(), (long) q.row() * a[0].length + q.column());
                    assertEquals(a[q.row()][q.column()], q.value());
                    if (q.value() < target) low = q.middle() + 1;
                    else if (q.value() > target) high = q.middle();
                }
                long cells = (long) a.length * (a.length == 0 ? 0 : a[0].length);
                int bound = cells == 0 ? 0 : 64 - Long.numberOfLeadingZeros(cells);
                assertTrue(flat.probes().size() <= bound);
            }
        }
        assertTrue(Arrays.deepEquals(before, a));
    }
    private static void enumerate(int[][] a, int offset, boolean rowMajor) {
        int columns = a.length == 0 ? 0 : a[0].length;
        if (offset == a.length * columns) { check(a, rowMajor); return; }
        int r = offset / columns, c = offset % columns;
        int min = -1;
        if (c > 0) min = Math.max(min, a[r][c - 1]);
        if (r > 0) min = Math.max(min, a[r - 1][c]);
        if (rowMajor && c == 0 && r > 0) min = Math.max(min, a[r - 1][columns - 1]);
        for (int v = min; v <= 2; v++) { a[r][c] = v; enumerate(a, offset + 1, rowMajor); }
    }
    @Test void exhaustiveMonotoneRectanglesAndRowMajorDuplicates() {
        for (int rows = 0; rows <= 3; rows++) for (int cols = 0; cols <= 3; cols++) {
            enumerate(new int[rows][cols], 0, false);
            enumerate(new int[rows][cols], 0, true);
        }
    }
    @Test void randomFullIntOrderAndUnchangedAliases() {
        Random random = new Random(6132026);
        for (int trial = 0; trial < 1500; trial++) {
            int rows = 1 + random.nextInt(15), cols = 1 + random.nextInt(17);
            int[] sorted = random.ints(rows * cols).sorted().toArray();
            int[][] a = new int[rows][cols];
            for (int i = 0; i < sorted.length; i++) a[i / cols][i % cols] = sorted[i];
            var view = MatrixOrderSearch.view(a);
            for (int i = 0; i < 15; i++) {
                int target = i % 2 == 0 ? sorted[random.nextInt(sorted.length)] : random.nextInt();
                checkPosition(a, target, MatrixOrderSearch.flattened(view, target));
                checkPosition(a, target, MatrixOrderSearch.staircase(view, target));
                checkPosition(a, target, MatrixOrderSearch.eachRow(view, target));
                checkPosition(a, target, MatrixOrderSearch.eachColumn(view, target));
            }
        }
        int[][] extremes = {{Integer.MIN_VALUE, -1}, {0, Integer.MAX_VALUE}};
        for (int target : new int[] {Integer.MIN_VALUE, -1, 0, 1, Integer.MAX_VALUE}) {
            checkPosition(extremes, target, MatrixOrderSearch.flattened(MatrixOrderSearch.view(extremes), target));
            checkPosition(extremes, target, MatrixOrderSearch.staircase(MatrixOrderSearch.view(extremes), target));
        }
        int[] shared = {1, 2}; int[][] aliases = {shared, shared};
        assertEquals(new MatrixOrderSearch.Position(0, 1), MatrixOrderSearch.staircase(MatrixOrderSearch.view(aliases), 2));
        assertSame(shared, aliases[0]); assertSame(aliases[0], aliases[1]);
        assertArrayEquals(new int[] {1, 2}, shared);
    }
    @Test void checkedSnapshotsSeparateOrderCostAndOwnership() {
        int[][] partial = {{1, 4, 7}, {2, 5, 8}};
        var checked = MatrixOrderSearch.checkedSnapshot(partial, MatrixOrderSearch.Order.ROW_AND_COLUMN);
        assertThrows(IllegalArgumentException.class,
                () -> MatrixOrderSearch.checkedSnapshot(partial, MatrixOrderSearch.Order.ROW_MAJOR));
        partial[0][1] = 999; partial[1] = null;
        assertEquals(4, checked.get(0, 1)); assertEquals(5, checked.get(1, 1));
        assertEquals(new MatrixOrderSearch.Position(0, 1), MatrixOrderSearch.staircase(checked, 4));
        int[][] duplicateBoundary = {{1, 2}, {2, 3}};
        assertTrue(present(MatrixOrderSearch.flattened(MatrixOrderSearch.checkedSnapshot(
                duplicateBoundary, MatrixOrderSearch.Order.ROW_MAJOR), 2)));
        assertThrows(IllegalArgumentException.class, () -> MatrixOrderSearch.checkedSnapshot(
                new int[][] {{2, 1}}, MatrixOrderSearch.Order.ROW_MAJOR));
        assertThrows(IllegalArgumentException.class, () -> MatrixOrderSearch.checkedSnapshot(
                new int[][] {{2}, {1}}, MatrixOrderSearch.Order.ROW_AND_COLUMN));
        assertThrows(NullPointerException.class, () -> MatrixOrderSearch.view(null));
        assertThrows(NullPointerException.class, () -> MatrixOrderSearch.view(new int[][] {null}));
        assertThrows(IllegalArgumentException.class, () -> MatrixOrderSearch.view(new int[][] {{}, {1}}));
        assertThrows(IllegalArgumentException.class, () -> MatrixOrderSearch.view(new int[][] {{1}, {}}));
        assertThrows(NullPointerException.class, () -> MatrixOrderSearch.checkedSnapshot(new int[0][], null));
        assertEquals(MatrixOrderSearch.ABSENT, MatrixOrderSearch.scan(MatrixOrderSearch.view(new int[3][0]), 1));
    }
    private static MatrixOrderSearch.Matrix virtual(int rows, int columns, long boundary) {
        return new MatrixOrderSearch.Matrix() {
            public int rows() { return rows; }
            public int columns() { return columns; }
            public int get(int r, int c) {
                assertTrue(r >= 0 && r < rows && c >= 0 && c < columns);
                return (long) r * columns + c < boundary ? -1 : 1;
            }
        };
    }
    @Test void longOffsetsAtMaxDimensionsWithoutHugeAllocation() {
        int max = Integer.MAX_VALUE;
        long cells = (long) max * max;
        for (long boundary : new long[] {0, 1, max, cells / 2, cells - 1, cells}) {
            var a = virtual(max, max, boundary);
            assertEquals(MatrixOrderSearch.ABSENT, MatrixOrderSearch.flattened(a, 0));
            var trace = MatrixOrderSearch.traceFlattened(a, 0);
            assertTrue(trace.probes().size() <= 62);
            for (var q : trace.probes()) {
                assertTrue(q.low() >= 0 && q.low() <= q.middle() && q.middle() < q.high());
                assertEquals(q.middle(), (long) q.row() * max + q.column());
            }
            assertEquals(boundary > 0, present(MatrixOrderSearch.flattened(a, -1)));
            assertEquals(boundary < cells, present(MatrixOrderSearch.flattened(a, 1)));
        }
        var zero = virtual(max, 0, 0);
        assertEquals(MatrixOrderSearch.ABSENT, MatrixOrderSearch.flattened(zero, 0));
        assertEquals(MatrixOrderSearch.ABSENT, MatrixOrderSearch.staircase(zero, 0));
        var negative = virtual(-1, 2, 0);
        assertThrows(IllegalArgumentException.class, () -> MatrixOrderSearch.scan(negative, 0));
        assertThrows(NullPointerException.class, () -> MatrixOrderSearch.flattened(null, 0));
    }
    @Test void aspectRatioCountersAndTraceImmutability() {
        int[] reads = {0};
        var wide = new MatrixOrderSearch.Matrix() {
            public int rows() { return 1; }
            public int columns() { return 100000; }
            public int get(int r, int c) { reads[0]++; return c * 2; }
        };
        assertEquals(MatrixOrderSearch.ABSENT, MatrixOrderSearch.eachRow(wide, 199999));
        assertTrue(reads[0] <= 17); reads[0] = 0;
        assertEquals(MatrixOrderSearch.ABSENT, MatrixOrderSearch.staircase(wide, -1));
        assertEquals(100000, reads[0]);
        var flat = MatrixOrderSearch.traceFlattened(MatrixOrderSearch.view(new int[][] {{1, 2}}), 2);
        assertThrows(UnsupportedOperationException.class, () -> flat.probes().clear());
        var corner = MatrixOrderSearch.traceStaircase(MatrixOrderSearch.view(new int[][] {{1, 2}}), 1);
        assertThrows(UnsupportedOperationException.class, () -> corner.probes().clear());
        var tall = new MatrixOrderSearch.Matrix() {
            public int rows() { return 100000; }
            public int columns() { return 1; }
            public int get(int r, int c) { return r * 2; }
        };
        assertEquals(new MatrixOrderSearch.Position(99999, 0), MatrixOrderSearch.eachColumn(tall, 199998));
    }
    @Test void negativeCountingBoundaryAndOverflowSafeLongResult() {
        Random random = new Random(1351);
        for (int trial = 0; trial < 3000; trial++) {
            int rows = random.nextInt(15), cols = random.nextInt(15);
            int[][] a = new int[rows][cols]; long expected = 0;
            for (int r = 0; r < rows; r++) for (int c = 0; c < cols; c++) {
                int ceiling = Math.min(r == 0 ? 20 : a[r - 1][c], c == 0 ? 20 : a[r][c - 1]);
                a[r][c] = ceiling - random.nextInt(4);
                if (a[r][c] < 0) expected++;
            }
            assertEquals(expected, MatrixOrderSearch.countNegativesDescending(MatrixOrderSearch.view(a)));
        }
        var huge = new MatrixOrderSearch.Matrix() {
            public int rows() { return 2; }
            public int columns() { return Integer.MAX_VALUE; }
            public int get(int r, int c) { return Integer.MIN_VALUE; }
        };
        assertEquals(4294967294L, MatrixOrderSearch.countNegativesDescending(huge));
        assertEquals(0, MatrixOrderSearch.countNegativesDescending(MatrixOrderSearch.view(new int[0][])));
    }
    @Test void allSixOfficialExamplesAndWrongPromiseCounterexamples() {
        int[][] a = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        assertTrue(present(MatrixOrderSearch.flattened(MatrixOrderSearch.view(a), 3)));
        assertFalse(present(MatrixOrderSearch.flattened(MatrixOrderSearch.view(a), 13)));
        int[][] b = {{1,4,7,11,15},{2,5,8,12,19},{3,6,9,16,22},{10,13,14,17,24},{18,21,23,26,30}};
        assertTrue(present(MatrixOrderSearch.staircase(MatrixOrderSearch.view(b), 5)));
        assertFalse(present(MatrixOrderSearch.staircase(MatrixOrderSearch.view(b), 20)));
        assertEquals(8, MatrixOrderSearch.countNegativesDescending(MatrixOrderSearch.view(
                new int[][] {{4,3,2,-1},{3,2,1,-1},{1,1,-1,-2},{-1,-1,-2,-3}})));
        assertEquals(0, MatrixOrderSearch.countNegativesDescending(MatrixOrderSearch.view(new int[][] {{3,2},{1,0}})));
        var partial = MatrixOrderSearch.view(new int[][] {{1,4,7},{2,5,8}});
        assertFalse(present(MatrixOrderSearch.flattened(partial, 4)));
        assertTrue(present(MatrixOrderSearch.staircase(partial, 4)));
        var rowsOnly = MatrixOrderSearch.view(new int[][] {{10,20},{1,2}});
        assertFalse(present(MatrixOrderSearch.staircase(rowsOnly, 1)));
        assertTrue(present(MatrixOrderSearch.eachRow(rowsOnly, 1)));
    }
}
