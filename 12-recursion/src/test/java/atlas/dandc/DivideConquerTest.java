package atlas.dandc;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import atlas.dandc.DivideConquer.Sorted;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class DivideConquerTest {
    @Test
    void theLessonNumbers() {
        int[] a = {5, 2, 4, 1, 3};
        Sorted s = DivideConquer.sort(a);
        assertArrayEquals(new int[] {1, 2, 3, 4, 5}, s.values());
        assertEquals(9, s.calls());
        assertEquals(3, s.depth());
        assertEquals(8, s.comparisons());
        assertEquals(5, DivideConquer.maximum(a));
        assertEquals(7, DivideConquer.inversions(a));
        assertEquals(new DivideConquer.Split(0, 2, 5), DivideConquer.split(0, 5));
        assertEquals(List.of("split [0,3) at 1", "solve [0,1) = 7", "split [1,3) at 2", "solve [1,2) = 3", "solve [2,3) = 9",
            "combine [3] [9] -> [3, 9]", "combine [7] [3, 9] -> [3, 7, 9]"), DivideConquer.trace(new int[] {7, 3, 9}));
        assertArrayEquals(new int[0], DivideConquer.sort(new int[0]).values());
        assertEquals(0, DivideConquer.sort(new int[0]).calls());
        assertEquals(1, DivideConquer.sort(new int[] {4}).calls());
    }

    @Test
    void rejectedInputs() {
        assertThrows(IllegalArgumentException.class, () -> DivideConquer.split(0, 1));
        assertThrows(IllegalArgumentException.class, () -> DivideConquer.split(-1, 5));
        assertThrows(IllegalArgumentException.class, () -> DivideConquer.sort(null));
        assertThrows(IllegalArgumentException.class, () -> DivideConquer.sort(new int[DivideConquer.LIMIT + 1]));
        assertThrows(IllegalArgumentException.class, () -> DivideConquer.maximum(new int[0]));
        assertThrows(IllegalArgumentException.class, () -> DivideConquer.inversions(null));
        assertThrows(IllegalArgumentException.class, () -> DivideConquer.trace(new int[9]));
        assertThrows(IllegalArgumentException.class, () -> DivideConquer.trace(new int[0]));
    }

    @Test
    void randomArraysAgreeWithTheIndependentChecks() {
        Random r = new Random(1220);
        for (int rep = 0; rep < 800; rep++) {
            int n = 1 + r.nextInt(rep % 10 == 0 ? 300 : 20);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = r.nextInt(21) - 10;
            Sorted s = DivideConquer.sort(a);
            assertArrayEquals(DandcOracle.sorted(a), s.values());
            assertEquals(2L * n - 1, s.calls());
            assertEquals(DandcOracle.ceilLog2(n), s.depth());
            assertTrue(s.comparisons() <= (long) n * DandcOracle.ceilLog2(n));
            assertEquals(DandcOracle.maximumByLoop(a), DivideConquer.maximum(a));
            assertEquals(DandcOracle.inversionsByPairs(a), DivideConquer.inversions(a));
        }
    }

    @Test
    void theWrongCombineAndTheLargestSize() {
        assertArrayEquals(new int[] {1, 2}, DivideConquer.mergeDroppingTail(new int[] {1, 2}, new int[] {3, 4, 5}));
        assertNotEquals(5, DivideConquer.mergeDroppingTail(new int[] {1, 2}, new int[] {3, 4, 5}).length);
        int n = DivideConquer.LIMIT;
        int[] a = new int[n];
        Random r = new Random(7);
        for (int i = 0; i < n; i++) a[i] = r.nextInt();
        Sorted s = DivideConquer.sort(a);
        assertArrayEquals(DandcOracle.sorted(a), s.values());
        assertEquals(2L * n - 1, s.calls());
        assertEquals(18, s.depth());
        int[] desc = new int[n];
        for (int i = 0; i < n; i++) desc[i] = n - i;
        assertEquals((long) n * (n - 1) / 2, DivideConquer.inversions(desc));
    }
}
