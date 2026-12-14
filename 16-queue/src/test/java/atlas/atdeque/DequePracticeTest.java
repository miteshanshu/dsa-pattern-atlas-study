package atlas.atdeque;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Random;
import org.junit.jupiter.api.Test;

class DequePracticeTest {
    @Test
    void theCircularDequeAnswersItsOfficialExample() {
        Q641 deque = new Q641(3);
        assertTrue(deque.insertLast(1));
        assertTrue(deque.insertLast(2));
        assertTrue(deque.insertFront(3));
        assertFalse(deque.insertLast(4));
        assertTrue(deque.deleteLast());
        assertTrue(deque.insertFront(4));
        assertEquals(4, deque.getFront());
        assertTrue(deque.isFull());
        assertTrue(deque.deleteLast());
        assertEquals(3, deque.getRear());
    }

    @Test
    void theCircularDequeAgreesWithAPlainDeque() {
        Random random = new Random(641);
        for (int round = 0; round < 60; round++) {
            int k = 1 + random.nextInt(4);
            Q641 ring = new Q641(k);
            Deque<Integer> model = new ArrayDeque<>();
            for (int step = 0; step < 60; step++) {
                int choice = random.nextInt(6);
                int value = random.nextInt(90);
                if (choice == 0) {
                    boolean took = model.size() < k;
                    if (took) {
                        model.addFirst(value);
                    }
                    assertEquals(took, ring.insertFront(value));
                } else if (choice == 1) {
                    boolean took = model.size() < k;
                    if (took) {
                        model.addLast(value);
                    }
                    assertEquals(took, ring.insertLast(value));
                } else if (choice == 2) {
                    boolean took = !model.isEmpty();
                    if (took) {
                        model.removeFirst();
                    }
                    assertEquals(took, ring.deleteFront());
                } else if (choice == 3) {
                    boolean took = !model.isEmpty();
                    if (took) {
                        model.removeLast();
                    }
                    assertEquals(took, ring.deleteLast());
                } else if (choice == 4) {
                    assertEquals(model.isEmpty() ? -1 : model.peekFirst(), ring.getFront());
                } else {
                    assertEquals(model.isEmpty() ? -1 : model.peekLast(), ring.getRear());
                }
            }
        }
    }

    @Test
    void theTicketLineAnswersItsOfficialExamples() {
        Q2073 line = new Q2073();
        assertEquals(6, line.timeRequiredToBuy(new int[] {2, 3, 2}, 2));
        assertEquals(8, line.timeRequiredToBuy(new int[] {5, 1, 1, 1}, 0));
    }

    @Test
    void theTicketLineAgreesWithCountingTheTicketsAhead() {
        Random random = new Random(2073);
        for (int round = 0; round < 200; round++) {
            int n = 1 + random.nextInt(8);
            int[] tickets = new int[n];
            for (int i = 0; i < n; i++) {
                tickets[i] = 1 + random.nextInt(6);
            }
            int k = random.nextInt(n);
            assertEquals(slowTime(tickets.clone(), k), new Q2073().timeRequiredToBuy(tickets, k));
        }
    }

    private static int slowTime(int[] tickets, int k) {
        int seconds = 0;
        while (true) {
            for (int i = 0; i < tickets.length; i++) {
                if (tickets[i] == 0) {
                    continue;
                }
                tickets[i]--;
                seconds++;
                if (i == k && tickets[i] == 0) {
                    return seconds;
                }
            }
        }
    }
}
