package atlas.atreverse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ReverseTest {

    private static RingLine filled(int count) {
        RingLine line = new RingLine(2);
        for (int value = 1; value <= count; value++) {
            line.enqueue(value);
        }
        return line;
    }

    @Test
    void stackReversalLesson() {
        RingLine line = filled(5);
        assertEquals("1 2 3 4 5", line.line());
        StackReversal reversal = new StackReversal();
        reversal.reverse(line);
        assertEquals("5 4 3 2 1", line.line());
        assertEquals("enqueues 10 dequeues 5 peak 5", line.stats().toString());
        assertEquals(5, reversal.pushes());
        assertEquals(5, reversal.pops());
    }

    @Test
    void recursiveReversalLesson() {
        RingLine line = filled(5);
        RecursiveReversal reversal = new RecursiveReversal();
        reversal.reverse(line);
        assertEquals("5 4 3 2 1", line.line());
        assertEquals("enqueues 10 dequeues 5 peak 5", line.stats().toString());
        assertEquals(5, reversal.deepest());
    }

    @Test
    void bothWaysAgreeOnRandomLines() {
        Random random = new Random(1608);
        for (int round = 0; round < 150; round++) {
            int count = random.nextInt(12);
            List<Integer> values = new ArrayList<>();
            RingLine first = new RingLine(1);
            RingLine second = new RingLine(1);
            for (int i = 0; i < count; i++) {
                int value = random.nextInt(1000);
                values.add(value);
                first.enqueue(value);
                second.enqueue(value);
            }
            new StackReversal().reverse(first);
            new RecursiveReversal().reverse(second);
            Collections.reverse(values);
            assertEquals(first.line(), second.line());
            assertEquals(join(values), first.line());
        }
    }

    @Test
    void reversingTwiceRestoresTheOrder() {
        RingLine line = filled(6);
        String before = line.line();
        StackReversal reversal = new StackReversal();
        reversal.reverse(line);
        reversal.reverse(line);
        assertEquals(before, line.line());
    }

    @Test
    void emptyAndSingleValueLinesAreUnchanged() {
        RingLine empty = new RingLine(2);
        new StackReversal().reverse(empty);
        new RecursiveReversal().reverse(empty);
        assertTrue(empty.isEmpty());
        RingLine single = new RingLine(2);
        single.enqueue(9);
        new RecursiveReversal().reverse(single);
        assertEquals("9", single.line());
        assertEquals(1, single.size());
    }

    @Test
    void lineGrowsAndKeepsItsOrder() {
        RingLine line = new RingLine(2);
        for (int value = 0; value < 40; value++) {
            line.enqueue(value);
        }
        assertEquals("enqueues 40 dequeues 0 peak 40", line.stats().toString());
        for (int value = 0; value < 40; value++) {
            assertEquals(value, line.dequeue());
        }
    }

    @Test
    void emptyDequeueRefuses() {
        RingLine line = new RingLine(2);
        assertThrows(IllegalStateException.class, line::dequeue);
        assertThrows(IllegalStateException.class, line::front);
    }

    @Test
    void capacityBelowOneIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new RingLine(0));
    }

    private static String join(List<Integer> values) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < values.size(); i++) {
            if (i > 0) {
                out.append(' ');
            }
            out.append(values.get(i));
        }
        return out.toString();
    }
}
