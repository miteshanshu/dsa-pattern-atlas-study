package atlas.atring;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class RingPracticeTest {
    @Test
    void theCircularQueueAnswersItsOfficialExample() {
        Q622 queue = new Q622(3);
        assertTrue(queue.enQueue(1));
        assertTrue(queue.enQueue(2));
        assertTrue(queue.enQueue(3));
        assertFalse(queue.enQueue(4));
        assertEquals(3, queue.Rear());
        assertTrue(queue.isFull());
        assertTrue(queue.deQueue());
        assertTrue(queue.enQueue(4));
        assertEquals(4, queue.Rear());
    }

    @Test
    void theCircularQueueAgreesWithAPlainList() {
        Random random = new Random(622);
        for (int round = 0; round < 60; round++) {
            int k = 1 + random.nextInt(4);
            Q622 queue = new Q622(k);
            List<Integer> model = new ArrayList<>();
            for (int step = 0; step < 50; step++) {
                int choice = random.nextInt(4);
                if (choice == 0) {
                    int value = random.nextInt(90);
                    boolean took = model.size() < k;
                    if (took) {
                        model.add(value);
                    }
                    assertEquals(took, queue.enQueue(value));
                } else if (choice == 1) {
                    boolean took = !model.isEmpty();
                    if (took) {
                        model.remove(0);
                    }
                    assertEquals(took, queue.deQueue());
                } else if (choice == 2) {
                    assertEquals(model.isEmpty() ? -1 : model.get(0), queue.Front());
                } else {
                    assertEquals(model.isEmpty() ? -1 : model.get(model.size() - 1), queue.Rear());
                }
                assertEquals(model.isEmpty(), queue.isEmpty());
                assertEquals(model.size() == k, queue.isFull());
            }
        }
    }

    @Test
    void theCircularGameAnswersItsOfficialExamples() {
        Q1823 game = new Q1823();
        assertEquals(3, game.findTheWinner(5, 2));
        assertEquals(1, game.findTheWinner(6, 5));
    }

    @Test
    void theCircularGameAgreesWithTheRecurrence() {
        Random random = new Random(1823);
        for (int round = 0; round < 200; round++) {
            int n = 1 + random.nextInt(20);
            int k = 1 + random.nextInt(10);
            assertEquals(winnerByRecurrence(n, k), new Q1823().findTheWinner(n, k));
        }
    }

    private static int winnerByRecurrence(int n, int k) {
        int winner = 0;
        for (int i = 2; i <= n; i++) {
            winner = (winner + k) % i;
        }
        return winner + 1;
    }
}
