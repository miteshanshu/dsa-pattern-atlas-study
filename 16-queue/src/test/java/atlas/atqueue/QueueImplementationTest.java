package atlas.atqueue;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Random;
import org.junit.jupiter.api.Test;

class QueueImplementationTest {
    @Test
    void theLessonOffersPeekAndPollsInArrivalOrder() {
        ArrayQueue array = new ArrayQueue(2);
        NodeQueue chain = new NodeQueue();
        int[] lesson = {4, 8, 15};
        for (int value : lesson) {
            array.offer(value);
            chain.offer(value);
        }
        assertEquals(4, array.peek());
        assertEquals(4, chain.peek());
        assertEquals(4, array.poll());
        assertEquals(4, chain.poll());
        assertEquals(8, array.poll());
        assertEquals(8, chain.poll());
        assertEquals(15, array.poll());
        assertEquals(15, chain.poll());
        assertTrue(array.isEmpty());
        assertTrue(chain.isEmpty());
    }

    @Test
    void theCountsRecordEveryOfferAndPoll() {
        ArrayQueue array = new ArrayQueue(2);
        NodeQueue chain = new NodeQueue();
        for (int value = 1; value <= 3; value++) {
            array.offer(value);
            chain.offer(value);
        }
        array.poll();
        chain.poll();
        assertEquals(3, array.stats().offers());
        assertEquals(1, array.stats().polls());
        assertEquals(3, array.stats().peak());
        assertEquals(3, chain.stats().offers());
        assertEquals(1, chain.stats().polls());
        assertEquals(3, chain.stats().peak());
    }

    @Test
    void theCircularArrayWrapsAndGrowsOnceTheBlockFills() {
        ArrayQueue array = new ArrayQueue(2);
        array.offer(1);
        array.offer(2);
        assertEquals(2, array.capacity());
        assertEquals(1, array.poll());
        array.offer(3);
        array.offer(4);
        assertEquals(4, array.capacity());
        assertEquals(2, array.poll());
        assertEquals(3, array.poll());
        assertEquals(4, array.poll());
    }

    @Test
    void anEmptyQueueRefusesToPollOrPeek() {
        ArrayQueue array = new ArrayQueue(1);
        NodeQueue chain = new NodeQueue();
        assertThrows(IllegalStateException.class, array::poll);
        assertThrows(IllegalStateException.class, array::peek);
        assertThrows(IllegalStateException.class, chain::poll);
        assertThrows(IllegalStateException.class, chain::peek);
    }

    @Test
    void aSingleValueIsOfferedAndPolledOnce() {
        ArrayQueue array = new ArrayQueue(1);
        NodeQueue chain = new NodeQueue();
        array.offer(9);
        chain.offer(9);
        assertEquals(1, array.size());
        assertEquals(1, chain.size());
        assertEquals(9, array.poll());
        assertEquals(9, chain.poll());
        assertTrue(array.isEmpty());
        assertTrue(chain.isEmpty());
    }

    @Test
    void bothFormsAgreeWithAPlainDequeOnRandomOperations() {
        Random random = new Random(1601);
        for (int round = 0; round < 60; round++) {
            ArrayQueue array = new ArrayQueue(1 + random.nextInt(4));
            NodeQueue chain = new NodeQueue();
            Deque<Integer> oracle = new ArrayDeque<>();
            for (int step = 0; step < 60; step++) {
                if (oracle.isEmpty() || random.nextBoolean()) {
                    int value = random.nextInt(1000);
                    array.offer(value);
                    chain.offer(value);
                    oracle.addLast(value);
                } else {
                    int expected = oracle.removeFirst();
                    assertEquals(expected, array.poll());
                    assertEquals(expected, chain.poll());
                }
                assertEquals(oracle.size(), array.size());
                assertEquals(oracle.size(), chain.size());
            }
        }
    }

    @Test
    void theOrderOutIsTheOrderIn() {
        ArrayQueue array = new ArrayQueue(3);
        NodeQueue chain = new NodeQueue();
        for (int value = 1; value <= 100; value++) {
            array.offer(value);
            chain.offer(value);
        }
        for (int value = 1; value <= 100; value++) {
            assertEquals(value, array.poll());
            assertEquals(value, chain.poll());
        }
        assertTrue(array.isEmpty());
        assertTrue(chain.isEmpty());
    }

    @Test
    void thePeakSizeIsTheLargestTheQueueEverGot() {
        ArrayQueue array = new ArrayQueue(2);
        for (int value = 1; value <= 5; value++) {
            array.offer(value);
        }
        array.poll();
        array.poll();
        array.poll();
        array.poll();
        assertEquals(5, array.stats().peak());
        assertEquals(5, array.stats().offers());
        assertEquals(4, array.stats().polls());
    }
}
