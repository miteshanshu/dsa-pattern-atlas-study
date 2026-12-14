package atlas.halving;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class HalvingSearchTest {
    @Test
    void foundAndMissingTracesOfTheLesson() {
        int[] seven = {1, 3, 5, 7, 9, 11, 13};
        assertEquals(4, HalvingSearch.indexOf(seven, 9));
        assertEquals(-1, HalvingSearch.indexOf(seven, 4));
        assertEquals(List.of("0 6 3", "4 6 5", "4 4 4"), HalvingSearch.trace(seven, 9));
        assertEquals(List.of("0 6 3", "0 2 1", "2 2 2", "2 1 none"), HalvingSearch.trace(seven, 4));
        assertEquals(-1, HalvingSearch.indexOf(new int[0], 5));
        assertEquals(List.of("0 -1 none"), HalvingSearch.trace(new int[0], 5));
    }

    @Test
    void everySmallSortedArrayAgreesWithAScan() {
        for (int n = 0; n <= 6; n++) {
            int total = 1;
            for (int i = 0; i < n; i++) total *= 4;
            for (int code = 0; code < total; code++) {
                int[] a = new int[n];
                int c = code;
                for (int i = n - 1; i >= 0; i--) {
                    a[i] = c % 4;
                    c /= 4;
                }
                java.util.Arrays.sort(a);
                for (int t = -1; t <= 4; t++) {
                    int at = HalvingSearch.indexOf(a, t);
                    assertEquals(HalvingOracle.contains(a, t), at >= 0);
                    if (at >= 0) assertEquals(t, a[at]);
                    assertEquals(HalvingOracle.firstAtLeastByScan(a, t), HalvingSearch.firstAtLeast(a, t));
                }
            }
        }
    }

    @Test
    void theCallBoundHoldsAndIsReached() {
        for (int n = 0; n <= 300; n++) {
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = 2 * i;
            int worst = 0;
            for (int t = -1; t <= 2 * n; t++) {
                int calls = HalvingSearch.trace(a, t).size();
                assertTrue(calls <= HalvingSearch.maxCalls(n), "n=" + n + " t=" + t);
                worst = Math.max(worst, calls);
            }
            assertEquals(HalvingSearch.maxCalls(n), worst, "n=" + n);
        }
        assertEquals(1, HalvingSearch.maxCalls(0));
        assertEquals(2, HalvingSearch.maxCalls(1));
        assertEquals(31, HalvingSearch.maxCalls(1_000_000_000));
    }

    @Test
    void firstTrueMatchesAScanAndItsProbes() {
        assertEquals(8, HalvingSearch.firstTrue(0, 100, x -> x * x >= 50));
        assertEquals(List.of(50L, 24L, 11L, 5L, 8L, 6L, 7L), HalvingSearch.probes(0, 100, x -> x * x >= 50));
        assertEquals(101, HalvingSearch.firstTrue(0, 100, x -> false));
        assertEquals(0, HalvingSearch.firstTrue(0, 100, x -> true));
        Random r = new Random(47);
        for (int rep = 0; rep < 3000; rep++) {
            long low = r.nextInt(50), high = low + r.nextInt(200) - 1;
            long cut = low + r.nextInt(220) - 10;
            assertEquals(HalvingOracle.firstTrueByScan(low, high, x -> x >= cut), HalvingSearch.firstTrue(low, high, x -> x >= cut), "low=" + low + " high=" + high + " cut=" + cut);
            assertTrue(HalvingSearch.probes(low, high, x -> x >= cut).size() <= HalvingSearch.maxCalls(high - low + 1) - 1);
        }
        assertEquals(5_000_000_001L, HalvingSearch.firstTrue(0, 9_000_000_000L, x -> x >= 5_000_000_001L));
    }

    @Test
    void invalidRangesAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> HalvingSearch.firstTrue(-1, 5, x -> true));
        assertThrows(IllegalArgumentException.class, () -> HalvingSearch.firstTrue(7, 5, x -> true));
        assertThrows(IllegalArgumentException.class, () -> HalvingSearch.firstTrue(0, Long.MAX_VALUE, x -> true));
        assertThrows(IllegalArgumentException.class, () -> HalvingSearch.maxCalls(-1));
    }
}
