package atlas.atdeque;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Random;
import org.junit.jupiter.api.Test;

class DequeRingTest {
    @Test
    void theLessonUsesBothEnds() {
        RingDeque deque = new RingDeque(4);
        assertTrue(deque.addLast(1));
        assertTrue(deque.addLast(2));
        assertTrue(deque.addFirst(0));
        assertTrue(deque.addFirst(9));
        assertEquals(9, deque.peekFirst());
        assertEquals(2, deque.peekLast());
        assertEquals(4, deque.size());
        assertTrue(deque.isFull());
        assertFalse(deque.addLast(5));
        assertEquals(2, deque.pollLast());
        assertTrue(deque.addLast(5));
        assertEquals(4, deque.size());
        assertEquals(9, deque.pollFirst());
        assertEquals(5, deque.peekLast());
    }

    @Test
    void theCountsSeparateTheTwoEnds() {
        RingDeque deque = new RingDeque(4);
        deque.addLast(1);
        deque.addLast(2);
        deque.addFirst(0);
        deque.addFirst(9);
        deque.addLast(5);
        deque.pollLast();
        deque.pollFirst();
        DequeStats stats = deque.stats();
        assertEquals(2, stats.frontWrites());
        assertEquals(2, stats.backWrites());
        assertEquals(1, stats.frontRemovals());
        assertEquals(1, stats.backRemovals());
        assertEquals(1, stats.refused());
        assertEquals(4, stats.peak());
    }

    @Test
    void aFrontWriteWrapsBackwardsPastZero() {
        RingDeque deque = new RingDeque(3);
        assertTrue(deque.addFirst(1));
        assertEquals(2, deque.head());
        assertTrue(deque.addFirst(2));
        assertEquals(1, deque.head());
        assertTrue(deque.addFirst(3));
        assertEquals(0, deque.head());
        assertTrue(deque.isFull());
        assertEquals(3, deque.peekFirst());
        assertEquals(1, deque.peekLast());
    }

    @Test
    void anEmptyDequeRefusesEveryReadAndRemoval() {
        RingDeque deque = new RingDeque(2);
        assertThrows(IllegalStateException.class, deque::pollFirst);
        assertThrows(IllegalStateException.class, deque::pollLast);
        assertThrows(IllegalStateException.class, deque::peekFirst);
        assertThrows(IllegalStateException.class, deque::peekLast);
        assertThrows(IllegalArgumentException.class, () -> new RingDeque(0));
    }

    @Test
    void theDequeAgreesWithAPlainDequeOnRandomScripts() {
        Random random = new Random(1604);
        for (int round = 0; round < 80; round++) {
            int capacity = 1 + random.nextInt(4);
            RingDeque ring = new RingDeque(capacity);
            Deque<Integer> oracle = new ArrayDeque<>();
            for (int step = 0; step < 60; step++) {
                int choice = random.nextInt(6);
                int value = random.nextInt(700);
                if (choice == 0) {
                    boolean took = oracle.size() < capacity;
                    if (took) {
                        oracle.addFirst(value);
                    }
                    assertEquals(took, ring.addFirst(value));
                } else if (choice == 1) {
                    boolean took = oracle.size() < capacity;
                    if (took) {
                        oracle.addLast(value);
                    }
                    assertEquals(took, ring.addLast(value));
                } else if (choice == 2 && !oracle.isEmpty()) {
                    assertEquals(oracle.removeFirst(), ring.pollFirst());
                } else if (choice == 3 && !oracle.isEmpty()) {
                    assertEquals(oracle.removeLast(), ring.pollLast());
                } else if (choice == 4 && !oracle.isEmpty()) {
                    assertEquals(oracle.peekFirst(), ring.peekFirst());
                } else if (choice == 5 && !oracle.isEmpty()) {
                    assertEquals(oracle.peekLast(), ring.peekLast());
                }
                assertEquals(oracle.size(), ring.size());
                assertEquals(oracle.isEmpty(), ring.isEmpty());
            }
        }
    }

    @Test
    void aSingleValueCanBeWrittenAtEitherEnd() {
        RingDeque deque = new RingDeque(2);
        deque.addFirst(7);
        assertEquals(7, deque.peekFirst());
        assertEquals(7, deque.peekLast());
        assertEquals(7, deque.pollLast());
        assertTrue(deque.isEmpty());
        deque.addLast(8);
        assertEquals(8, deque.peekFirst());
        assertEquals(8, deque.pollFirst());
        assertTrue(deque.isEmpty());
    }

    @Test
    void theOrderOutOfTheBackIsTheReverseOfTheOrderIn() {
        RingDeque deque = new RingDeque(5);
        for (int value = 1; value <= 5; value++) {
            deque.addLast(value);
        }
        for (int value = 5; value >= 1; value--) {
            assertEquals(value, deque.pollLast());
        }
        assertTrue(deque.isEmpty());
    }

    @Test
    void theHeadAndTheTailStayInsideTheBlock() {
        RingDeque deque = new RingDeque(3);
        for (int round = 0; round < 40; round++) {
            deque.addFirst(round);
            deque.addLast(round + 100);
            deque.pollFirst();
            assertTrue(deque.head() >= 0 && deque.head() < 3);
            assertTrue(deque.tail() >= 0 && deque.tail() < 3);
        }
        assertEquals(2, deque.size());
    }
}
