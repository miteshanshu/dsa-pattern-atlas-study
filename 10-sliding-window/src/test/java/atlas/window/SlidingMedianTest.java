package atlas.window;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class SlidingMedianTest {
    private static final int[] SAMPLE = {1, 3, -1, -3, 5, 3, 6, 7};

    @Test void officialExamples() {
        double[] one = {1, -1, -1, 3, 5, 6};
        double[] two = {2, 3, 3, 3, 2, 3, 2};
        int[] second = {1, 2, 3, 4, 2, 3, 1, 4, 2};
        assertArrayEquals(one, TwoHeapsLazyMedian.medians(SAMPLE, 3));
        assertArrayEquals(one, OrderedMultisetMedian.medians(SAMPLE, 3));
        assertArrayEquals(two, TwoHeapsLazyMedian.medians(second, 3));
        assertArrayEquals(two, OrderedMultisetMedian.medians(second, 3));
    }

    @Test void workedLedgerMatchesTheNote() {
        TwoHeapsLazyMedian.Trace a = TwoHeapsLazyMedian.trace(SAMPLE, 3);
        assertEquals(4, a.discarded());
        assertEquals(4, a.moves());
        assertEquals(5, a.maxEntries());
        OrderedMultisetMedian.Trace b = OrderedMultisetMedian.trace(SAMPLE, 3);
        assertEquals(4, b.moves());
        assertEquals(4, b.maxDistinct());
        assertEquals(a.medians(), b.medians());
    }

    @Test void evenWindowsAverageTheTwoMiddles() {
        int[] a = {1, 4, 2, 3};
        assertArrayEquals(new double[] {2.5, 3.0, 2.5}, TwoHeapsLazyMedian.medians(a, 2));
        assertArrayEquals(new double[] {2.5, 3.0, 2.5}, OrderedMultisetMedian.medians(a, 2));
        assertArrayEquals(new double[] {2.5}, TwoHeapsLazyMedian.medians(a, 4));
    }

    @Test void extremeValuesDoNotOverflow() {
        int[] a = {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE};
        double[] expected = {Integer.MAX_VALUE, 0.0, Integer.MIN_VALUE};
        expected[1] = ((long) Integer.MAX_VALUE + Integer.MIN_VALUE) / 2.0;
        assertArrayEquals(expected, TwoHeapsLazyMedian.medians(a, 2));
        assertArrayEquals(expected, OrderedMultisetMedian.medians(a, 2));
        assertArrayEquals(new double[] {Integer.MAX_VALUE}, TwoHeapsLazyMedian.medians(new int[] {Integer.MAX_VALUE, Integer.MAX_VALUE}, 2));
    }

    @Test void windowOfOneAndWholeArray() {
        assertArrayEquals(new double[] {5, -2, 5}, TwoHeapsLazyMedian.medians(new int[] {5, -2, 5}, 1));
        assertArrayEquals(new double[] {5}, OrderedMultisetMedian.medians(new int[] {5, -2, 5}, 3));
    }

    @Test void randomAgainstOracleWithManyDuplicates() {
        Random r = new Random(1019);
        for (int round = 0; round < 3000; round++) {
            int n = 1 + r.nextInt(18);
            int span = new int[] {1, 2, 4, 30}[r.nextInt(4)];
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = r.nextInt(span) - span / 2;
            int k = 1 + r.nextInt(n);
            double[] expected = SlidingMedianOracle.medians(a, k);
            assertArrayEquals(expected, TwoHeapsLazyMedian.medians(a, k));
            assertArrayEquals(expected, OrderedMultisetMedian.medians(a, k));
        }
    }

    @Test void largeInputsAgree() {
        Random r = new Random(7);
        int[] a = new int[100_000];
        for (int i = 0; i < a.length; i++) a[i] = r.nextInt();
        double[] heaps = TwoHeapsLazyMedian.medians(a, 50_001);
        assertEquals(a.length - 50_001 + 1, heaps.length);
        assertArrayEquals(heaps, OrderedMultisetMedian.medians(a, 50_001));
        int[] ascending = new int[100_000];
        for (int i = 0; i < ascending.length; i++) ascending[i] = i;
        assertEquals(49_999.5, TwoHeapsLazyMedian.medians(ascending, 100_000)[0]);
    }

    @Test void rejectsBadInput() {
        assertThrows(NullPointerException.class, () -> TwoHeapsLazyMedian.medians(null, 1));
        assertThrows(NullPointerException.class, () -> OrderedMultisetMedian.medians(null, 1));
        assertThrows(IllegalArgumentException.class, () -> TwoHeapsLazyMedian.medians(SAMPLE, 0));
        assertThrows(IllegalArgumentException.class, () -> OrderedMultisetMedian.medians(SAMPLE, 9));
        assertThrows(IllegalArgumentException.class, () -> SlidingMedianOracle.medians(new int[0], 1));
    }
}
