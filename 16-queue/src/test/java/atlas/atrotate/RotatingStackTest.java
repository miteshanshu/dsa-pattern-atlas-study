package atlas.atrotate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Random;
import org.junit.jupiter.api.Test;

class RotatingStackTest {

    @Test
    void lessonTrace() {
        RotatingStack stack = new RotatingStack(2);
        stack.push(1);
        stack.push(2);
        stack.push(3);
        assertEquals(3, stack.size());
        assertEquals("1 2 3", stack.line());
        assertEquals(0, stack.rotations());
        assertEquals(3, stack.peek());
        assertEquals(3, stack.rotations());
        assertEquals(3, stack.pop());
        assertEquals(2, stack.pop());
        assertEquals(1, stack.pop());
        assertTrue(stack.isEmpty());
        stack.push(4);
        stack.push(5);
        assertEquals(5, stack.pop());
        assertEquals(4, stack.pop());
        assertEquals("pushes 5 pops 5 peeks 1 rotations 7 peak 3", stack.stats().toString());
    }

    @Test
    void peekPutsTheValueBack() {
        RotatingStack stack = new RotatingStack(1);
        stack.push(7);
        stack.push(8);
        assertEquals(8, stack.peek());
        assertEquals(8, stack.peek());
        assertEquals(2, stack.size());
        assertEquals(8, stack.pop());
        assertEquals(7, stack.pop());
    }

    @Test
    void drainRotationsAreTriangular() {
        RotatingStack stack = new RotatingStack(1);
        for (int value = 1; value <= 5; value++) {
            stack.push(value);
        }
        StringBuilder order = new StringBuilder();
        while (!stack.isEmpty()) {
            order.append(stack.pop()).append(' ');
        }
        assertEquals("5 4 3 2 1", order.toString().trim());
        assertEquals(10, stack.rotations());
    }

    @Test
    void emptyOperationsRefuse() {
        RotatingStack stack = new RotatingStack(2);
        assertThrows(IllegalStateException.class, stack::pop);
        assertThrows(IllegalStateException.class, stack::peek);
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }

    @Test
    void capacityBelowOneIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new RotatingStack(0));
        assertThrows(IllegalArgumentException.class, () -> new IntQueue(0));
    }

    @Test
    void queueGrowsAndKeepsItsOrder() {
        IntQueue queue = new IntQueue(2);
        for (int value = 0; value < 40; value++) {
            queue.enqueue(value);
        }
        assertEquals(40, queue.size());
        assertEquals("enqueues 40 dequeues 0 peak 40", queue.stats());
        for (int value = 0; value < 40; value++) {
            assertEquals(value, queue.dequeue());
        }
        assertTrue(queue.isEmpty());
    }

    @Test
    void twoQueueStackAgreesOnTheLesson() {
        PairQueueStack pairs = new PairQueueStack(2);
        for (int value = 1; value <= 3; value++) {
            pairs.push(value);
        }
        assertEquals(3, pairs.moves());
        assertEquals(3, pairs.pop());
        assertEquals(2, pairs.pop());
        assertEquals(1, pairs.pop());
        pairs.push(4);
        pairs.push(5);
        assertEquals(4, pairs.moves());
        assertEquals(5, pairs.peek());
        assertEquals(5, pairs.pop());
        assertEquals(4, pairs.pop());
        assertEquals("pushes 5 pops 5 moves 4 peak 3", pairs.stats());
    }

    @Test
    void randomScriptsAgreeWithAPlainStack() {
        Random random = new Random(1607);
        for (int round = 0; round < 150; round++) {
            RotatingStack stack = new RotatingStack(1 + random.nextInt(3));
            Deque<Integer> oracle = new ArrayDeque<>();
            for (int step = 0; step < 60; step++) {
                int choice = random.nextInt(4);
                if (choice == 0 || oracle.isEmpty()) {
                    int value = random.nextInt(1000);
                    stack.push(value);
                    oracle.push(value);
                } else if (choice == 1) {
                    assertEquals(oracle.pop(), stack.pop());
                } else if (choice == 2) {
                    assertEquals(oracle.peek(), stack.peek());
                }
                assertEquals(oracle.size(), stack.size());
                assertEquals(oracle.isEmpty(), stack.isEmpty());
            }
            while (!oracle.isEmpty()) {
                assertEquals(oracle.pop(), stack.pop());
            }
            assertFalse(stack.isEmpty() && stack.size() != 0);
        }
    }
}
