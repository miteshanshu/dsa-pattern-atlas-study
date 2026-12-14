package atlas.window;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalLong;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class FixedWindowTest {
    @Test void signedSumsAndCompleteBoundaries() {
        int[] a = {1, 2, 1, 3, -2, 3};
        assertArrayEquals(new long[]{4, 6, 2, 4}, FixedWindow.sums(a, 3));
        assertArrayEquals(new long[]{-5, -3}, FixedWindow.sums(new int[]{-5, -3}, 1));
        assertArrayEquals(new long[]{-8}, FixedWindow.sums(new int[]{-5, -3}, 2));
        assertArrayEquals(new long[0], FixedWindow.sums(a, 7));
        assertArrayEquals(new long[0], FixedWindow.sums(new int[0], 1));
    }
    @Test void distinctAndExactlyOnceAreDifferentStatistics() {
        List<FixedWindow.Window> rows = FixedWindow.statistics(new int[]{1, 2, 1, 3, 4}, 4);
        assertEquals(new FixedWindow.Window(0, 4, 7, 3, 2), rows.get(0));
        assertEquals(new FixedWindow.Window(1, 5, 10, 4, 4), rows.get(1));
        assertThrows(UnsupportedOperationException.class, () -> rows.clear());
        assertEquals(List.of(new FixedWindow.Window(0, 3, 12, 1, 0),
                             new FixedWindow.Window(1, 4, 12, 1, 0)),
                     FixedWindow.statistics(new int[]{4, 4, 4, 4}, 3));
    }
    @Test void fullIntArithmeticAndNoMutation() {
        int[] a = {Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE};
        int[] copy = a.clone();
        assertArrayEquals(new long[]{-1, 4294967294L}, FixedWindow.sums(a, 2));
        assertArrayEquals(copy, a);
        assertEquals(-1L, FixedWindow.statistics(a, 2).get(0).sum());
        assertEquals(OptionalLong.of(-1), FixedWindow.maximumDistinctSum(a, 2));
    }
    @Test void negativeOptimumAndNoEligibleWindowStaySeparate() {
        assertEquals(OptionalLong.of(-5), FixedWindow.maximumDistinctSum(new int[]{-4, -1, -9}, 2));
        assertEquals(OptionalLong.empty(), FixedWindow.maximumDistinctSum(new int[]{3, 3}, 2));
        assertEquals(OptionalLong.of(0), FixedWindow.maximumDistinctSum(new int[]{-1, 1}, 2));
        assertEquals(OptionalLong.empty(), FixedWindow.maximumDistinctSum(new int[0], 1));
    }
    @Test void validationAndEarlyEmptyReturn() {
        assertThrows(NullPointerException.class, () -> FixedWindow.sums(null, 1));
        assertThrows(NullPointerException.class, () -> FixedWindow.statistics(null, 1));
        assertThrows(NullPointerException.class, () -> FixedWindow.recomputedSums(null, 1));
        assertThrows(NullPointerException.class, () -> FixedWindow.recomputedStatistics(null, 1));
        assertThrows(NullPointerException.class, () -> FixedWindow.maximumDistinctSum(null, 1));
        for (int width : new int[]{0, -1, Integer.MIN_VALUE}) {
            assertThrows(IllegalArgumentException.class, () -> FixedWindow.sums(new int[0], width));
            assertThrows(IllegalArgumentException.class, () -> FixedWindow.statistics(new int[0], width));
            assertThrows(IllegalArgumentException.class, () -> FixedWindow.recomputedSums(new int[0], width));
            assertThrows(IllegalArgumentException.class, () -> FixedWindow.recomputedStatistics(new int[0], width));
            assertThrows(IllegalArgumentException.class, () -> FixedWindow.maximumDistinctSum(new int[0], width));
        }
        assertTrue(FixedWindow.statistics(new int[]{1}, Integer.MAX_VALUE).isEmpty());
    }
    @Test void independentSmallRandomRecomputation() {
        Random random = new Random(1001);
        for (int trial = 0; trial < 2000; trial++) {
            int[] a = new int[random.nextInt(17)];
            for (int i = 0; i < a.length; i++) a[i] = random.nextInt(11) - 5;
            int[] before = a.clone();
            for (int width = 1; width <= a.length + 1; width++) {
                assertArrayEquals(FixedWindow.recomputedSums(a, width), FixedWindow.sums(a, width));
                List<FixedWindow.Window> baseline = FixedWindow.recomputedStatistics(a, width);
                assertEquals(baseline, FixedWindow.statistics(a, width));
                final int fixedWidth = width;
                OptionalLong best = baseline.stream().filter(w -> w.distinct() == fixedWidth)
                    .mapToLong(FixedWindow.Window::sum).max();
                assertEquals(best, FixedWindow.maximumDistinctSum(a, width));
                assertArrayEquals(before, a, Arrays.toString(a));
            }
        }
    }
}
