package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MultiSourceBfsPracticeTest {

    @Test
    void q994FirstOfficialExampleAnswersFour() {
        assertEquals(4, Q994.orangesRotting(new int[][] {{2, 1, 1}, {1, 1, 0}, {0, 1, 1}}));
    }

    @Test
    void q994SecondOfficialExampleAnswersMinusOne() {
        assertEquals(-1, Q994.orangesRotting(new int[][] {{2, 1, 1}, {0, 1, 1}, {1, 0, 1}}));
    }

    @Test
    void q994ThirdOfficialExampleAnswersZero() {
        assertEquals(0, Q994.orangesRotting(new int[][] {{0, 2}}));
    }

    @Test
    void q994WithNoRottenOrangeAnswersMinusOne() {
        assertEquals(-1, Q994.orangesRotting(new int[][] {{1}}));
        assertEquals(0, Q994.orangesRotting(new int[][] {{0}}));
    }

    @Test
    void q542FirstOfficialExample() {
        assertArrayEquals(new int[][] {{0, 0, 0}, {0, 1, 0}, {0, 0, 0}},
                Q542.updateMatrix(new int[][] {{0, 0, 0}, {0, 1, 0}, {0, 0, 0}}));
    }

    @Test
    void q542SecondOfficialExample() {
        assertArrayEquals(new int[][] {{0, 0, 0}, {0, 1, 0}, {1, 2, 1}},
                Q542.updateMatrix(new int[][] {{0, 0, 0}, {0, 1, 0}, {1, 1, 1}}));
    }

    @Test
    void q542SingleZeroAnswersItself() {
        assertArrayEquals(new int[][] {{0}}, Q542.updateMatrix(new int[][] {{0}}));
    }

    @Test
    void q542SingleRowCountsTheSteps() {
        assertArrayEquals(new int[][] {{0, 1, 2}}, Q542.updateMatrix(new int[][] {{0, 1, 1}}));
        assertArrayEquals(new int[][] {{2, 1, 0}}, Q542.updateMatrix(new int[][] {{1, 1, 0}}));
    }
}
