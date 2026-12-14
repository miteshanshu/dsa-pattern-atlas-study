package atlas.window;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class AtMostDifferenceWindowTest {
    @Test void workedLedgerMatchesTheNote() {
        int[] nums = {1, 0, 1, 0, 1};
        AtMostDifferenceWindow.Trace t = AtMostDifferenceWindow.trace(nums, 2, 5);
        int[] added = {1, 2, 3, 4, 4};
        int[] left = {0, 0, 0, 0, 1};
        for (int i = 0; i < 5; i++) {
            assertEquals(added[i], t.steps().get(i).added());
            assertEquals(left[i], t.steps().get(i).left());
        }
        assertEquals(14, t.total());
        assertEquals(1, t.shrinks());
    }

    @Test void atMostMinusAtMostIsExactly() {
        int[] nums = {1, 0, 1, 0, 1};
        assertEquals(14, AtMostDifferenceWindow.countAtMost(nums, 2));
        assertEquals(10, AtMostDifferenceWindow.countAtMost(nums, 1));
        assertEquals(4, AtMostDifferenceWindow.countExactly(nums, 2));
        assertEquals(15, AtMostDifferenceWindow.countExactly(new int[] {0, 0, 0, 0, 0}, 0));
    }

    @Test void zeroTargetCountsOnlyZeroRuns() {
        assertEquals(6, AtMostDifferenceWindow.countAtMost(new int[] {0, 0, 0}, 0));
        assertEquals(4, AtMostDifferenceWindow.countAtMost(new int[] {0, 3, 0, 0}, 0));
        assertEquals(0, AtMostDifferenceWindow.countAtMost(new int[0], 3));
        assertEquals(0, AtMostDifferenceWindow.countExactly(new int[] {1, 2}, -1));
    }

    @Test void capRetainsPrefixOnly() {
        int[] nums = new int[200];
        java.util.Arrays.fill(nums, 1);
        AtMostDifferenceWindow.Trace t = AtMostDifferenceWindow.trace(nums, 5, 7);
        assertEquals(7, t.steps().size());
        assertEquals(AtMostDifferenceWindow.bruteAtMost(nums, 5), t.total());
    }

    @Test void randomAgainstBruteAndPrefixSums() {
        Random r = new Random(1018);
        for (int round = 0; round < 3000; round++) {
            int n = r.nextInt(14);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = r.nextInt(4);
            int k = r.nextInt(7);
            assertEquals(AtMostDifferenceWindow.bruteAtMost(a, k), AtMostDifferenceWindow.countAtMost(a, k));
            assertEquals(AtMostDifferenceWindow.bruteExactly(a, k), AtMostDifferenceWindow.countExactly(a, k));
            assertEquals(AtMostDifferenceWindow.bruteExactly(a, k), AtMostDifferenceWindow.countExactlyByPrefix(a, k));
        }
    }

    @Test void negativeValuesBreakTheWindowButNotThePrefixCount() {
        int[] a = {1, -1, 1};
        assertEquals(3, AtMostDifferenceWindow.countExactlyByPrefix(a, 1));
        assertThrows(IllegalArgumentException.class, () -> AtMostDifferenceWindow.countAtMost(a, 1));
    }

    @Test void rejectsBadInput() {
        assertThrows(IllegalArgumentException.class, () -> AtMostDifferenceWindow.countAtMost(new int[] {-1}, 1));
        assertThrows(NullPointerException.class, () -> AtMostDifferenceWindow.countAtMost(null, 1));
        assertThrows(IllegalArgumentException.class, () -> AtMostDifferenceWindow.trace(new int[] {1}, 1, -1));
    }
}
