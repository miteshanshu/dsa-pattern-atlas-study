package atlas.boards;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaintersTest {

    @Test
    void paintersCountedForTheDemoBoards() {
        assertEquals(3, Painters.paintersNeeded(new int[] {5, 10, 15, 20}, 20));
    }

    @Test
    void aBoardLongerThanTheLimitIsRefused() {
        assertEquals(-1, Painters.paintersNeeded(new int[] {5, 10, 15, 20}, 4));
    }

    @Test
    void twoPaintersOverTheDemoBoards() {
        assertEquals(30, Painters.minimiseMaximumTime(new int[] {5, 10, 15, 20}, 2));
    }

    @Test
    void threePaintersOverTheDemoBoards() {
        assertEquals(20, Painters.minimiseMaximumTime(new int[] {5, 10, 15, 20}, 3));
    }

    @Test
    void oneBoardOnePainter() {
        assertEquals(7, Painters.minimiseMaximumTime(new int[] {7}, 1));
    }

    @Test
    void morePaintersThanBoardsHasNoSplit() {
        assertEquals(-1, Painters.minimiseMaximumTime(new int[] {1, 2, 3}, 4));
    }

    @Test
    void theSplitAtTheAnswerAndOneItCannotReach() {
        assertArrayEquals(new long[] {30, 20}, Painters.loadsAt(new int[] {5, 10, 15, 20}, 2, 30));
        assertNull(Painters.loadsAt(new int[] {5, 10, 15, 20}, 2, 19));
    }

    @Test
    void feasibilityReadsBothSidesOfTheAnswer() {
        assertTrue(Painters.feasible(new int[] {5, 10, 15, 20}, 2, 30));
        assertFalse(Painters.feasible(new int[] {5, 10, 15, 20}, 2, 29));
    }
}
