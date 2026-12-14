package atlas.atrecstack;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RecursiveStackTest {

    @Test
    void theLessonSequenceIsReversedByTheRecursion() {
        RecursiveStack stack = new RecursiveStack();
        for (int v : new int[]{1, 2, 3}) {
            stack.push(v);
        }
        assertEquals(3, stack.peek());
        stack.reverse();
        assertEquals(1, stack.peek());
        assertEquals(List.of(1, 2, 3), stack.snapshot());
        assertEquals(3, stack.size());
    }

    @Test
    void theLessonCostsSixPopsThreePlacementsAndDepthThree() {
        RecursiveStack stack = new RecursiveStack();
        for (int v : new int[]{1, 2, 3}) {
            stack.push(v);
        }
        stack.reverse();
        ReverseStats s = stack.stats();
        assertEquals(3, s.pushes());
        assertEquals(6, s.pops());
        assertEquals(3, s.placements());
        assertEquals(3, s.depth());
        assertEquals(3, s.size());
    }

    @Test
    void reversingTwiceGivesTheOriginalOrder() {
        RecursiveStack stack = new RecursiveStack();
        for (int v : new int[]{4, 7, 9, 1}) {
            stack.push(v);
        }
        List<Integer> before = stack.snapshot();
        stack.reverse();
        stack.reverse();
        assertEquals(before, stack.snapshot());
    }

    @Test
    void insertAtBottomPutsTheValueUnderEverythingElse() {
        RecursiveStack stack = new RecursiveStack();
        stack.push(2);
        stack.push(3);
        stack.insertAtBottom(1);
        assertEquals(List.of(3, 2, 1), stack.snapshot());
        assertEquals(3, stack.size());
    }

    @Test
    void theRecursionAgreesWithThePlainStackOnRandomSequences() {
        Random random = new Random(1523);
        for (int round = 0; round < 50; round++) {
            RecursiveStack stack = new RecursiveStack();
            StackSnapshot oracle = new StackSnapshot();
            int size = random.nextInt(9);
            for (int i = 0; i < size; i++) {
                int v = random.nextInt(100) - 50;
                stack.push(v);
                oracle.push(v);
            }
            stack.reverse();
            assertEquals(oracle.reversedContents(), stack.snapshot());
            assertEquals(oracle.size(), stack.size());
            if (!oracle.isEmpty()) {
                assertEquals(oracle.reversedContents().get(0), stack.peek());
            }
        }
    }

    @Test
    void anEmptyStackReversesToNothing() {
        RecursiveStack stack = new RecursiveStack();
        stack.reverse();
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
        assertEquals(List.of(), stack.snapshot());
    }

    @Test
    void anEmptyStackIsRefused() {
        RecursiveStack stack = new RecursiveStack();
        assertThrows(IllegalStateException.class, stack::pop);
        assertThrows(IllegalStateException.class, stack::peek);
        assertTrue(stack.isEmpty());
    }
}
