package atlas.twopointers;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import org.junit.jupiter.api.Test;

class ThreeClassRangesTest {
    @Test void exhaustivePivotsAndAllSubranges() {
        for (int n = 0, count = 1; n <= 6; n++, count *= 3) {
            for (int mask = 0; mask < count; mask++) {
                int[] original = new int[n];
                int code = mask;
                for (int i = 0; i < n; i++, code /= 3) original[i] = code % 3 - 1;
                for (int from = 0; from <= n; from++) for (int to = from; to <= n; to++) {
                    for (int pivot = -2; pivot <= 2; pivot++) {
                        int[] a = original.clone();
                        var bounds = ThreeClassRanges.partition(a, from, to, pivot);
                        check(original, a, from, to, pivot, bounds);
                    }
                }
            }
        }
    }

    @Test void fullIntCasesAndUntouchedSentinels() {
        Random random = new Random(9142026);
        for (int t = 0; t < 8000; t++) {
            int[] a = random.ints(random.nextInt(60)).toArray();
            if (a.length > 0) a[random.nextInt(a.length)] = Integer.MIN_VALUE;
            int from = random.nextInt(a.length + 1);
            int to = from + random.nextInt(a.length - from + 1);
            int pivot = switch (t % 3) {
                case 0 -> Integer.MIN_VALUE;
                case 1 -> Integer.MAX_VALUE;
                default -> random.nextInt();
            };
            int[] before = a.clone();
            check(before, a, from, to, pivot, ThreeClassRanges.partition(a, from, to, pivot));
        }
    }

    @Test void allColorBaselinesAgree() {
        for (int n = 0, count = 1; n <= 8; n++, count *= 3) {
            for (int mask = 0; mask < count; mask++) {
                int[] original = new int[n]; int code = mask;
                for (int i = 0; i < n; i++, code /= 3) original[i] = code % 3;
                int[] expected = original.clone(); Arrays.sort(expected);
                int[] a = original.clone(), b = original.clone(), c = original.clone();
                var bounds = ThreeClassRanges.colorsChecked(a, 0, n);
                ThreeClassRanges.colorsByCounts(b, 0, n);
                ThreeClassRanges.colorsByInsertion(c, 0, n);
                assertArrayEquals(expected, a); assertArrayEquals(expected, b); assertArrayEquals(expected, c);
                assertEquals(n, bounds.classifications());
                assertEquals(Arrays.stream(original).filter(v -> v != 1).count(), bounds.swapCalls());
            }
        }
    }

    @Test void invalidCallsAreAtomicAndRangeDomainIsLocal() {
        int[] a = {8, 2, 1, 0, 9};
        ThreeClassRanges.colorsChecked(a, 1, 4);
        assertArrayEquals(new int[]{8, 0, 1, 2, 9}, a);
        for (int method = 0; method < 3; method++) {
            int[] bad = {2, 0, 1, 7}; int[] before = bad.clone(); int selected = method;
            assertThrows(IllegalArgumentException.class, () -> {
                if (selected == 0) ThreeClassRanges.colorsChecked(bad, 0, 4);
                else if (selected == 1) ThreeClassRanges.colorsByCounts(bad, 0, 4);
                else ThreeClassRanges.colorsByInsertion(bad, 0, 4);
            });
            assertArrayEquals(before, bad);
        }
        int[] before = a.clone();
        assertThrows(IndexOutOfBoundsException.class, () -> ThreeClassRanges.partition(a, -1, 2, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> ThreeClassRanges.partition(a, 4, 3, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> ThreeClassRanges.partition(a, 0, 6, 0));
        assertArrayEquals(before, a);
        assertThrows(NullPointerException.class, () -> ThreeClassRanges.partition(null, 0, 0, 0));
        assertThrows(NullPointerException.class, () -> ThreeClassRanges.stableCopy(null, 0));
        var items = new ThreeClassRanges.Item[]{new ThreeClassRanges.Item(2, "a"), null};
        assertThrows(NullPointerException.class, () -> ThreeClassRanges.partitionItems(items, 0));
        assertEquals(2, items[0].key()); assertNull(items[1]);
    }

    @Test void taggedStabilityAndReferenceMultiplicity() {
        var a = new ThreeClassRanges.Item(2, "a");
        var b = new ThreeClassRanges.Item(2, "b");
        var c = new ThreeClassRanges.Item(1, "c");
        var input = new ThreeClassRanges.Item[]{a,b,c};
        var stable = ThreeClassRanges.stableCopy(input, 1);
        assertNotSame(input, stable); assertArrayEquals(new Object[]{c,a,b}, stable);
        assertSame(a, input[0]); assertSame(a, stable[1]);
        ThreeClassRanges.partitionItems(input, 1);
        assertArrayEquals(new Object[]{c,b,a}, input);
        Random random = new Random(2161914);
        for (int t = 0; t < 3000; t++) {
            var x = new ThreeClassRanges.Item[random.nextInt(60)];
            for (int i = 0; i < x.length; i++) x[i] = new ThreeClassRanges.Item(random.nextInt(7)-3, "id"+i);
            if (x.length > 2) x[1] = x[0];
            var old = x.clone(); int pivot = random.nextInt(9)-4;
            List<ThreeClassRanges.Item> expected = new ArrayList<>();
            for (int kind = -1; kind <= 1; kind++) for (var item : old) {
                if (Integer.compare(item.key(), pivot) == kind) expected.add(item);
            }
            var result = ThreeClassRanges.stableCopy(x, pivot);
            assertArrayEquals(old, x); assertArrayEquals(expected.toArray(), result);
            for (int i = 0; i < result.length; i++) assertSame(expected.get(i), result[i]);
            var counts = new IdentityHashMap<ThreeClassRanges.Item, Integer>();
            for (var item : old) counts.merge(item, 1, Integer::sum);
            var bounds = ThreeClassRanges.partitionItems(x, pivot);
            assertEquals(x.length, bounds.classifications());
            for (var item : x) counts.merge(item, -1, Integer::sum);
            assertTrue(counts.values().stream().allMatch(v -> v == 0));
            for (int i = 0; i < x.length; i++) assertEquals(i < bounds.equalStart() ? -1 : i < bounds.equalEnd() ? 0 : 1, Integer.compare(x[i].key(), pivot));
        }
    }

    @Test void highReplacementAndLastUnknownRegressions() {
        int[] a = {1, 2, 0}; ThreeClassRanges.partition(a, 0, a.length, 1);
        assertArrayEquals(new int[]{0, 1, 2}, a);
        int[] b = {1, 0}; ThreeClassRanges.partition(b, 0, b.length, 1);
        assertArrayEquals(new int[]{0, 1}, b);
        int[] noPivot = {Integer.MIN_VALUE, Integer.MAX_VALUE};
        var bounds = ThreeClassRanges.partition(noPivot, 0, 2, 0);
        assertEquals(bounds.equalStart(), bounds.equalEnd());
        int[] notSorted = {3, 1, 5, 9, 7};
        ThreeClassRanges.partition(notSorted, 0, 5, 5);
        assertTrue(notSorted[0] > notSorted[1]);
        int[] large = new int[200000]; Arrays.fill(large, 2);
        assertEquals(large.length, ThreeClassRanges.colorsChecked(large, 0, large.length).classifications());
    }

    private static void check(int[] before, int[] after, int from, int to, int pivot, ThreeClassRanges.Bounds b) {
        assertTrue(from <= b.equalStart() && b.equalStart() <= b.equalEnd() && b.equalEnd() <= to);
        assertEquals(to-from, b.classifications());
        int less = 0, equal = 0;
        for (int i = from; i < to; i++) { if (before[i] < pivot) less++; else if (before[i] == pivot) equal++; }
        assertEquals(from+less, b.equalStart()); assertEquals(from+less+equal, b.equalEnd());
        assertEquals(to-from-equal, b.swapCalls());
        for (int i = 0; i < before.length; i++) {
            if (i < from || i >= to) assertEquals(before[i], after[i]);
            else assertEquals(i < b.equalStart() ? -1 : i < b.equalEnd() ? 0 : 1, Integer.compare(after[i], pivot));
        }
        int[] expected = Arrays.copyOfRange(before, from, to), actual = Arrays.copyOfRange(after, from, to);
        Arrays.sort(expected); Arrays.sort(actual); assertArrayEquals(expected, actual);
    }
}
