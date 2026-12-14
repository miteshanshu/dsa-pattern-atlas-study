package atlas.window;

import org.junit.jupiter.api.Test;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class FirstNegativeWindowTest {
    private static int[] direct(int[] a, int k) {
        if (k > a.length) return new int[0];
        int[] result = new int[a.length - k + 1];
        Arrays.fill(result, -1);
        for (int left = 0; left < result.length; left++) {
            for (int offset = 0; offset < k; offset++) {
                if (a[left + offset] < 0) { result[left] = left + offset; break; }
            }
        }
        return result;
    }
    private static void check(int[] a, int k) {
        int[] before = a.clone(), expected = direct(a, k);
        assertArrayEquals(expected, FirstNegativeWindow.indices(a, k));
        assertArrayEquals(expected, FirstNegativeWindow.scannedIndices(a, k));
        assertArrayEquals(expected, FirstNegativeWindow.cursorIndices(a, k));
        int[] expectedValues = Arrays.stream(expected).map(i -> i < 0 ? 0 : a[i]).toArray();
        assertArrayEquals(expectedValues, FirstNegativeWindow.values(a, k));
        FirstNegativeStream stream = new FirstNegativeStream(k);
        for (int right = 0; right < a.length; right++) {
            var result = stream.accept(a[right]);
            assertEquals(right + 1L, stream.count());
            assertTrue(stream.retainedCandidates() <= k);
            if (right < k - 1) assertTrue(result.isEmpty());
            else {
                var w = result.orElseThrow(); int left = right - k + 1;
                assertEquals(left, w.start()); assertEquals(right + 1L, w.endExclusive());
                assertEquals(expected[left], w.firstNegativeIndex());
                assertEquals(expectedValues[left], w.firstNegativeValue());
            }
        }
        assertArrayEquals(before, a);
    }

    @Test void earliestPositionIsNotMostNegativeOrLatest() {
        int[] a = {4, -2, -9, 0, 5, -3, 7};
        assertArrayEquals(new int[]{1, 1, 2, 5, 5}, FirstNegativeWindow.indices(a, 3));
        assertArrayEquals(new int[]{-2, -2, -9, -3, -3}, FirstNegativeWindow.values(a, 3));
        check(a, 3); check(new int[]{-2, -2, -9, -2, 0}, 2);
        check(new int[]{0, 0, -1, 0, -1}, 1); check(new int[]{-1, -2, -3}, 3);
    }

    @Test void validationEmptyAndNoMatchAreSeparate() {
        assertThrows(NullPointerException.class, () -> FirstNegativeWindow.indices(null, 1));
        assertThrows(NullPointerException.class, () -> FirstNegativeWindow.cursorIndices(null, 1));
        assertThrows(NullPointerException.class, () -> FirstNegativeWindow.scannedIndices(null, 1));
        assertThrows(NullPointerException.class, () -> FirstNegativeWindow.values(null, 1));
        assertThrows(IllegalArgumentException.class, () -> FirstNegativeWindow.indices(new int[0], 0));
        assertThrows(IllegalArgumentException.class, () -> FirstNegativeWindow.cursorIndices(new int[]{1}, -1));
        assertThrows(IllegalArgumentException.class, () -> FirstNegativeWindow.scannedIndices(new int[]{1}, 0));
        assertThrows(IllegalArgumentException.class, () -> new FirstNegativeStream(0));
        check(new int[0], 1); check(new int[]{-1}, 2); check(new int[]{1, 0}, Integer.MAX_VALUE);
        check(new int[]{0, 4, 8, 0}, 2);
        assertArrayEquals(new int[]{-1, -1, -1}, FirstNegativeWindow.indices(new int[]{0, 4, 8, 0}, 2));
    }

    @Test void randomSignedArraysAgreeWithDirectWitnessesAndStream() {
        Random r = new Random(10004);
        for (int trial = 0; trial < 4000; trial++) {
            int[] a = new int[r.nextInt(35)];
            for (int i = 0; i < a.length; i++) a[i] = trial % 2 == 0 ? r.nextInt() : r.nextInt(7) - 3;
            check(a, 1 + r.nextInt(a.length + 3));
        }
    }

    @Test void fullIntValuesNeverNeedAbsOrNegation() {
        check(new int[]{Integer.MIN_VALUE, 0, Integer.MAX_VALUE, -1, Integer.MIN_VALUE}, 2);
        check(new int[]{Integer.MIN_VALUE}, 1);
        int[] a = {-1, 0, -2}; int[] result = FirstNegativeWindow.indices(a, 2);
        result[0] = 99; assertEquals(0, FirstNegativeWindow.indices(a, 2)[0]);
    }

    @Test void longStreamsSeparateWarmupMissingAndStableAnswers() throws Exception {
        FirstNegativeStream s = new FirstNegativeStream(2);
        assertTrue(s.accept(0).isEmpty()); var empty = s.accept(4).orElseThrow();
        assertEquals(-1, empty.firstNegativeIndex()); assertEquals(0, empty.firstNegativeValue());
        var saved = s.accept(-7).orElseThrow(); s.accept(-9); s.accept(1);
        assertEquals(new FirstNegativeStream.WindowAnswer(1, 3, 2, -7), saved);
        Field count = FirstNegativeStream.class.getDeclaredField("count"); count.setAccessible(true);
        FirstNegativeStream edge = new FirstNegativeStream(1); count.setLong(edge, Long.MAX_VALUE - 1);
        assertEquals(Long.MAX_VALUE, edge.accept(-1).orElseThrow().endExclusive());
        assertThrows(IllegalStateException.class, () -> edge.accept(-2));
        assertEquals(Long.MAX_VALUE, edge.count()); assertEquals(1, edge.retainedCandidates());
    }

    @Test void answerRecordRejectsMalformedWitnessesButDoesNotClaimOptimality() {
        assertThrows(IllegalArgumentException.class, () -> new FirstNegativeStream.WindowAnswer(-1, 2, -1, 0));
        assertThrows(IllegalArgumentException.class, () -> new FirstNegativeStream.WindowAnswer(2, 2, -1, 0));
        assertThrows(IllegalArgumentException.class, () -> new FirstNegativeStream.WindowAnswer(0, 2, -1, -2));
        assertThrows(IllegalArgumentException.class, () -> new FirstNegativeStream.WindowAnswer(0, 2, 2, -2));
        assertThrows(IllegalArgumentException.class, () -> new FirstNegativeStream.WindowAnswer(0, 2, 0, 0));
        assertThrows(IllegalArgumentException.class, () -> new FirstNegativeStream.WindowAnswer(0, 2, -2, -1));
        assertEquals(1, new FirstNegativeStream.WindowAnswer(0, 2, 1, -2).firstNegativeIndex());
    }

    @Test void adversarialCandidateStorageAndCursorScansStayBounded() {
        int n = 100000, k = 50001; int[] a = new int[n]; Arrays.fill(a, -1);
        int[] answer = FirstNegativeWindow.indices(a, k);
        for (int i = 0; i < answer.length; i++) assertEquals(i, answer[i]);
        assertArrayEquals(answer, FirstNegativeWindow.cursorIndices(a, k));
        FirstNegativeStream stream = new FirstNegativeStream(k);
        for (int v : a) stream.accept(v);
        assertEquals(k, stream.retainedCandidates());
        for (int i = 0; i < k; i++) stream.accept(0);
        assertEquals(0, stream.retainedCandidates());
        Arrays.fill(a, 0); a[n - 1] = Integer.MIN_VALUE;
        int[] cursor = FirstNegativeWindow.cursorIndices(a, k);
        assertEquals(-1, cursor[0]); assertEquals(n - 1, cursor[cursor.length - 1]);
    }
}
