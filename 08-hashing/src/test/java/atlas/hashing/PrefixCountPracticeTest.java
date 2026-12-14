package atlas.hashing;

import atlas.hashing.nativeadapters.PrefixRange303;
import atlas.hashing.nativeadapters.PrefixCount560;
import atlas.hashing.nativeadapters.SubmatrixTarget1074;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PrefixCountPracticeTest {
    private static int countOracle(int[] a, int target) {
        int count = 0;
        for (int left = 0; left < a.length; left++) {
            BigInteger sum = BigInteger.ZERO;
            for (int right = left; right < a.length; right++) {
                sum = sum.add(BigInteger.valueOf(a[right]));
                if (sum.equals(BigInteger.valueOf(target))) count++;
            }
        }
        return count;
    }

    private static int rectangleOracle(int[][] a, int target) {
        int count = 0;
        for (int top = 0; top < a.length; top++) for (int bottom = top; bottom < a.length; bottom++) {
            for (int left = 0; left < a[0].length; left++) for (int right = left; right < a[0].length; right++) {
                long sum = 0;
                for (int row = top; row <= bottom; row++) for (int col = left; col <= right; col++) sum += a[row][col];
                if (sum == target) count++;
            }
        }
        return count;
    }

    @Test void prefixBoundaryExamplesAndSnapshot() {
        int[] a = {-2, 0, 3, -5, 2, -1};
        PrefixRange303 query = new PrefixRange303(a);
        a[0] = 100;
        assertEquals(1, query.sumRange(0, 2));
        assertEquals(-1, query.sumRange(2, 5));
        assertEquals(-3, query.sumRange(0, 5));
        assertThrows(IndexOutOfBoundsException.class, () -> query.sumRange(-1, 2));
        assertThrows(IndexOutOfBoundsException.class, () -> query.sumRange(2, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> query.sumRange(0, 6));
        assertThrows(NullPointerException.class, () -> new PrefixRange303(null));
        PrefixRange303 wide = new PrefixRange303(new int[] {Integer.MAX_VALUE, 1});
        assertEquals(1, wide.sumRange(1, 1));
        assertThrows(ArithmeticException.class, () -> wide.sumRange(0, 1));
    }

    @Test void allRangesAgainstBigInteger() {
        Random random = new Random(807303);
        for (int trial = 0; trial < 500; trial++) {
            int[] a = random.ints(1 + random.nextInt(15), -100000, 100001).toArray();
            PrefixRange303 query = new PrefixRange303(a);
            for (int left = 0; left < a.length; left++) for (int right = left; right < a.length; right++) {
                BigInteger sum = BigInteger.ZERO;
                for (int i = left; i <= right; i++) sum = sum.add(BigInteger.valueOf(a[i]));
                assertEquals(sum.intValueExact(), query.sumRange(left, right));
            }
        }
    }

    @Test void exhaustiveSignedCountsAndInputPreservation() {
        PrefixCount560 solver = new PrefixCount560();
        for (int n = 0; n <= 7; n++) {
            int combinations = (int) Math.pow(3, n);
            for (int mask = 0; mask < combinations; mask++) {
                int[] a = new int[n]; int state = mask;
                for (int i = 0; i < n; i++) { a[i] = state % 3 - 1; state /= 3; }
                int[] before = a.clone();
                for (int k = -3; k <= 3; k++) assertEquals(countOracle(a, k), solver.subarraySum(a, k));
                assertArrayEquals(before, a);
            }
        }
    }

    @Test void fullIntCountsAndRequiredIntResult() {
        PrefixCount560 solver = new PrefixCount560(); Random random = new Random(807560);
        assertEquals(2, solver.subarraySum(new int[] {1, 1, 1}, 2));
        assertEquals(2, solver.subarraySum(new int[] {1, 2, 3}, 3));
        for (int trial = 0; trial < 1500; trial++) {
            int[] a = random.ints(random.nextInt(12)).toArray();
            int k = trial % 3 == 0 ? 0 : random.nextInt();
            assertEquals(countOracle(a, k), solver.subarraySum(a, k));
        }
        assertEquals(200010000, solver.subarraySum(new int[20000], 0));
        assertThrows(ArithmeticException.class, () -> solver.subarraySum(new int[65536], 0));
        assertThrows(NullPointerException.class, () -> solver.subarraySum(null, 0));
    }

    @Test void everyTinySignedMatrixAndDirectRectangles() {
        SubmatrixTarget1074 solver = new SubmatrixTarget1074();
        for (int rows = 1; rows <= 2; rows++) for (int columns = 1; columns <= 3; columns++) {
            int combinations = (int) Math.pow(3, rows * columns);
            for (int mask = 0; mask < combinations; mask++) {
                int[][] a = new int[rows][columns]; int state = mask;
                for (int[] row : a) for (int c = 0; c < columns; c++) { row[c] = state % 3 - 1; state /= 3; }
                String before = Arrays.deepToString(a);
                for (int target = -2; target <= 2; target++) assertEquals(rectangleOracle(a, target), solver.numSubmatrixSumTarget(a, target));
                assertEquals(before, Arrays.deepToString(a));
            }
        }
    }

    @Test void matrixExamplesRandomShapesAndBoundary() {
        SubmatrixTarget1074 solver = new SubmatrixTarget1074();
        assertEquals(4, solver.numSubmatrixSumTarget(new int[][] {{0,1,0},{1,1,1},{0,1,0}}, 0));
        assertEquals(5, solver.numSubmatrixSumTarget(new int[][] {{1,-1},{-1,1}}, 0));
        assertEquals(0, solver.numSubmatrixSumTarget(new int[][] {{904}}, 0));
        Random random = new Random(8071074);
        for (int trial = 0; trial < 1000; trial++) {
            int[][] a = new int[1 + random.nextInt(4)][1 + random.nextInt(5)];
            for (int[] row : a) for (int c = 0; c < row.length; c++) row[c] = random.nextInt(9) - 4;
            int target = random.nextInt(13) - 6;
            assertEquals(rectangleOracle(a, target), solver.numSubmatrixSumTarget(a, target));
        }
        assertEquals(25502500, solver.numSubmatrixSumTarget(new int[100][100], 0));
        int[][] full = new int[100][100];for (int[] row : full) Arrays.fill(row, 1000);
        assertEquals(1, solver.numSubmatrixSumTarget(full, 10000000));
        assertEquals(0, solver.numSubmatrixSumTarget(full, Integer.MIN_VALUE));
    }

    @Test void matrixShapeAndValueContracts() {
        SubmatrixTarget1074 solver = new SubmatrixTarget1074();
        assertThrows(NullPointerException.class, () -> solver.numSubmatrixSumTarget(null, 0));
        assertThrows(NullPointerException.class, () -> solver.numSubmatrixSumTarget(new int[][] {null}, 0));
        assertThrows(IllegalArgumentException.class, () -> solver.numSubmatrixSumTarget(new int[0][0], 0));
        assertThrows(IllegalArgumentException.class, () -> solver.numSubmatrixSumTarget(new int[][] {{}}, 0));
        assertThrows(IllegalArgumentException.class, () -> solver.numSubmatrixSumTarget(new int[][] {{1}, {1,2}}, 0));
        assertThrows(IllegalArgumentException.class, () -> solver.numSubmatrixSumTarget(new int[101][1], 0));
        assertThrows(IllegalArgumentException.class, () -> solver.numSubmatrixSumTarget(new int[][] {{1001}}, 0));
    }
}
