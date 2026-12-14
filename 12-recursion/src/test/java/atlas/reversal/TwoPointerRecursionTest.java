package atlas.reversal;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class TwoPointerRecursionTest {
    @Test
    void lessonExamples() {
        assertArrayEquals(new int[] {5, 4, 3, 2, 1}, TwoPointerRecursion.reversed(new int[] {1, 2, 3, 4, 5}));
        assertArrayEquals(new int[] {4, 3, 2, 1}, TwoPointerRecursion.reversed(new int[] {1, 2, 3, 4}));
        assertArrayEquals(new int[] {1, 4, 3, 2, 5}, TwoPointerRecursion.reversedRange(new int[] {1, 2, 3, 4, 5}, 1, 3));
        assertArrayEquals(new int[] {}, TwoPointerRecursion.reversed(new int[] {}));
        assertArrayEquals(new int[] {7}, TwoPointerRecursion.reversed(new int[] {7}));
        assertEquals("dcba", TwoPointerRecursion.reversedText("abcd"));
        assertEquals("", TwoPointerRecursion.reversedText(""));
    }

    @Test
    void badInputsAreRejected() {
        int[] a = {1, 2, 3};
        assertThrows(IllegalArgumentException.class, () -> TwoPointerRecursion.reversed(new int[TwoPointerRecursion.MAX_LENGTH + 1]));
        assertThrows(IllegalArgumentException.class, () -> TwoPointerRecursion.reversedRange(a, -1, 1));
        assertThrows(IllegalArgumentException.class, () -> TwoPointerRecursion.reversedRange(a, 0, 3));
        assertThrows(IllegalArgumentException.class, () -> TwoPointerRecursion.reversedRange(a, 3, 1));
        assertThrows(IllegalArgumentException.class, () -> TwoPointerRecursion.swapTrace(-1));
        assertThrows(IllegalArgumentException.class, () -> TwoPointerRecursion.callCount(TwoPointerRecursion.MAX_LENGTH + 1));
        assertThrows(IllegalArgumentException.class, () -> TwoPointerRecursion.reversedText("x".repeat(TwoPointerRecursion.MAX_LENGTH + 1)));
    }

    @Test
    void reversalMatchesTheLoopAndDoubleReversalIsTheIdentityForEveryLength() {
        for (int n = 0; n <= 300; n++) {
            int[] values = new int[n];
            for (int i = 0; i < n; i++) values[i] = (i * 31 + n) % 97;
            int[] once = TwoPointerRecursion.reversed(values);
            assertArrayEquals(TwoPointerOracle.reversedByLoop(values), once, "length " + n);
            assertArrayEquals(values, TwoPointerRecursion.reversed(once), "twice " + n);
        }
        int[] big = new int[TwoPointerRecursion.MAX_LENGTH];
        for (int i = 0; i < big.length; i++) big[i] = i;
        assertArrayEquals(TwoPointerOracle.reversedByLoop(big), TwoPointerRecursion.reversed(big));
        assertEquals(TwoPointerRecursion.MAX_LENGTH / 2, TwoPointerRecursion.swapTrace(TwoPointerRecursion.MAX_LENGTH).size());
        assertEquals(TwoPointerRecursion.MAX_LENGTH / 2 + 1, TwoPointerRecursion.callCount(TwoPointerRecursion.MAX_LENGTH));
    }

    @Test
    void reversedRangeLeavesTheOutsideAloneAndTheInputUnchanged() {
        int[] values = {10, 20, 30, 40, 50, 60};
        int[] snapshot = values.clone();
        for (int from = 0; from < values.length; from++) {
            for (int to = from - 1; to < values.length; to++) {
                int[] out = TwoPointerRecursion.reversedRange(values, from, to);
                for (int i = 0; i < values.length; i++) {
                    int expected = (i >= from && i <= to) ? values[from + to - i] : values[i];
                    assertEquals(expected, out[i], from + " " + to + " " + i);
                }
            }
        }
        assertArrayEquals(snapshot, values);
    }

    @Test
    void traceHasNOverTwoSwapsOfMirrorPositionsAndNOverTwoPlusOneCalls() {
        assertEquals(List.of("swap 0 4", "swap 1 3"), TwoPointerRecursion.swapTrace(5));
        assertEquals(List.of("swap 0 3", "swap 1 2"), TwoPointerRecursion.swapTrace(4));
        assertEquals(List.of(), TwoPointerRecursion.swapTrace(1));
        for (int n = 0; n <= 200; n++) {
            List<String> events = TwoPointerRecursion.swapTrace(n);
            assertEquals(n / 2, events.size());
            assertEquals(n / 2 + 1, TwoPointerRecursion.callCount(n));
            List<String> expected = new ArrayList<>();
            for (int i = 0; i < n / 2; i++) expected.add("swap " + i + " " + (n - 1 - i));
            assertEquals(expected, events);
        }
    }
}
