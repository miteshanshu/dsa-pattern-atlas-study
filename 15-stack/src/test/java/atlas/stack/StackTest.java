package atlas.stack;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class StackTest {
    @Test
    void bothImplementationsGiveTheSameAnswersOnTheLesson() {
        int[] expected = StackOracle.answers(StackDemo.lesson());
        StackRoutes routes = new StackRoutes();
        assertArrayEquals(expected, routes.array(2, StackDemo.lesson()));
        assertArrayEquals(expected, routes.linked(StackDemo.lesson()));
        assertArrayEquals(new int[] {5, 4}, expected);
    }

    @Test
    void bothImplementationsHoldTheSameContentsAfterTheLesson() {
        List<Integer> expected = StackOracle.contents(StackDemo.lesson());
        assertEquals(List.of(3, 4, 6), expected);
        ArrayStack array = new ArrayStack(2);
        NodeStack linked = new NodeStack();
        for (int op : StackDemo.lesson()) {
            if (op > 0) {
                array.push(op);
                linked.push(op);
            } else if (op == 0) {
                array.pop();
                linked.pop();
            } else {
                assertEquals(array.peek(), linked.peek());
            }
        }
        assertEquals("3 4 6", array.contents());
        assertEquals("3 4 6", linked.contents());
        assertEquals(3, array.size());
        assertEquals(3, linked.size());
    }

    @Test
    void theArrayPaysAGrowthAndTwoCopiesOnTheLesson() {
        StackRoutes routes = new StackRoutes();
        routes.array(2, StackDemo.lesson());
        assertEquals(4, routes.writes());
        assertEquals(2, routes.copies());
        assertEquals(1, routes.grows());
        assertEquals(4, routes.remembered());
    }

    @Test
    void theLinkedStackPaysTwoWritesPerPushAndOnePerPop() {
        StackRoutes routes = new StackRoutes();
        routes.linked(StackDemo.lesson());
        assertEquals(9, routes.writes());
        assertEquals(4, routes.remembered());
    }

    @Test
    void aHundredPushesAndPopsCostMoreToCopyThanToPush() {
        StackRoutes routes = new StackRoutes();
        int[] ops = StackDemo.longScript();
        int[] answers = routes.array(2, ops);
        assertEquals(100, answers.length);
        assertEquals(100, routes.writes());
        assertEquals(126, routes.copies());
        assertEquals(6, routes.grows());
        assertEquals(128, routes.remembered());
        routes.linked(ops);
        assertEquals(300, routes.writes());
        assertEquals(100, routes.remembered());
    }

    @Test
    void theArrayDoublesItsCapacityEachTimeItGrows() {
        ArrayStack stack = new ArrayStack(1);
        stack.push(1);
        assertEquals(1, stack.capacity());
        stack.push(2);
        assertEquals(2, stack.capacity());
        stack.push(3);
        assertEquals(4, stack.capacity());
        stack.push(4);
        stack.push(5);
        assertEquals(8, stack.capacity());
        assertEquals(3, stack.grows());
    }

    @Test
    void theLastValuePushedIsTheFirstOnePopped() {
        ArrayStack array = new ArrayStack(2);
        NodeStack linked = new NodeStack();
        for (int value = 1; value <= 6; value++) {
            array.push(value);
            linked.push(value);
        }
        for (int value = 6; value >= 1; value--) {
            assertEquals(value, array.pop());
            assertEquals(value, linked.pop());
        }
        assertTrue(array.isEmpty());
        assertTrue(linked.isEmpty());
    }

    @Test
    void poppingOrPeekingAnEmptyStackIsRefused() {
        assertThrows(IllegalStateException.class, () -> new ArrayStack(2).pop());
        assertThrows(IllegalStateException.class, () -> new ArrayStack(2).peek());
        assertThrows(IllegalStateException.class, () -> new NodeStack().pop());
        assertThrows(IllegalStateException.class, () -> new NodeStack().peek());
    }

    @Test
    void aCapacityBelowOneIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> new ArrayStack(0));
    }

    @Test
    void twoHundredRandomScriptsAgreeWithTheOracleOnBoth() {
        Random random = new Random(1501);
        for (int round = 0; round < 200; round++) {
            int[] ops = script(random);
            int[] expected = StackOracle.answers(ops);
            StackRoutes routes = new StackRoutes();
            assertArrayEquals(expected, routes.array(1 + random.nextInt(4), ops), "array round " + round);
            assertArrayEquals(expected, routes.linked(ops), "linked round " + round);
            List<Integer> contents = StackOracle.contents(ops);
            ArrayStack array = new ArrayStack(1 + random.nextInt(4));
            NodeStack linked = new NodeStack();
            for (int op : ops) {
                if (op > 0) {
                    array.push(op);
                    linked.push(op);
                } else if (op == 0) {
                    array.pop();
                    linked.pop();
                }
            }
            assertEquals(contents, numbers(array.contents()), "array contents round " + round);
            assertEquals(contents, numbers(linked.contents()), "linked contents round " + round);
        }
    }

    static int[] script(Random random) {
        int length = 4 + random.nextInt(20);
        int[] ops = new int[length];
        int held = 0;
        for (int i = 0; i < length; i++) {
            int pick = random.nextInt(10);
            if (held == 0 || pick < 6) {
                ops[i] = 1 + random.nextInt(20);
                held++;
            } else if (pick < 9) {
                ops[i] = 0;
                held--;
            } else {
                ops[i] = -1;
            }
        }
        return ops;
    }

    static List<Integer> numbers(String text) {
        if (text.equals("empty")) {
            return List.of();
        }
        return java.util.Arrays.stream(text.split(" ")).map(Integer::parseInt).toList();
    }
}
