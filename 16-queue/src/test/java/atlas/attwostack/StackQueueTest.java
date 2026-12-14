package atlas.attwostack;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class StackQueueTest {

    @Test
    void lessonTrace() {
        StackQueue queue = new StackQueue(2);
        queue.offer(1);
        queue.offer(2);
        queue.offer(3);
        assertEquals(3, queue.size());
        assertEquals("pushes 3 pops 0 peeks 0 peak 3", queue.inboxStats().toString());
        assertEquals(1, queue.poll());
        assertEquals(3, queue.transfers(), "the first poll turned three values over");
        queue.offer(4);
        assertEquals(2, queue.peek());
        assertEquals(3, queue.size());
        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            order.add(queue.poll());
        }
        assertEquals(List.of(2, 3, 4), order);
        assertEquals(4, queue.offers());
        assertEquals(4, queue.polls());
        assertEquals(1, queue.peeks());
        assertEquals(4, queue.transfers(), "each of the four values crossed the stacks once");
        assertEquals("pushes 4 pops 4 peeks 0 peak 3", queue.inboxStats().toString());
        assertEquals("pushes 4 pops 4 peeks 1 peak 3", queue.outboxStats().toString());
    }

    @Test
    void eachValueCrossesTheStacksOnce() {
        StackQueue queue = new StackQueue(2);
        for (int value = 0; value < 40; value++) {
            queue.offer(value);
        }
        for (int value = 0; value < 40; value++) {
            assertEquals(value, queue.poll());
        }
        assertEquals(40, queue.transfers(), "forty values moved once each");
        assertEquals(40, queue.offers());
        assertEquals(40, queue.polls());
    }

    @Test
    void peekDoesNotRemove() {
        StackQueue queue = new StackQueue(4);
        queue.offer(7);
        queue.offer(8);
        assertEquals(7, queue.peek());
        assertEquals(7, queue.peek());
        assertEquals(2, queue.size());
        assertEquals(7, queue.poll());
        assertEquals(8, queue.poll());
        assertTrue(queue.isEmpty());
    }

    @Test
    void outboxDrainsBeforeItRefills() {
        StackQueue queue = new StackQueue(4);
        queue.offer(1);
        queue.offer(2);
        assertEquals(1, queue.poll());
        assertEquals(2, queue.poll());
        assertEquals(2, queue.transfers(), "one transfer of two values");
        queue.offer(3);
        assertEquals(3, queue.poll());
        assertEquals(3, queue.transfers(), "the empty outbox refilled from one value");
    }

    @Test
    void emptyCallsRefuse() {
        StackQueue queue = new StackQueue(2);
        assertTrue(queue.isEmpty());
        assertThrows(IllegalStateException.class, queue::poll);
        assertThrows(IllegalStateException.class, queue::peek);
        queue.offer(5);
        assertEquals(5, queue.poll());
        assertTrue(queue.isEmpty());
        assertThrows(IllegalStateException.class, queue::poll);
    }

    @Test
    void capacityBelowOneIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new IntStack(0));
        assertThrows(IllegalArgumentException.class, () -> new StackQueue(0));
    }

    @Test
    void randomScriptsMatchTheLibraryQueue() {
        Random random = new Random(1606);
        for (int round = 0; round < 150; round++) {
            StackQueue queue = new StackQueue(1 + random.nextInt(4));
            StackQueueOracle oracle = new StackQueueOracle();
            for (int step = 0; step < 60; step++) {
                int choice = random.nextInt(4);
                if (choice == 0) {
                    int value = random.nextInt(900);
                    queue.offer(value);
                    oracle.offer(value);
                } else if (choice == 1 && !oracle.isEmpty()) {
                    assertEquals(oracle.poll(), queue.poll(), "poll " + round);
                } else if (choice == 2 && !oracle.isEmpty()) {
                    assertEquals(oracle.peek(), queue.peek(), "peek " + round);
                }
                assertEquals(oracle.size(), queue.size(), "size " + round);
                assertEquals(oracle.isEmpty(), queue.isEmpty(), "empty " + round);
            }
            while (!oracle.isEmpty()) {
                assertEquals(oracle.poll(), queue.poll());
            }
            assertEquals(queue.offers(), queue.transfers(), "every offer crossed once by the end");
        }
    }

    @Test
    void blockGrowsWithoutLosingOrder() {
        IntStack stack = new IntStack(1);
        Deque<Integer> model = new ArrayDeque<>();
        for (int value = 0; value < 20; value++) {
            stack.push(value);
            model.push(value);
        }
        assertEquals(32, stack.capacity(), "one cell doubled five times to hold twenty");
        assertEquals(20, stack.size());
        while (!model.isEmpty()) {
            assertEquals(model.pop(), stack.pop());
        }
        assertEquals("pushes 20 pops 20 peeks 0 peak 20", stack.stats().toString());
    }
}
