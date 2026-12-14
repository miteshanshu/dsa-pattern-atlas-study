package atlas.atstackq;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StackQueueTest {

    @Test
    void theLessonSequencePopsAndTopsInStackOrder() {
        OneQueueStack one = new OneQueueStack();
        TwoQueueStack two = new TwoQueueStack();
        for (int v : new int[]{1, 2, 3}) {
            one.push(v);
            two.push(v);
        }
        assertEquals(3, one.pop());
        assertEquals(3, two.pop());
        assertEquals(2, one.top());
        assertEquals(2, two.top());
        assertEquals(2, one.stats().size());
        assertEquals(2, two.stats().size());
    }

    @Test
    void theOneQueueFormPaysThreeRotationsForTheLesson() {
        OneQueueStack one = new OneQueueStack();
        for (int v : new int[]{1, 2, 3}) {
            one.push(v);
        }
        one.pop();
        one.top();
        QueueStats s = one.stats();
        assertEquals(3, s.pushes());
        assertEquals(1, s.pops());
        assertEquals(3, s.rotations());
        assertEquals(2, s.size());
    }

    @Test
    void theTwoQueueFormPaysThreeMovesForTheLesson() {
        TwoQueueStack two = new TwoQueueStack();
        for (int v : new int[]{1, 2, 3}) {
            two.push(v);
        }
        two.pop();
        QueueStats s = two.stats();
        assertEquals(3, s.pushes());
        assertEquals(1, s.pops());
        assertEquals(3, s.rotations());
        assertEquals(2, s.size());
    }

    @Test
    void bothFormsFollowThePlainStackOnMixedOperations() {
        Random random = new Random(225);
        for (int round = 0; round < 40; round++) {
            OneQueueStack one = new OneQueueStack();
            TwoQueueStack two = new TwoQueueStack();
            StackQueueOracle oracle = new StackQueueOracle();
            for (int step = 0; step < 30; step++) {
                int op = random.nextInt(10);
                if (op < 6 || oracle.empty()) {
                    int v = random.nextInt(50) - 25;
                    one.push(v);
                    two.push(v);
                    oracle.push(v);
                } else if (op < 9) {
                    int expected = oracle.pop();
                    assertEquals(expected, one.pop());
                    assertEquals(expected, two.pop());
                } else {
                    int expected = oracle.top();
                    assertEquals(expected, one.top());
                    assertEquals(expected, two.top());
                }
                assertEquals(oracle.empty(), one.empty());
                assertEquals(oracle.empty(), two.empty());
            }
        }
    }

    @Test
    void aSingleValueComesBackFromBothForms() {
        OneQueueStack one = new OneQueueStack();
        TwoQueueStack two = new TwoQueueStack();
        one.push(8);
        two.push(8);
        assertEquals(8, one.top());
        assertEquals(8, two.top());
        assertEquals(8, one.pop());
        assertEquals(8, two.pop());
        assertTrue(one.empty());
        assertTrue(two.empty());
    }

    @Test
    void anEmptyStackIsRefused() {
        assertThrows(IllegalStateException.class, () -> new OneQueueStack().pop());
        assertThrows(IllegalStateException.class, () -> new OneQueueStack().top());
        assertThrows(IllegalStateException.class, () -> new TwoQueueStack().pop());
        assertThrows(IllegalStateException.class, () -> new TwoQueueStack().top());
        assertTrue(new OneQueueStack().empty());
        assertTrue(new TwoQueueStack().empty());
    }

    @Test
    void theOneQueueFormKeepsItsSizeAfterATop() {
        OneQueueStack one = new OneQueueStack();
        one.push(4);
        one.push(5);
        assertEquals(5, one.top());
        assertEquals(2, one.stats().size());
        assertEquals(5, one.pop());
        assertEquals(4, one.pop());
        assertTrue(one.empty());
    }
}
