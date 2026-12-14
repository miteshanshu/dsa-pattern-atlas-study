package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class GraphPracticeTest {
    @Test
    void starCentreOfThreeEdges() {
        assertEquals(2, Q1791.findCenter(new int[][] {{1, 2}, {2, 3}, {4, 2}}));
    }

    @Test
    void starCentreOfFourEdges() {
        assertEquals(1, Q1791.findCenter(new int[][] {{1, 2}, {5, 1}, {1, 3}, {1, 4}}));
    }

    @Test
    void edgesThatAreNotAStarAreRefused() {
        assertThrows(IllegalArgumentException.class,
                () -> Q1791.findCenter(new int[][] {{1, 2}, {2, 3}, {3, 1}}));
        assertThrows(IllegalArgumentException.class, () -> Q1791.findCenter(new int[0][]));
    }

    @Test
    void judgeOfTwoPeople() {
        assertEquals(2, Q997.findJudge(2, new int[][] {{1, 2}}));
    }

    @Test
    void judgeTrustedByEveryoneElse() {
        assertEquals(3, Q997.findJudge(3, new int[][] {{1, 3}, {2, 3}}));
    }

    @Test
    void judgeWhoAlsoTrustsSomebodyIsNobody() {
        assertEquals(-1, Q997.findJudge(3, new int[][] {{1, 3}, {2, 3}, {3, 1}}));
        assertEquals(1, Q997.findJudge(1, new int[0][]));
    }
}
