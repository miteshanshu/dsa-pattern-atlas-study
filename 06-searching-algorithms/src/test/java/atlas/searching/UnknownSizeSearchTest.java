package atlas.searching;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.OptionalInt;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import static org.junit.jupiter.api.Assertions.*;

class UnknownSizeSearchTest {
    private static int oracle(int[] a, int target) {
        int i = 0; while (i < a.length && a[i] < target) i++; return i;
    }
    private static void check(int[] a, int target) {
        int[] before = a.clone();
        var reader = UnknownSizeSearch.checkedArray(a);
        int expected = oracle(a, target);
        assertEquals(expected, UnknownSizeSearch.lowerBound(reader, target));
        assertEquals(expected, UnknownSizeSearch.linearLowerBound(reader, target));
        assertEquals(expected < a.length && a[expected] == target ? expected : -1,
                UnknownSizeSearch.firstIndexOf(reader, target));
        var trace = UnknownSizeSearch.trace(reader, target);
        assertEquals(expected, trace.insertionIndex());
        for (var probe : trace.probes()) {
            assertTrue(probe.low() >= 0 && probe.low() <= probe.high());
            assertTrue(probe.index() >= probe.low() && probe.index() <= probe.high());
            if (probe.phase().equals("binary")) assertTrue(probe.low() < probe.high());
        }
        assertArrayEquals(before, a);
    }
    @Test void exhaustiveSmallSortedArraysAndEveryNearbyTarget() {
        for (int n = 0; n <= 8; n++) {
            int count = 1; for (int i = 0; i < n; i++) count *= 3;
            for (int code = 0; code < count; code++) {
                int[] a = new int[n]; int c = code;
                for (int i = 0; i < n; i++) { a[i] = c % 3 - 1; c /= 3; }
                Arrays.sort(a);
                for (int target = -2; target <= 2; target++) check(a, target);
            }
        }
    }
    @Test void randomSortedFullIntValues() {
        Random random = new Random(612);
        for (int trial = 0; trial < 2500; trial++) {
            int[] a = new int[random.nextInt(201)];
            for (int i = 0; i < a.length; i++) a[i] = random.nextInt();
            Arrays.sort(a); check(a, random.nextInt());
            if (a.length > 0) check(a, a[random.nextInt(a.length)]);
        }
        check(new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE, 0, Integer.MAX_VALUE}, Integer.MAX_VALUE);
        check(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}, Integer.MIN_VALUE);
    }
    @Test void virtualHugeReadersSaturateWithoutOverflow() {
        for (int length : new int[]{0,1,2,3,1023,1024,1025,1<<30,Integer.MAX_VALUE}) {
            for (int target : new int[]{-1,0,1,1024,(1<<30)-1,1<<30,Integer.MAX_VALUE-1,Integer.MAX_VALUE}) {
                AtomicInteger calls = new AtomicInteger();
                UnknownSizeSearch.Reader reader = index -> {
                    assertTrue(index >= 0); calls.incrementAndGet();
                    return index < length ? OptionalInt.of(index) : OptionalInt.empty();
                };
                int expected = Math.min(length, Math.max(0, target));
                assertEquals(expected, UnknownSizeSearch.lowerBound(reader, target));
                assertTrue(calls.get() <= 66, "calls=" + calls.get());
            }
        }
        UnknownSizeSearch.Reader plateau = index -> index == Integer.MAX_VALUE
                ? OptionalInt.empty() : OptionalInt.of(Integer.MAX_VALUE);
        assertEquals(0, UnknownSizeSearch.firstIndexOf(plateau, Integer.MAX_VALUE));
        assertThrows(IllegalArgumentException.class,
                () -> UnknownSizeSearch.lowerBound(index -> OptionalInt.of(0), 1));
    }
    @Test void contractsSnapshotsAndTraceAreExplicit() {
        assertThrows(NullPointerException.class, () -> UnknownSizeSearch.lowerBound(null, 1));
        assertThrows(NullPointerException.class, () -> UnknownSizeSearch.checkedArray(null));
        assertThrows(NullPointerException.class, () -> UnknownSizeSearch.lowerBound(i -> null, 1));
        assertThrows(IllegalArgumentException.class, () -> UnknownSizeSearch.checkedArray(new int[]{2,1}));
        int[] a = {1,3,3,8}; var reader = UnknownSizeSearch.checkedArray(a); a[0] = 99;
        assertEquals(0, UnknownSizeSearch.firstIndexOf(reader, 1));
        assertEquals(1, UnknownSizeSearch.firstIndexOf(reader, 3));
        assertThrows(IndexOutOfBoundsException.class, () -> reader.read(-1));
        assertTrue(reader.read(Integer.MAX_VALUE).isEmpty());
        var t = UnknownSizeSearch.trace(reader, 8);
        assertThrows(UnsupportedOperationException.class, () -> t.probes().clear());
        assertThrows(NullPointerException.class, () -> new UnknownSizeSearch.Probe("x",0,0,0,null));
    }
}
