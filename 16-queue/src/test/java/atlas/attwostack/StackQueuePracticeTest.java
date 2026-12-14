package atlas.attwostack;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Random;
import org.junit.jupiter.api.Test;

class StackQueuePracticeTest {

    @Test
    void twoStackQueueApiOfficialExample() {
        TwoStackQueue queue = new TwoStackQueue();
        queue.push(1);
        queue.push(2);
        assertEquals(1, queue.peek());
        assertEquals(1, queue.pop());
        assertFalse(queue.empty());
        assertEquals(2, queue.pop());
        assertTrue(queue.empty());
    }

    @Test
    void twoStackQueueApiMatchesALibraryQueue() {
        Random random = new Random(304);
        for (int round = 0; round < 150; round++) {
            TwoStackQueue queue = new TwoStackQueue();
            Deque<Integer> model = new ArrayDeque<>();
            for (int step = 0; step < 50; step++) {
                int choice = random.nextInt(4);
                if (choice == 0) {
                    int value = random.nextInt(700);
                    queue.push(value);
                    model.addLast(value);
                } else if (choice == 1 && !model.isEmpty()) {
                    assertEquals(model.removeFirst(), queue.pop(), "pop " + round);
                } else if (choice == 2 && !model.isEmpty()) {
                    assertEquals(model.peekFirst(), queue.peek(), "peek " + round);
                }
                assertEquals(model.isEmpty(), queue.empty(), "empty " + round);
            }
            while (!model.isEmpty()) {
                assertEquals(model.removeFirst(), queue.pop());
            }
        }
    }

    @Test
    void wordValidOfficialExamples() {
        Q1003 valid = new Q1003();
        assertTrue(valid.isValid("aabcbc"));
        assertTrue(valid.isValid("abcabcababcc"));
        assertFalse(valid.isValid("abccba"));
    }

    @Test
    void wordValidMatchesSlowRemoval() {
        Random random = new Random(1003);
        Q1003 valid = new Q1003();
        for (int round = 0; round < 300; round++) {
            int length = 3 * (1 + random.nextInt(4));
            StringBuilder text = new StringBuilder();
            for (int i = 0; i < length; i++) {
                text.append("abc".charAt(random.nextInt(3)));
            }
            assertEquals(slowRemoval(text.toString()), valid.isValid(text.toString()), "round " + round + " " + text);
        }
    }

    @Test
    void stringLengthOfficialExamples() {
        Q2696 shrink = new Q2696();
        assertEquals(2, shrink.minLength("ABFCACDB"));
        assertEquals(5, shrink.minLength("ACBBD"));
    }

    @Test
    void stringLengthMatchesSlowRemoval() {
        Random random = new Random(2696);
        Q2696 shrink = new Q2696();
        for (int round = 0; round < 300; round++) {
            int length = 1 + random.nextInt(10);
            StringBuilder text = new StringBuilder();
            for (int i = 0; i < length; i++) {
                text.append("ABCD".charAt(random.nextInt(4)));
            }
            assertEquals(slowPairRemoval(text.toString()), shrink.minLength(text.toString()), "round " + round + " " + text);
        }
    }

    private int slowPairRemoval(String text) {
        String current = text;
        while (current.contains("AB") || current.contains("CD")) {
            current = current.replaceFirst("AB", "").replaceFirst("CD", "");
        }
        return current.length();
    }

    private boolean slowRemoval(String text) {
        String current = text;
        while (current.contains("abc")) {
            current = current.replaceFirst("abc", "");
        }
        return current.isEmpty();
    }
}
