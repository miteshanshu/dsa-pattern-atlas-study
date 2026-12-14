package atlas.sorting;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class MinimumSelectionTest {
    private static long exhaustiveCases;
    @Test void exhaustiveTernaryAndFullIntRandomSorts() {
        exhaustiveCases = 0;
        for (int n = 0; n <= 8; n++) enumerate(new int[n], 0);
        assertEquals(9841, exhaustiveCases);
        Random random = new Random(702);
        for (int k = 0; k < 3000; k++) {
            int[] values = new int[random.nextInt(101)];
            for (int i = 0; i < values.length; i++) values[i] = random.nextInt();
            verify(values);
        }
        verify(new int[]{Integer.MAX_VALUE, 0, Integer.MIN_VALUE, -1, Integer.MAX_VALUE});
    }
    private static void enumerate(int[] a, int at) {
        if (at == a.length) { verify(a); exhaustiveCases++; return; }
        for (int v = -1; v <= 1; v++) { a[at] = v; enumerate(a, at + 1); }
    }
    private static void verify(int[] input) {
        int[] expected = input.clone(); Arrays.sort(expected);
        for (int variant = 0; variant < 2; variant++) {
            int[] actual = input.clone();
            var stats = variant == 0 ? MinimumSelection.sort(actual)
                                    : MinimumSelection.exchangeOnDiscovery(actual);
            assertArrayEquals(expected, actual);
            assertEquals((long) input.length * (input.length - 1) / 2, stats.comparisons());
            assertEquals(Math.max(0, input.length - 1), stats.passes());
            assertEquals(2L * stats.swaps(), stats.writes());
            if (variant == 0) assertTrue(stats.swaps() <= Math.max(0, input.length - 1));
        }
    }
    @Test void traceChecksEveryScanAndPrefixAgainstIndependentOracle() {
        Random random = new Random(703);
        for (int k = 0; k < 500; k++) {
            int[] values = new int[random.nextInt(22)];
            for (int i = 0; i < values.length; i++) values[i] = random.nextInt(9) - 4;
            int[] oracle = values.clone(); long swaps = 0;
            var trace = MinimumSelection.trace(values);
            assertEquals(Math.max(0, values.length - 1), trace.passes().size());
            for (var pass : trace.passes()) {
                int i = pass.fixedIndex();
                assertEquals(Arrays.stream(oracle).boxed().toList(), pass.before());
                int minValue = Arrays.stream(oracle, i, oracle.length).min().orElseThrow();
                int first = i; while (oracle[first] != minValue) first++;
                assertEquals(first, pass.minimumIndex());
                assertEquals(oracle.length - i - 1L, pass.comparisons());
                assertEquals(first != i, pass.swapped());
                if (first != i) { int old = oracle[i]; oracle[i] = oracle[first]; oracle[first] = old; swaps++; }
                assertEquals(Arrays.stream(oracle).boxed().toList(), pass.after());
                for (int a = 0; a <= i; a++) for (int b = a + 1; b < oracle.length; b++)
                    assertTrue(oracle[a] <= oracle[b]);
            }
            assertArrayEquals(oracle, values); assertEquals(swaps, trace.stats().swaps());
            assertThrows(UnsupportedOperationException.class, () -> trace.passes().clear());
            if (!trace.passes().isEmpty()) {
                assertThrows(UnsupportedOperationException.class, () -> trace.passes().get(0).before().clear());
                assertThrows(UnsupportedOperationException.class, () -> trace.passes().get(0).after().clear());
            }
        }
    }
    @Test void exactCountsAndNoSwapIsNotEarlyExit() {
        int[] sorted = {1, 2, 3, 4, 5};
        assertEquals(new MinimumSelection.Stats(10, 0, 0, 4), MinimumSelection.sort(sorted));
        int[] delayed = {1, 3, 2};
        assertEquals(new MinimumSelection.Stats(3, 1, 2, 2), MinimumSelection.sort(delayed));
        assertArrayEquals(new int[]{1, 2, 3}, delayed);
        assertEquals(3, MinimumSelection.sort(new int[]{2, 3, 4, 1}).swaps());
        assertEquals(6, MinimumSelection.exchangeOnDiscovery(new int[]{4, 3, 2, 1}).swaps());
        assertEquals(2, MinimumSelection.sort(new int[]{4, 3, 2, 1}).swaps());
        assertEquals(0, MinimumSelection.sort(new int[]{7, 7, 7}).swaps());
        assertEquals(2147516416L, (long) 65537 * 65536 / 2);
        int[] large = new int[10000]; Arrays.setAll(large, i -> 10000 - i);
        assertEquals(new MinimumSelection.Stats(49995000, 5000, 10000, 9999), MinimumSelection.sort(large));
        for (int i = 0; i < large.length; i++) assertEquals(i + 1, large[i]);
    }
    @Test void stableShiftAndUnstableSwapTrackIdentityAndWrites() {
        var a = new MinimumSelection.Item(2, "a"); var b = new MinimumSelection.Item(2, "b");
        var c = new MinimumSelection.Item(1, "c");
        var unstable = new MinimumSelection.Item[]{a, b, c}; var stable = unstable.clone();
        assertEquals(1, MinimumSelection.swapItems(unstable).swaps());
        assertArrayEquals(new MinimumSelection.Item[]{c, b, a}, unstable);
        assertEquals(new MinimumSelection.Stats(3, 0, 3, 2), MinimumSelection.stableItems(stable));
        assertArrayEquals(new MinimumSelection.Item[]{c, a, b}, stable);
        Random random = new Random(704);
        for (int k = 0; k < 1000; k++) {
            var items = new MinimumSelection.Item[random.nextInt(35)];
            for (int i = 0; i < items.length; i++) items[i] = new MinimumSelection.Item(random.nextInt(7), "id" + i);
            var expected = items.clone(); Arrays.sort(expected, Comparator.comparingInt(MinimumSelection.Item::key));
            long inversions = 0, displacedPasses = 0;
            var model = items.clone();
            for (int i = 0; i < items.length; i++) for (int j = i + 1; j < items.length; j++)
                if (items[i].key() > items[j].key()) inversions++;
            for (int i = 0; i < model.length - 1; i++) {
                int min = i;
                for (int j = i + 1; j < model.length; j++) if (model[j].key() < model[min].key()) min = j;
                if (min != i) { var selected = model[min]; System.arraycopy(model, i, model, i + 1, min - i); model[i] = selected; displacedPasses++; }
            }
            var stats = MinimumSelection.stableItems(items);
            assertEquals(inversions + displacedPasses, stats.writes());
            for (int i = 0; i < items.length; i++) assertSame(expected[i], items[i]);
            var swapping = expected.clone();
            for (int i = swapping.length - 1; i > 0; i--) {
                int j = random.nextInt(i + 1); var old = swapping[i]; swapping[i] = swapping[j]; swapping[j] = old;
            }
            var beforeSwap = swapping.clone();
            var swappedStats = MinimumSelection.swapItems(swapping);
            assertEquals((long) swapping.length * (swapping.length - 1) / 2, swappedStats.comparisons());
            assertEquals(2L * swappedStats.swaps(), swappedStats.writes());
            for (int i = 0; i < swapping.length; i++) assertEquals(expected[i].key(), swapping[i].key());
            assertEquals(new java.util.HashSet<>(Arrays.asList(beforeSwap)), new java.util.HashSet<>(Arrays.asList(swapping)));
        }
    }
    @Test void invalidInputsRejectBeforeAnyMutationAndTraceBoundary() {
        assertThrows(NullPointerException.class, () -> MinimumSelection.sort(null));
        assertThrows(NullPointerException.class, () -> MinimumSelection.exchangeOnDiscovery(null));
        assertThrows(NullPointerException.class, () -> MinimumSelection.trace(null));
        assertThrows(NullPointerException.class, () -> MinimumSelection.swapItems(null));
        assertThrows(NullPointerException.class, () -> MinimumSelection.stableItems(null));
        var values = new MinimumSelection.Item[]{new MinimumSelection.Item(3, "a"), null, new MinimumSelection.Item(1, "b")};
        var before = values.clone();
        assertThrows(NullPointerException.class, () -> MinimumSelection.swapItems(values)); assertArrayEquals(before, values);
        assertThrows(NullPointerException.class, () -> MinimumSelection.stableItems(values)); assertArrayEquals(before, values);
        int[] tooLarge = new int[65]; Arrays.setAll(tooLarge, i -> 65 - i); int[] copy = tooLarge.clone();
        assertThrows(IllegalArgumentException.class, () -> MinimumSelection.trace(tooLarge)); assertArrayEquals(copy, tooLarge);
        assertEquals(63, MinimumSelection.trace(new int[64]).passes().size());
        assertTrue(MinimumSelection.trace(new int[0]).passes().isEmpty());
        int[] snapshotInput = {3, 2, 1};
        var saved = MinimumSelection.trace(snapshotInput);
        snapshotInput[0] = 99;
        assertEquals(java.util.List.of(3, 2, 1), saved.passes().get(0).before());
        assertEquals(java.util.List.of(1, 2, 3), saved.passes().get(0).after());
    }
}
