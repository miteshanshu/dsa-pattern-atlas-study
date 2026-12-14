package atlas.atmono;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class WindowMaxTest {

    private static final int[] LESSON = {1, 3, -1, -3, 5, 3, 6, 7};

    @Test
    void lessonMaximaAndCounters() {
        WindowMax sweep = new WindowMax(LESSON, 3);
        assertArrayEquals(new int[] {3, 3, 5, 5, 6, 7}, sweep.sweep());
        assertEquals("fed 8 offers 8 popsBack 7 popsFront 0 answers 6 peak 3", sweep.stats().toString());
        assertEquals(8, sweep.stats().offers());
        assertEquals(7, sweep.stats().popsBack());
        assertEquals(0, sweep.stats().popsFront());
        assertEquals(6, sweep.stats().answers());
        assertEquals(3, sweep.stats().peak());
    }

    @Test
    void fallingValuesExpireFromTheFront() {
        WindowMax sweep = new WindowMax(new int[] {5, 4, 3, 2, 1}, 2);
        assertArrayEquals(new int[] {5, 4, 3, 2}, sweep.sweep());
        assertEquals("fed 5 offers 5 popsBack 0 popsFront 3 answers 4 peak 3", sweep.stats().toString());
    }

    @Test
    void widthOneReturnsTheValues() {
        WindowMax sweep = new WindowMax(LESSON, 1);
        assertArrayEquals(LESSON, sweep.sweep());
        assertEquals("fed 8 offers 8 popsBack 4 popsFront 3 answers 8 peak 2", sweep.stats().toString());
    }

    @Test
    void widthOfTheWholeArrayReturnsOneMaximum() {
        WindowMax sweep = new WindowMax(LESSON, LESSON.length);
        assertArrayEquals(new int[] {7}, sweep.sweep());
        assertEquals(1, sweep.stats().answers());
    }

    @Test
    void agreesWithTheScanningOracle() {
        WindowMaxOracle oracle = new WindowMaxOracle();
        Random random = new Random(1611);
        for (int round = 0; round < 150; round++) {
            int length = 1 + random.nextInt(40);
            int[] values = new int[length];
            for (int i = 0; i < length; i++) {
                values[i] = random.nextInt(21) - 10;
            }
            int width = 1 + random.nextInt(length);
            WindowMax sweep = new WindowMax(values, width);
            assertArrayEquals(oracle.sweep(values, width), sweep.sweep(), "round " + round);
            WindowStats stats = sweep.stats();
            assertEquals(length, stats.offers());
            assertEquals(length - width + 1, stats.answers());
            assertTrue(stats.peak() <= width + 1);
        }
    }

    @Test
    void everyAnswerIsTheLargestOfItsWindow() {
        Random random = new Random(1612);
        for (int round = 0; round < 60; round++) {
            int length = 1 + random.nextInt(30);
            int[] values = new int[length];
            for (int i = 0; i < length; i++) {
                values[i] = random.nextInt(50);
            }
            int width = 1 + random.nextInt(length);
            int[] answers = new WindowMax(values, width).sweep();
            for (int start = 0; start < answers.length; start++) {
                int best = values[start];
                for (int i = start; i < start + width; i++) {
                    best = Math.max(best, values[i]);
                }
                assertEquals(best, answers[start], "round " + round + " start " + start);
            }
        }
    }

    @Test
    void lineGrowsAndKeepsBothEnds() {
        IndexDeque line = new IndexDeque(2);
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
        assertThrows(IllegalArgumentException.class, () -> new IndexDeque(0));
        assertThrows(IllegalArgumentException.class, () -> new WindowMax(LESSON, 0));
        assertThrows(IllegalArgumentException.class, () -> new WindowMax(LESSON, LESSON.length + 1));
        assertThrows(IllegalStateException.class, () -> new IndexDeque(2).removeLast());
        assertThrows(IllegalStateException.class, () -> new IndexDeque(2).removeFirst());
        assertThrows(IllegalStateException.class, () -> new IndexDeque(2).first());
        assertThrows(IllegalStateException.class, () -> new IndexDeque(2).last());
    }
}
