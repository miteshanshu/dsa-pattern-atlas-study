package atlas.sorting;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
class DigitRadixPracticeTest {
    @Test void heightMismatchIndependentSorting() {
        var solution = new atlas.sorting.adapters.radixheight.Solution(); Random random = new Random(3708);
        for (int t = 0; t < 12000; t++) {
            int[] a = new int[1 + random.nextInt(100)]; for (int i = 0; i < a.length; i++) a[i] = 1 + random.nextInt(100);
            int[] old = a.clone(), sorted = a.clone(); Arrays.sort(sorted); int expected = 0;
            for (int i = 0; i < a.length; i++) if (a[i] != sorted[i]) expected++;
            assertEquals(expected, solution.heightChecker(a)); assertArrayEquals(old, a);
        }
        assertEquals(3, solution.heightChecker(new int[]{1,1,4,2,1,3}));
        assertEquals(5, solution.heightChecker(new int[]{5,1,2,3,4})); assertEquals(0, solution.heightChecker(new int[]{1,2,3,4,5}));
    }
    private long mapped(int value, int[] mapping) {
        long result = 0; for (char digit : Integer.toString(value).toCharArray()) result = result * 10 + mapping[digit - '0']; return result;
    }
    @Test void mappedOrderPreservesPayloadAndTies() {
        var solution = new atlas.sorting.adapters.mappedradix.Solution(); Random random = new Random(4708);
        for (int t = 0; t < 12000; t++) {
            int[] mapping = {0,1,2,3,4,5,6,7,8,9};
            for (int i = 9; i > 0; i--) { int j = random.nextInt(i + 1), v = mapping[i]; mapping[i] = mapping[j]; mapping[j] = v; }
            int[] a = new int[1 + random.nextInt(60)]; for (int i = 0; i < a.length; i++) a[i] = t % 2 == 0 ? random.nextInt(100) : random.nextInt(1000000000);
            int[] old = a.clone(), mapOld = mapping.clone(); Integer[] order = new Integer[a.length]; for (int i = 0; i < a.length; i++) order[i] = i;
            Arrays.sort(order, Comparator.comparingLong((Integer i) -> mapped(a[i], mapping)).thenComparingInt(i -> i));
            int[] expected = new int[a.length]; for (int i = 0; i < a.length; i++) expected[i] = a[order[i]];
            assertArrayEquals(expected, solution.sortJumbled(mapping, a)); assertArrayEquals(old, a); assertArrayEquals(mapOld, mapping);
        }
        assertArrayEquals(new int[]{338,38,991}, solution.sortJumbled(new int[]{8,9,4,0,2,1,3,5,7,6}, new int[]{991,338,38}));
        assertArrayEquals(new int[]{123,456,789}, solution.sortJumbled(new int[]{0,1,2,3,4,5,6,7,8,9},new int[]{789,456,123}));
        int[] large = new int[30000]; Arrays.fill(large, 999999999); assertArrayEquals(large,solution.sortJumbled(new int[]{9,8,7,6,5,4,3,2,1,0},large));
    }
    private int pairs(int[] a) {
        int result = 0; for (int i = 0; i < a.length; i++) for (int j = i + 1; j < a.length; j++) if (a[i] > 2L * a[j]) result++; return result;
    }
    @Test void indexOrderStrictPairsAndSignedDoubling() {
        var solution = new atlas.sorting.adapters.radixpairs.Solution(); Random random = new Random(5708);
        for (int t = 0; t < 15000; t++) {
            int[] a = new int[1 + random.nextInt(65)]; for (int i = 0; i < a.length; i++) a[i] = t % 2 == 0 ? random.nextInt(9)-4 : random.nextInt();
            int[] old = a.clone(); assertEquals(pairs(a),solution.reversePairs(a)); assertArrayEquals(old,a);
        }
        assertEquals(2,solution.reversePairs(new int[]{1,3,2,3,1})); assertEquals(3,solution.reversePairs(new int[]{2,4,3,5,1}));
        int[] allNegative = new int[50000]; Arrays.fill(allNegative,-1); assertEquals(1249975000,solution.reversePairs(allNegative));
        assertEquals(1,solution.reversePairs(new int[]{Integer.MAX_VALUE,Integer.MIN_VALUE}));
    }
}
