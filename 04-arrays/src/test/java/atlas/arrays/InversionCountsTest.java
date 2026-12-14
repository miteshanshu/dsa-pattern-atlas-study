package atlas.arrays;

import org.junit.jupiter.api.Test;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class InversionCountsTest {
    @Test void examplesAndEqualValues() {
        check(new int[]{5, 2, 6, 1});
        assertArrayEquals(new int[]{2, 1, 1, 0},
                InversionCounts.smallerToRight(new int[]{5, 2, 6, 1}));
        check(new int[]{3, 1, 2});
        check(new int[]{2, 3, 8, 6, 1});
        check(new int[]{-1, -1});
        check(new int[]{2, 2, 1, 1});
    }

    @Test void emptySingletonAndFullIntEndpoints() {
        check(new int[0]);
        check(new int[]{Integer.MIN_VALUE});
        check(new int[]{Integer.MAX_VALUE, 0, Integer.MIN_VALUE,
                Integer.MAX_VALUE, -1, Integer.MIN_VALUE});
    }

    @Test void nullIsRejectedByEveryEntryPoint() {
        assertThrows(NullPointerException.class, () -> InversionCounts.byMergeSort(null));
        assertThrows(NullPointerException.class, () -> InversionCounts.byFenwick(null));
        assertThrows(NullPointerException.class, () -> InversionCounts.smallerToRight(null));
    }

    @Test void everyArrayUpToLengthSevenOverThreeValues() {
        for (int n = 0; n <= 7; n++) {
            int choices = 1;
            for (int i = 0; i < n; i++) choices *= 3;
            for (int mask = 0; mask < choices; mask++) {
                int[] a = new int[n];
                int value = mask;
                for (int i = 0; i < n; i++) {
                    a[i] = value % 3 - 1;
                    value /= 3;
                }
                check(a);
            }
        }
    }

    @Test void seededIndependentNestedLoopOracle() {
        Random random = new Random(432071L);
        for (int t = 0; t < 2500; t++) {
            int[] a = new int[random.nextInt(90)];
            for (int i = 0; i < a.length; i++) {
                a[i] = t % 2 == 0 ? random.nextInt(13) - 6 : random.nextInt();
            }
            check(a);
        }
    }

    @Test void descendingAnswerExceedsInt() {
        int n = 100000;
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = n - i;
        int[] before = a.clone();
        long expected = (long) n * (n - 1) / 2;
        assertTrue(expected > Integer.MAX_VALUE);
        assertEquals(expected, InversionCounts.byMergeSort(a));
        assertEquals(expected, InversionCounts.byFenwick(a));
        int[] smaller = InversionCounts.smallerToRight(a);
        for (int i = 0; i < n; i++) assertEquals(n - i - 1, smaller[i]);
        assertArrayEquals(before, a);
    }

    @Test void sortedAndAllEqualLargeInputs() {
        int[] a = new int[100000];
        for (int i = 0; i < a.length; i++) a[i] = i;
        assertEquals(0, InversionCounts.byMergeSort(a));
        assertEquals(0, InversionCounts.byFenwick(a));
        java.util.Arrays.fill(a, 7);
        assertEquals(0, InversionCounts.byMergeSort(a));
        assertEquals(0, InversionCounts.byFenwick(a));
    }

    @Test void complementIdentityWithDuplicateCorrection() {
        int[] a = {3, 1, 3, -2, 1, 7, -2};
        int[] reversed = a.clone();
        for (int i = 0; i < a.length; i++) reversed[i] = a[a.length - 1 - i];
        long unequalPairs = 0;
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] != a[j]) unequalPairs++;
            }
        }
        assertEquals(unequalPairs, InversionCounts.byMergeSort(a)
                + InversionCounts.byFenwick(reversed));
    }

    @Test void resultsAreDetachedAndCallsHaveNoSharedState() {
        int[] a = {3, 2, 1};
        int[] first = InversionCounts.smallerToRight(a);
        first[0] = 99;
        assertArrayEquals(new int[]{2, 1, 0}, InversionCounts.smallerToRight(a));
        assertEquals(0, InversionCounts.byFenwick(new int[]{1, 2, 3}));
        assertEquals(3, InversionCounts.byFenwick(a));
    }

    private static void check(int[] a) {
        int[] before = a.clone();
        int[] expected = new int[a.length];
        long total = 0;
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] > a[j]) { expected[i]++; total++; }
            }
        }
        assertEquals(total, InversionCounts.byMergeSort(a));
        assertEquals(total, InversionCounts.byFenwick(a));
        assertArrayEquals(expected, InversionCounts.smallerToRight(a));
        assertArrayEquals(before, a);
    }
}
