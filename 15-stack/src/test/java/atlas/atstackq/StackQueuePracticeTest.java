package atlas.atstackq;

import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StackQueuePracticeTest {

    @Test
    void theStackFrom225AnswersItsFirstExample() {
        Q225 stack = new Q225();
        stack.push(1);
        stack.push(2);
        assertEquals(2, stack.top());
        assertEquals(2, stack.pop());
        assertFalse(stack.empty());
    }

    @Test
    void theStackFrom225GoesEmptyAfterItsLastPop() {
        Q225 stack = new Q225();
        stack.push(1);
        stack.push(2);
        stack.pop();
        stack.pop();
        assertTrue(stack.empty());
    }

    @Test
    void theStackFrom225KeepsOrderOverManyPushes() {
        Q225 stack = new Q225();
        for (int v = 1; v <= 20; v++) {
            stack.push(v);
        }
        for (int v = 20; v >= 1; v--) {
            assertEquals(v, stack.pop());
        }
        assertTrue(stack.empty());
    }

    @Test
    void theDeckFrom950MatchesItsFirstExample() {
        assertArrayEquals(new int[]{2, 13, 3, 11, 5, 17, 7},
                Q950.deckRevealedIncreasing(new int[]{17, 13, 11, 2, 3, 5, 7}));
    }

    @Test
    void revealingTheAnswerOf950GivesBackTheSortedDeck() {
        int[] deck = {3, 9, 1, 7, 5, 11};
        int[] answer = Q950.deckRevealedIncreasing(deck);
        int[] revealed = new int[deck.length];
        Deque<Integer> queue = new ArrayDeque<>();
        for (int v : answer) {
            queue.addLast(v);
        }
        for (int i = 0; i < revealed.length; i++) {
            revealed[i] = queue.removeFirst();
            if (!queue.isEmpty()) {
                queue.addLast(queue.removeFirst());
            }
        }
        int[] sorted = deck.clone();
        Arrays.sort(sorted);
        assertArrayEquals(sorted, revealed);
    }
}
