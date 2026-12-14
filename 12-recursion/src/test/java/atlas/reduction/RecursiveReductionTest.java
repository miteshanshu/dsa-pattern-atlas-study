package atlas.reduction;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class RecursiveReductionTest {
    @Test
    void lessonExamples() {
        assertEquals(15, RecursiveReduction.sum(new int[] {1, 2, 3, 4, 5}));
        assertEquals(15, RecursiveReduction.sumByHalves(new int[] {1, 2, 3, 4, 5}));
        assertEquals(9, RecursiveReduction.sumRange(new int[] {1, 2, 3, 4, 5}, 1, 3));
        assertEquals(0, RecursiveReduction.sum(new int[] {}));
        assertEquals(0, RecursiveReduction.sumByHalves(new int[] {}));
        assertEquals(7, RecursiveReduction.sum(new int[] {7}));
        assertEquals(0, RecursiveReduction.sumRange(new int[] {1, 2}, 2, 1));
        assertEquals(List.of("return 2 3", "return 1 5", "return 0 6"), RecursiveReduction.returnTrace(new int[] {1, 2, 3}));
    }

    @Test
    void badInputsAreRejected() {
        int[] a = {1, 2, 3};
        int[] big = new int[RecursiveReduction.MAX_LENGTH + 1];
        assertThrows(IllegalArgumentException.class, () -> RecursiveReduction.sum(big));
        assertThrows(IllegalArgumentException.class, () -> RecursiveReduction.sumByHalves(big));
        assertThrows(IllegalArgumentException.class, () -> RecursiveReduction.returnTrace(big));
        assertThrows(IllegalArgumentException.class, () -> RecursiveReduction.sumRange(a, -1, 1));
        assertThrows(IllegalArgumentException.class, () -> RecursiveReduction.sumRange(a, 0, 3));
        assertThrows(IllegalArgumentException.class, () -> RecursiveReduction.sumRange(a, 3, 1));
        assertThrows(IllegalArgumentException.class, () -> RecursiveReduction.callCount(-1));
        assertThrows(IllegalArgumentException.class, () -> RecursiveReduction.halvesCallCount(RecursiveReduction.MAX_LENGTH + 1));
        assertThrows(IllegalArgumentException.class, () -> RecursiveReduction.halvesDepth(-1));
    }

    @Test
    void bothReductionsMatchTheLoopForEveryLengthAndAtTheLimit() {
        Random r = new Random(1045);
        for (int n = 0; n <= 300; n++) {
            int[] values = new int[n];
            for (int i = 0; i < n; i++) values[i] = r.nextInt(2001) - 1000;
            long want = ReductionOracle.sumByLoop(values);
            assertEquals(want, RecursiveReduction.sum(values), "length " + n);
            assertEquals(want, RecursiveReduction.sumByHalves(values), "halves " + n);
        }
        int[] big = new int[RecursiveReduction.MAX_LENGTH];
        for (int i = 0; i < big.length; i++) big[i] = Integer.MAX_VALUE;
        assertEquals((long) Integer.MAX_VALUE * RecursiveReduction.MAX_LENGTH, RecursiveReduction.sum(big));
        assertEquals((long) Integer.MAX_VALUE * RecursiveReduction.MAX_LENGTH, RecursiveReduction.sumByHalves(big));
    }

    @Test
    void rangeSumsMatchTheLoop() {
        int[] values = {10, -20, 30, -40, 50, 60};
        for (int from = 0; from < values.length; from++) {
            for (int to = from - 1; to < values.length; to++) {
                long want = 0;
                for (int i = from; i <= to; i++) want += values[i];
                assertEquals(want, RecursiveReduction.sumRange(values, from, to), from + " " + to);
            }
        }
    }

    @Test
    void countsAndTraceFollowTheFormulas() {
        for (int n = 0; n <= 300; n++) {
            assertEquals(n + 1, RecursiveReduction.callCount(n));
            assertEquals(ReductionOracle.halvesCallsByStack(n), RecursiveReduction.halvesCallCount(n), "calls " + n);
            int[] values = new int[n];
            for (int i = 0; i < n; i++) values[i] = i + 1;
            List<String> events = RecursiveReduction.returnTrace(values);
            assertEquals(n, events.size());
            List<String> expected = new ArrayList<>();
            for (int i = n - 1; i >= 0; i--) expected.add("return " + i + " " + (long) (n - i) * (n + i + 1) / 2);
            assertEquals(expected, events, "trace " + n);
        }
        assertEquals(1, RecursiveReduction.halvesDepth(1));
        assertEquals(4, RecursiveReduction.halvesDepth(5));
        assertEquals(11, RecursiveReduction.halvesDepth(1024));
        assertEquals(12, RecursiveReduction.halvesDepth(1025));
    }
}
