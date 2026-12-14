package atlas.sorting;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class AdjacentBubbleTest {
    private static long inversions(int[] a) {
        long result = 0;
        for (int i = 0; i < a.length; i++)
            for (int j = i + 1; j < a.length; j++) if (a[i] > a[j]) result++;
        return result;
    }
    private static void verify(int[] input) {
        int[] expected = input.clone();
        Arrays.sort(expected);
        long swaps = inversions(input);
        int[] a = input.clone(), b = input.clone();
        var fixed = AdjacentBubble.fixed(a);
        var adaptive = AdjacentBubble.adaptive(b);
        assertArrayEquals(expected, a);
        assertArrayEquals(expected, b);
        assertEquals(swaps, fixed.swaps());
        assertEquals(swaps, adaptive.swaps());
        assertEquals((long) input.length * (input.length - 1) / 2, fixed.comparisons());
        assertTrue(adaptive.comparisons() <= fixed.comparisons());
        assertTrue(adaptive.passes() <= Math.max(0, input.length - 1));
        var tagged = new AdjacentBubble.Item[input.length];
        for (int i = 0; i < input.length; i++) tagged[i] = new AdjacentBubble.Item(input[i], "id" + i);
        var stable = tagged.clone();
        Arrays.sort(stable, Comparator.comparingInt(AdjacentBubble.Item::key));
        var stats = AdjacentBubble.stableItems(tagged);
        assertEquals(adaptive, stats);
        for (int i = 0; i < tagged.length; i++) assertSame(stable[i], tagged[i]);
    }
    @Test void exhaustiveValuesAndIdentityStability() {
        for (int length = 0; length <= 7; length++) {
            int count = (int) Math.pow(5, length);
            for (int code = 0; code < count; code++) {
                int[] input = new int[length];
                int value = code;
                for (int j = 0; j < length; j++) { input[j] = value % 5 - 2; value /= 5; }
                verify(input);
            }
        }
    }
    @Test void seededFullIntPairsAndLimits() {
        Random random = new Random(7012026);
        for (int trial = 0; trial < 3000; trial++) {
            int[] a = new int[random.nextInt(100)];
            for (int i = 0; i < a.length; i++) a[i] = random.nextInt();
            verify(a);
        }
        verify(new int[]{Integer.MAX_VALUE, 0, Integer.MIN_VALUE, Integer.MAX_VALUE});
    }
    @Test void actualTraceAndDefensiveSnapshots() {
        int[] a = {4, 1, 3, 2};
        var t = AdjacentBubble.trace(a);
        assertEquals(new AdjacentBubble.Stats(6, 4, 3), t.stats());
        assertEquals(6, t.steps().size());
        assertEquals(Arrays.asList(1, 4, 3, 2), t.steps().get(0).after());
        assertEquals(Arrays.asList(1, 3, 2, 4), t.steps().get(2).after());
        assertEquals(Arrays.asList(1, 2, 3, 4), t.steps().get(4).after());
        assertFalse(t.steps().get(5).swapped());
        assertEquals(1, t.steps().get(5).bound());
        a[0] = 99;
        assertEquals(1, t.steps().get(4).after().get(0));
        assertThrows(UnsupportedOperationException.class, () -> t.steps().clear());
        assertThrows(UnsupportedOperationException.class, () -> t.steps().get(0).after().clear());
    }
    @Test void traceReplayMatchesEveryActualComparison() {
        Random random = new Random(7401);
        for (int trial = 0; trial < 500; trial++) {
            int[] a = new int[random.nextInt(20)];
            for (int i = 0; i < a.length; i++) a[i] = random.nextInt(9) - 4;
            int[] replay = a.clone();
            var trace = AdjacentBubble.trace(a);
            long swaps = 0;
            for (var step : trace.steps()) {
                int j = step.index();
                assertTrue(j >= 0 && j < step.bound());
                assertEquals(replay[j], step.leftBefore());
                assertEquals(replay[j + 1], step.rightBefore());
                assertEquals(replay[j] > replay[j + 1], step.swapped());
                if (step.swapped()) { int v = replay[j]; replay[j] = replay[j + 1]; replay[j + 1] = v; swaps++; }
                for (int k = 0; k < replay.length; k++) assertEquals(replay[k], step.after().get(k));
            }
            assertArrayEquals(a, replay);
            assertEquals(trace.steps().size(), trace.stats().comparisons());
            assertEquals(swaps, trace.stats().swaps());
        }
    }
    @Test void nullAndTraceLimitRejectBeforeMutation() {
        assertThrows(NullPointerException.class, () -> AdjacentBubble.adaptive(null));
        assertThrows(NullPointerException.class, () -> AdjacentBubble.fixed(null));
        assertThrows(NullPointerException.class, () -> AdjacentBubble.trace(null));
        assertThrows(NullPointerException.class, () -> AdjacentBubble.stableItems(null));
        var a = new AdjacentBubble.Item[]{new AdjacentBubble.Item(2, "a"), new AdjacentBubble.Item(1, "b"), null};
        var before = a.clone();
        assertThrows(NullPointerException.class, () -> AdjacentBubble.stableItems(a));
        for (int i = 0; i < a.length; i++) assertSame(before[i], a[i]);
        int[] large = new int[65];
        large[0] = 1;
        int[] original = large.clone();
        assertThrows(IllegalArgumentException.class, () -> AdjacentBubble.trace(large));
        assertArrayEquals(original, large);
        assertDoesNotThrow(() -> AdjacentBubble.trace(new int[64]));
    }
    @Test void adaptivityIsDirectionalAndLongCountersAreExact() {
        assertEquals(new AdjacentBubble.Stats(15, 5, 5), AdjacentBubble.adaptive(new int[]{2, 3, 4, 5, 6, 1}));
        assertEquals(new AdjacentBubble.Stats(9, 5, 2), AdjacentBubble.adaptive(new int[]{6, 1, 2, 3, 4, 5}));
        assertEquals(new AdjacentBubble.Stats(0, 0, 0), AdjacentBubble.adaptive(new int[0]));
        assertEquals(new AdjacentBubble.Stats(0, 0, 0), AdjacentBubble.adaptive(new int[]{7}));
        int[] sorted = new int[100000];
        assertEquals(new AdjacentBubble.Stats(99999, 0, 1), AdjacentBubble.adaptive(sorted));
        assertEquals(2147516416L, (long) 65537 * 65536 / 2);
    }
}
