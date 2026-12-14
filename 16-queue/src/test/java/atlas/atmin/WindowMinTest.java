package atlas.atmin;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class WindowMinTest {

    private static final int[] LESSON = {1, 3, -1, -3, 5, 3, 6, 7};

    @Test
    void lessonMinimaAndCounters() {
        WindowMin sweep = new WindowMin(LESSON, 3);
        assertArrayEquals(new int[] {-1, -3, -3, -3, 3, 3}, sweep.sweep());
        assertEquals("fed 8 offers 8 popsBack 4 popsFront 1 answers 6 peak 3", sweep.stats().toString());
        assertEquals(8, sweep.stats().offers());
        assertEquals(4, sweep.stats().popsBack());
        assertEquals(1, sweep.stats().popsFront());
        assertEquals(6, sweep.stats().answers());
        assertEquals(3, sweep.stats().peak());
    }

    @Test
    void risingValuesExpireFromTheFront() {
        WindowMin sweep = new WindowMin(new int[] {1, 2, 3, 4, 5}, 2);
        assertArrayEquals(new int[] {1, 2, 3, 4}, sweep.sweep());
        assertEquals("fed 5 offers 5 popsBack 0 popsFront 3 answers 4 peak 3", sweep.stats().toString());
    }

    @Test
    void widthOneReturnsTheValues() {
        WindowMin sweep = new WindowMin(LESSON, 1);
        assertArrayEquals(LESSON, sweep.sweep());
        assertEquals(8, sweep.stats().answers());
        assertEquals(8, sweep.stats().offers());
    }

    @Test
    void widthOfTheWholeArrayReturnsOneMinimum() {
        WindowMin sweep = new WindowMin(LESSON, LESSON.length);
        assertArrayEquals(new int[] {-3}, sweep.sweep());
        assertEquals(1, sweep.stats().answers());
    }

    @Test
    void agreesWithTheScanningOracle() {
        WindowMinOracle oracle = new WindowMinOracle();
        Random random = new Random(1612);
        for (int round = 0; round < 150; round++) {
            int length = 1 + random.nextInt(40);
            int[] values = new int[length];
            for (int i = 0; i < length; i++) {
                values[i] = random.nextInt(21) - 10;
            }
            int width = 1 + random.nextInt(length);
            WindowMin sweep = new WindowMin(values, width);
            assertArrayEquals(oracle.sweep(values, width), sweep.sweep(), "round " + round);
            MinStats stats = sweep.stats();
            assertEquals(length, stats.offers());
            assertEquals(length - width + 1, stats.answers());
            assertTrue(stats.peak() <= width + 1);
        }
    }

    @Test
    void everyAnswerIsTheSmallestOfItsWindow() {
        Random random = new Random(1613);
        for (int round = 0; round < 60; round++) {
            int length = 1 + random.nextInt(30);
            int[] values = new int[length];
            for (int i = 0; i < length; i++) {
                values[i] = random.nextInt(50);
            }
            int width = 1 + random.nextInt(length);
            int[] answers = new WindowMin(values, width).sweep();
            for (int start = 0; start < answers.length; start++) {
                int best = values[start];
                for (int i = start; i < start + width; i++) {
                    best = Math.min(best, values[i]);
                }
                assertEquals(best, answers[start], "round " + round + " start " + start);
            }
        }
    }

    @Test
    void ringGrowsAndKeepsBothEnds() {
        IndexRing line = new IndexRing(2);
        for (int value = 0; value < 40; value++) {
            line.addLast(value);
        }
        assertEquals(40, line.size());
        assertEquals(40, line.pushes());
        assertEquals(40, line.peak());
        assertEquals(0, line.first());
        assertEquals(39, line.last());
        for (int value = 39; value >= 20; value--) {
            assertEquals(value, line.removeLast());
        }
        for (int value = 0; value < 20; value++) {
            assertEquals(value, line.removeFirst());
        }
        assertEquals(20, line.popsBack());
        assertEquals(20, line.popsFront());
        assertTrue(line.isEmpty());
    }

    @Test
    void badInputsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> new IndexRing(0));
        assertThrows(IllegalArgumentException.class, () -> new WindowMin(LESSON, 0));
        assertThrows(IllegalArgumentException.class, () -> new WindowMin(LESSON, LESSON.length + 1));
        assertThrows(IllegalStateException.class, () -> new IndexRing(2).removeLast());
        assertThrows(IllegalStateException.class, () -> new IndexRing(2).removeFirst());
        assertThrows(IllegalStateException.class, () -> new IndexRing(2).first());
        assertThrows(IllegalStateException.class, () -> new IndexRing(2).last());
    }
}
