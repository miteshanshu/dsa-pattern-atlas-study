package atlas.atring;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Random;
import org.junit.jupiter.api.Test;

class RingQueueTest {
    @Test
    void theLessonWrapsTheTailBackToTheStart() {
        CircularQueue queue = new CircularQueue(4);
        for (int value : new int[] {10, 20, 30, 40}) {
            assertTrue(queue.offer(value));
        }
        assertEquals(0, queue.tail());
        assertEquals(0, queue.head());
        assertTrue(queue.isFull());
        assertFalse(queue.offer(50));
        assertEquals(10, queue.peek());
        assertEquals(10, queue.poll());
        assertEquals(1, queue.head());
        assertEquals(20, queue.poll());
        assertEquals(2, queue.head());
        assertTrue(queue.offer(50));
        assertEquals(1, queue.tail());
        assertEquals(3, queue.size());
        assertEquals(30, queue.peek());
    }

    @Test
    void theCountsRecordRefusalsPeeksAndTheOneWrap() {
        CircularQueue queue = new CircularQueue(4);
        for (int value : new int[] {10, 20, 30, 40}) {
            queue.offer(value);
        }
        queue.offer(50);
        queue.peek();
        queue.poll();
        queue.poll();
        queue.offer(50);
        queue.peek();
        RingStats stats = queue.stats();
        assertEquals(5, stats.accepted());
        assertEquals(1, stats.refused());
        assertEquals(2, stats.polls());
        assertEquals(2, stats.peeks());
        assertEquals(4, stats.peak());
        assertEquals(1, stats.wraps());
    }

    @Test
    void theThreeIndexMovesAgreeWithCountingByHand() {
        assertEquals(0, RingIndex.next(3, 4));
        assertEquals(2, RingIndex.step(3, 3, 4));
        assertEquals(3, RingIndex.distance(2, 1, 4));
        assertEquals(0, RingIndex.distance(2, 2, 4));
        assertEquals(2, RingIndex.wrapCount(3, 5, 4));
        assertEquals(0, RingIndex.wrapCount(0, 3, 4));
    }

    @Test
    void anEmptyRingRefusesToPollOrPeek() {
        CircularQueue queue = new CircularQueue(2);
        assertThrows(IllegalStateException.class, queue::poll);
        assertThrows(IllegalStateException.class, queue::peek);
        assertThrows(IllegalArgumentException.class, () -> new CircularQueue(0));
    }

    @Test
    void theRingAgreesWithAPlainDequeOnRandomScripts() {
        Random random = new Random(1603);
        for (int round = 0; round < 80; round++) {
            int capacity = 1 + random.nextInt(4);
            CircularQueue queue = new CircularQueue(capacity);
            Deque<Integer> oracle = new ArrayDeque<>();
            for (int step = 0; step < 60; step++) {
                if (oracle.size() < capacity && (oracle.isEmpty() || random.nextBoolean())) {
                    int value = random.nextInt(700);
                    assertTrue(queue.offer(value));
                    oracle.addLast(value);
                } else if (!oracle.isEmpty()) {
                    assertEquals(oracle.removeFirst(), queue.poll());
                } else {
                    assertFalse(queue.offer(random.nextInt(700)));
                }
                assertEquals(oracle.size(), queue.size());
                assertEquals(queue.isEmpty(), oracle.isEmpty());
                assertEquals(queue.isFull(), oracle.size() == capacity);
            }
        }
    }

    @Test
    void theHeadAndTheTailStayInsideTheBlock() {
        CircularQueue queue = new CircularQueue(3);
        for (int round = 0; round < 50; round++) {
            queue.offer(round);
            queue.offer(round + 100);
            assertTrue(queue.head() >= 0 && queue.head() < 3);
            assertTrue(queue.tail() >= 0 && queue.tail() < 3);
            queue.poll();
        }
        assertEquals(2, queue.size());
    }

    @Test
    void theOrderOutIsTheOrderInAcrossManyWraps() {
        CircularQueue queue = new CircularQueue(3);
        int next = 0;
        for (int round = 0; round < 30; round++) {
            queue.offer(next++);
            queue.offer(next++);
            queue.offer(next++);
            for (int i = 0; i < 3; i++) {
                assertEquals(next - 3 + i, queue.poll());
            }
        }
        assertTrue(queue.isEmpty());
    }

    @Test
    void theWrapsAreCountedOnlyWhenTheTailPassesTheEnd() {
        CircularQueue queue = new CircularQueue(2);
        queue.offer(1);
        queue.offer(2);
        assertEquals(1, queue.stats().wraps());
        queue.poll();
        queue.offer(3);
        assertEquals(1, queue.stats().wraps());
        queue.poll();
        queue.offer(4);
        assertEquals(2, queue.stats().wraps());
    }
}
