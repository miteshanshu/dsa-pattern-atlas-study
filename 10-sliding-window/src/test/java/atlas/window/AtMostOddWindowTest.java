package atlas.window;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class AtMostOddWindowTest {
    @Test void workedLedgerMatchesTheNote() {
        int[] nums = {1, 1, 2, 1, 1};
        AtMostOddWindow.Trace t = AtMostOddWindow.trace(nums, 2, 5);
        int[] added = {1, 2, 3, 3, 3};
        int[] left = {0, 0, 0, 1, 2};
        for (int i = 0; i < 5; i++) {
            assertEquals(added[i], t.steps().get(i).added());
            assertEquals(left[i], t.steps().get(i).left());
        }
        assertEquals(12, t.total());
        assertEquals(2, t.shrinks());
    }

    @Test void atMostMinusAtMostIsExactly() {
        int[] nums = {1, 1, 2, 1, 1};
        assertEquals(12, AtMostOddWindow.countAtMost(nums, 2));
        assertEquals(7, AtMostOddWindow.countAtMost(nums, 1));
        assertEquals(5, AtMostOddWindow.countExactly(nums, 2));
        assertEquals(0, AtMostOddWindow.countExactly(new int[] {2, 4, 6}, 1));
    }

    @Test void zeroBudgetCountsOnlyEvenRuns() {
        assertEquals(6, AtMostOddWindow.countAtMost(new int[] {2, 4, 6}, 0));
        assertEquals(4, AtMostOddWindow.countAtMost(new int[] {2, 3, 4, 6}, 0));
        assertEquals(0, AtMostOddWindow.countAtMost(new int[0], 3));
    }

    @Test void capRetainsPrefixOnly() {
        int[] nums = new int[200];
        java.util.Arrays.fill(nums, 1);
        AtMostOddWindow.Trace t = AtMostOddWindow.trace(nums, 5, 7);
        assertEquals(7, t.steps().size());
        assertEquals(AtMostOddWindow.bruteAtMost(nums, 5), t.total());
    }

    @Test void randomAgainstBrute() {
        Random r = new Random(1017);
        for (int round = 0; round < 3000; round++) {
            int n = r.nextInt(14);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = r.nextInt(9) - 4;
            int k = r.nextInt(6);
            assertEquals(AtMostOddWindow.bruteAtMost(a, k), AtMostOddWindow.countAtMost(a, k));
        }
    }

    @Test void rejectsBadInput() {
        assertThrows(IllegalArgumentException.class, () -> AtMostOddWindow.countAtMost(new int[] {1}, -1));
        assertThrows(NullPointerException.class, () -> AtMostOddWindow.countAtMost(null, 1));
        assertThrows(IllegalArgumentException.class, () -> AtMostOddWindow.trace(new int[] {1}, 1, -1));
    }
}
