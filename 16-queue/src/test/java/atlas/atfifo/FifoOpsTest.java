package atlas.atfifo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Random;
import org.junit.jupiter.api.Test;

class FifoOpsTest {
    @Test
    void theLessonKeepsFirstInFirstOut() {
        FifoQueue queue = new FifoQueue(3);
        FifoOracle oracle = new FifoOracle();
        for (int value : new int[] {5, 9, 2}) {
            assertTrue(queue.offer(value));
            oracle.offer(value);
        }
        assertEquals(5, queue.peek());
        assertEquals(5, queue.poll());
        assertEquals(9, queue.poll());
        assertTrue(queue.offer(7));
        assertEquals(2, queue.peek());
        assertEquals(2, queue.poll());
        assertEquals(7, queue.poll());
        assertTrue(queue.isEmpty());
    }

    @Test
    void aFullQueueRefusesAnOfferInsteadOfGrowing() {
        FifoQueue queue = new FifoQueue(3);
        assertTrue(queue.offer(1));
        assertTrue(queue.offer(2));
        assertTrue(queue.offer(3));
        assertFalse(queue.offer(4));
        assertEquals(3, queue.size());
        assertEquals(3, queue.capacity());
        assertEquals(1, queue.stats().refused());
        assertEquals(3, queue.stats().accepted());
    }

    @Test
    void aFreedCellIsReusedAfterTheWrap() {
        FifoQueue queue = new FifoQueue(2);
        queue.offer(1);
        queue.offer(2);
        assertEquals(1, queue.poll());
        assertTrue(queue.offer(3));
        assertEquals(2, queue.poll());
        assertEquals(3, queue.poll());
        assertTrue(queue.isEmpty());
    }

    @Test
    void anEmptyQueueRefusesToPollOrPeek() {
        FifoQueue queue = new FifoQueue(2);
        assertThrows(IllegalStateException.class, queue::poll);
        assertThrows(IllegalStateException.class, queue::peek);
        assertThrows(IllegalArgumentException.class, () -> new FifoQueue(0));
    }

    @Test
    void theCountsRecordEveryOperationAndItsAnswer() {
        FifoQueue queue = new FifoQueue(3);
        for (int value : new int[] {5, 9, 2}) {
            queue.offer(value);
        }
        queue.offer(11);
        queue.peek();
        queue.poll();
        queue.poll();
        queue.offer(7);
        queue.peek();
        queue.poll();
        queue.poll();
        FifoStats stats = queue.stats();
        assertEquals(4, stats.accepted());
        assertEquals(1, stats.refused());
        assertEquals(4, stats.polls());
        assertEquals(2, stats.peeks());
        assertEquals(3, stats.peak());
    }

    @Test
    void thePeakIsTheLargestTheQueueEverGot() {
        FifoQueue queue = new FifoQueue(5);
        queue.offer(1);
        queue.offer(2);
        queue.offer(3);
        queue.offer(4);
        queue.poll();
        queue.poll();
        queue.poll();
        assertEquals(4, queue.stats().peak());
        assertEquals(1, queue.size());
    }

    @Test
    void theRingAgreesWithAPlainDequeOnRandomScripts() {
        Random random = new Random(1602);
        for (int round = 0; round < 80; round++) {
            int capacity = 1 + random.nextInt(4);
            FifoQueue queue = new FifoQueue(capacity);
            Deque<Integer> oracle = new ArrayDeque<>();
            for (int step = 0; step < 60; step++) {
                if (oracle.size() < capacity && (oracle.isEmpty() || random.nextBoolean())) {
                    int value = random.nextInt(900);
                    assertTrue(queue.offer(value));
                    oracle.addLast(value);
                } else if (!oracle.isEmpty()) {
                    assertEquals(oracle.removeFirst(), queue.poll());
                } else {
                    assertFalse(queue.offer(random.nextInt(900)));
                }
                assertEquals(oracle.size(), queue.size());
            }
        }
    }

    @Test
    void theOrderOutIsTheOrderInAcrossAWrap() {
        FifoQueue queue = new FifoQueue(3);
        int next = 0;
        for (int round = 0; round < 40; round++) {
            queue.offer(next++);
            queue.offer(next++);
            queue.offer(next++);
            assertEquals(3, queue.size());
            for (int i = 0; i < 3; i++) {
                assertEquals(next - 3 + i, queue.poll());
            }
        }
        assertTrue(queue.isEmpty());
    }
}
