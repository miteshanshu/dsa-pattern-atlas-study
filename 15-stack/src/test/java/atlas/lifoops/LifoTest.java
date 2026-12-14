package atlas.lifoops;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class LifoTest {
    @Test
    void pushThenPeekDoesNotRemove() {
        LifoStack stack = new LifoStack();
        stack.push(4);
        stack.push(9);
        assertEquals(9, stack.peek());
        assertEquals(9, stack.peek());
        assertEquals(2, stack.size());
        assertEquals("4 9", stack.contents());
    }

    @Test
    void popReturnsTheLastPushFirst() {
        LifoStack stack = new LifoStack();
        for (int value = 1; value <= 4; value++) {
            stack.push(value);
        }
        assertEquals(4, stack.pop());
        assertEquals(3, stack.pop());
        assertEquals(2, stack.size());
    }

    @Test
    void popOnEmptyThrows() {
        assertThrows(IllegalStateException.class, () -> new LifoStack().pop());
    }

    @Test
    void peekOnEmptyThrows() {
        assertThrows(IllegalStateException.class, () -> new LifoStack().peek());
    }

    @Test
    void peekOrGivesTheFallbackWhenEmpty() {
        LifoStack stack = new LifoStack();
        assertEquals(-1, stack.peekOr(-1));
        stack.push(6);
        assertEquals(6, stack.peekOr(-1));
    }

    @Test
    void scriptAnswersMatchTheOracle() {
        assertArrayEquals(LifoOracle.answers(LifoDemo.lesson()), StackScript.answers(LifoDemo.lesson(), new LifoStack()));
        assertArrayEquals(new int[] {7, 5, 7, 7, 2, StackScript.NO_VALUE, 9, StackScript.NO_VALUE},
                StackScript.answers(LifoDemo.lesson(), new LifoStack()));
    }

    @Test
    void scriptCountsOneWriteForAPushAndOneForAPop() {
        LifoStack stack = new LifoStack();
        StackScript.answers(LifoDemo.lesson(), stack);
        assertEquals(12, stack.writes());
        assertEquals(6, stack.reads());
        assertEquals(0, stack.size());
    }

    @Test
    void scriptContentsAreTheOracleContents() {
        LifoStack stack = new LifoStack();
        assertEquals("empty", StackScript.contents(LifoDemo.lesson(), stack));
        List<Integer> expected = LifoOracle.contents("push 1 push 2 peek pop push 3");
        assertEquals(List.of(1, 3), expected);
        assertEquals("1 3", StackScript.contents("push 1 push 2 peek pop push 3", new LifoStack()));
    }

    @Test
    void reversalIsTheDescendingOrder() {
        assertArrayEquals(new int[] {5, 4, 3, 2, 1}, StackOrder.reversed(5));
        LifoStack stack = new LifoStack();
        for (int value = 1; value <= 5; value++) {
            stack.push(value);
        }
        for (int value = 5; value >= 1; value--) {
            assertEquals(value, stack.pop());
        }
        assertTrue(stack.size() == 0);
    }

    @Test
    void reachableOrdersMatchTheGeneratedOnes() {
        for (int n = 1; n <= 5; n++) {
            List<String> generated = LifoOracle.reachableOrders(n);
            assertEquals(generated.size(), StackOrder.reachableCount(n));
            int[] order = new int[n];
            for (int i = 0; i < n; i++) {
                order[i] = i + 1;
            }
            int[] count = new int[1];
            checkEveryOrder(order, 0, generated, count);
            assertEquals(generated.size(), count[0]);
        }
    }

    private static void checkEveryOrder(int[] order, int at, List<String> generated, int[] count) {
        if (at == order.length) {
            StringBuilder key = new StringBuilder();
            for (int value : order) {
                key.append(value);
            }
            assertEquals(generated.contains(key.toString()), StackOrder.reachable(order.length, order), key.toString());
            if (generated.contains(key.toString())) {
                count[0]++;
            }
            return;
        }
        for (int i = at; i < order.length; i++) {
            int held = order[at];
            order[at] = order[i];
            order[i] = held;
            checkEveryOrder(order, at + 1, generated, count);
            order[i] = order[at];
            order[at] = held;
        }
    }

    @Test
    void reachableCountsAreTheCatalanNumbers() {
        assertEquals(1, StackOrder.reachableCount(1));
        assertEquals(2, StackOrder.reachableCount(2));
        assertEquals(5, StackOrder.reachableCount(3));
        assertEquals(14, StackOrder.reachableCount(4));
        assertEquals(42, StackOrder.reachableCount(5));
        assertEquals(132, StackOrder.reachableCount(6));
    }

    @Test
    void randomScriptsAgreeWithTheOracle() {
        Random random = new Random(1502);
        for (int round = 0; round < 300; round++) {
            String script = randomScript(random);
            assertArrayEquals(LifoOracle.answers(script), StackScript.answers(script, new LifoStack()), script);
            LifoStack stack = new LifoStack();
            assertEquals(LifoOracle.contents(script), contentsOf(StackScript.contents(script, stack)), script);
        }
    }

    private static String randomScript(Random random) {
        StringBuilder script = new StringBuilder();
        int steps = 1 + random.nextInt(24);
        for (int i = 0; i < steps; i++) {
            int kind = random.nextInt(3);
            if (script.length() > 0) {
                script.append(' ');
            }
            if (kind == 0) {
                script.append("push ").append(1 + random.nextInt(9));
            } else if (kind == 1) {
                script.append("pop");
            } else {
                script.append("peek");
            }
        }
        return script.toString();
    }

    private static List<Integer> contentsOf(String printed) {
        if (printed.equals("empty")) {
            return List.of();
        }
        String[] parts = printed.split(" ");
        Integer[] values = new Integer[parts.length];
        for (int i = 0; i < parts.length; i++) {
            values[i] = Integer.parseInt(parts[i]);
        }
        return List.of(values);
    }

    @Test
    void contentsPrintBottomToTop() {
        LifoStack stack = new LifoStack();
        stack.push(8);
        stack.push(3);
        stack.push(6);
        assertEquals("8 3 6", stack.contents());
        stack.pop();
        assertEquals("8 3", stack.contents());
        assertFalse(stack.isEmpty());
    }
}
