package atlas.window;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Random;
import atlas.window.UniqueTokenWindow.Range;

class UniqueTokenWindowTest {
    private Range pairOracle(int[] a) {
        Range best = new Range(0, 0);
        for (int left = 0; left < a.length; left++) {
            for (int end = left + 1; end <= a.length; end++) {
                boolean valid = true;
                for (int i = left; i < end; i++) {
                    for (int j = i + 1; j < end; j++) if (a[i] == a[j]) valid = false;
                }
                if (valid && end - left > best.length()) best = new Range(left, end);
            }
        }
        return best;
    }

    private void check(int[] a) {
        int[] copy = a.clone();
        Range want = pairOracle(a);
        assertEquals(want, UniqueTokenWindow.quadratic(a));
        assertEquals(want, UniqueTokenWindow.bySet(a));
        assertEquals(want, UniqueTokenWindow.byLastSeen(a));
        assertArrayEquals(copy, a);
        var rows = UniqueTokenWindow.trace(a, a.length);
        assertEquals(a.length, rows.size());
        int previousLeft = 0;
        for (int r = 0; r < a.length; r++) {
            var row = rows.get(r);
            assertEquals(r, row.right());
            assertEquals(a[r], row.incoming());
            assertEquals(previousLeft, row.leftBefore());
            assertTrue(row.leftAfter() >= previousLeft);
            int seen = -1;
            for (int j = 0; j < r; j++) if (a[j] == a[r]) seen = j;
            assertEquals(seen, row.previous());
            int earliest = 0;
            for (int i = 0; i <= r; i++) {
                for (int j = i + 1; j <= r; j++) if (a[i] == a[j]) earliest = Math.max(earliest, i + 1);
            }
            assertEquals(earliest, row.leftAfter());
            assertEquals(pairOracle(java.util.Arrays.copyOf(a, r + 1)), row.best());
            previousLeft = row.leftAfter();
        }
    }

    @Test void exactRepairStaleOccurrenceAndEarliestTies() {
        check(new int[]{1, 2, 2, 1});
        check(new int[]{1, 2, 3, 2});
        check(new int[]{9, 4, 6, 4, 9, 7, 6, 8});
        check(new int[]{7, 7, 7});
        check(new int[]{Integer.MIN_VALUE, 0, Integer.MAX_VALUE, Integer.MIN_VALUE});
        assertEquals(new Range(0, 2), UniqueTokenWindow.byLastSeen(new int[]{1, 2, 2, 1}));
    }

    @Test void exhaustiveSmallTokenListsAndRandomInputs() {
        for (int n = 0, states = 1; n <= 7; n++, states *= 3) {
            for (int code = 0; code < states; code++) {
                int[] a = new int[n]; int value = code;
                for (int i = 0; i < n; i++, value /= 3) a[i] = value % 3 - 1;
                check(a);
            }
        }
        Random random = new Random(1008);
        for (int trial = 0; trial < 500; trial++) {
            int[] a = new int[random.nextInt(13)];
            for (int i = 0; i < a.length; i++) a[i] = random.nextInt(7) - 3;
            check(a);
        }
    }

    @Test void traceCapDoesNotMutateOrExposeMutableHistory() {
        int[] a = {1, 2, 1, 3, 4};
        var one = UniqueTokenWindow.trace(a, 1);
        assertEquals(1, one.size());
        assertTrue(UniqueTokenWindow.trace(a, 0).isEmpty());
        a[0] = 90;
        assertEquals(1, one.get(0).incoming());
        assertThrows(UnsupportedOperationException.class, () -> one.clear());
        assertThrows(IllegalArgumentException.class, () -> UniqueTokenWindow.trace(a, -1));
        assertThrows(NullPointerException.class, () -> UniqueTokenWindow.bySet(null));
        assertThrows(NullPointerException.class, () -> UniqueTokenWindow.byLastSeen(null));
        assertThrows(NullPointerException.class, () -> UniqueTokenWindow.quadratic(null));
        assertThrows(NullPointerException.class, () -> UniqueTokenWindow.trace(null, 0));
        assertThrows(IllegalArgumentException.class, () -> new Range(-1, 2));
        assertThrows(IllegalArgumentException.class, () -> new Range(3, 2));
        assertThrows(IllegalArgumentException.class, () -> new UniqueTokenWindow.Step(0, 1, 0, 0, 0, new Range(0, 1)));
    }

    @Test void scalarValuesAndOriginalUtf16Boundaries() {
        String text = "a\uD83D\uDE42b\uD83D\uDE42c";
        var r = UniqueTokenWindow.codePoints(text);
        assertEquals(new Range(0, 3), r.tokens());
        assertEquals(new Range(0, 4), r.utf16());
        assertEquals("a\uD83D\uDE42b", text.substring(r.utf16().start(), r.utf16().end()));
        assertEquals(new Range(0, 0), UniqueTokenWindow.codePoints("").utf16());
        assertEquals(2, UniqueTokenWindow.codePoints("e\u0301").tokens().length());
        assertEquals(3, UniqueTokenWindow.codePoints("\u00E9e\u0301").tokens().length());
        assertThrows(IllegalArgumentException.class, () -> UniqueTokenWindow.codePoints("abc\uD800"));
        assertThrows(IllegalArgumentException.class, () -> UniqueTokenWindow.codePoints("\uDC00a"));
        assertThrows(IllegalArgumentException.class, () -> UniqueTokenWindow.codePoints("\uD800x"));
        assertThrows(NullPointerException.class, () -> UniqueTokenWindow.codePoints(null));
        assertThrows(IllegalArgumentException.class, () -> new UniqueTokenWindow.TextRange(new Range(0, 2), new Range(0, 1)));
    }

    @Test void scalarProjectionMatchesIndependentBoundaryTable() {
        Random random = new Random(708);
        int[] alphabet = {0, 65, 0x301, 0xE9, 0x1F642, 0x1F643, 0x10FFFF};
        for (int t = 0; t < 1500; t++) {
            int[] a = new int[random.nextInt(12)];
            StringBuilder text = new StringBuilder(); int[] boundaries = new int[a.length + 1];
            for (int i = 0; i < a.length; i++) {
                boundaries[i] = text.length(); a[i] = alphabet[random.nextInt(alphabet.length)]; text.appendCodePoint(a[i]);
            }
            boundaries[a.length] = text.length();
            Range want = pairOracle(a); var got = UniqueTokenWindow.codePoints(text.toString());
            assertEquals(want, got.tokens());
            assertEquals(new Range(boundaries[want.start()], boundaries[want.end()]), got.utf16());
        }
    }
}
