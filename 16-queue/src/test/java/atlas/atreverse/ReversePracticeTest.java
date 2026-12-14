package atlas.atreverse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReversePracticeTest {

    @Test
    void winnerFirstExample() {
        assertFalse(new Q486().predictTheWinner(new int[] {1, 5, 2}));
    }

    @Test
    void winnerSecondExample() {
        assertTrue(new Q486().predictTheWinner(new int[] {1, 5, 233, 7}));
    }

    @Test
    void winnerOfOneNumber() {
        assertTrue(new Q486().predictTheWinner(new int[] {4}));
        assertTrue(new Q486().predictTheWinner(new int[] {2, 2}));
    }

    @Test
    void decodingFirstExample() {
        assertEquals(2, new Q91().numDecodings("12"));
    }

    @Test
    void decodingSecondAndThirdExamples() {
        Q91 ways = new Q91();
        assertEquals(3, ways.numDecodings("226"));
        assertEquals(0, ways.numDecodings("06"));
    }

    @Test
    void decodingSingleDigitsAndTens() {
        Q91 ways = new Q91();
        assertEquals(1, ways.numDecodings("1"));
        assertEquals(1, ways.numDecodings("10"));
    }
}
