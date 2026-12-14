package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BipartitePracticeTest {

    @Test
    void q785FirstOfficialExampleAnswersFalse() {
        assertFalse(Q785.isBipartite(new int[][] {{1, 2, 3}, {0, 2}, {0, 1, 3}, {0, 2}}));
    }

    @Test
    void q785SecondOfficialExampleAnswersTrue() {
        assertTrue(Q785.isBipartite(new int[][] {{1, 3}, {0, 2}, {1, 3}, {0, 2}}));
    }

    @Test
    void q785AGraphWithNoEdgesAnswersTrue() {
        assertTrue(Q785.isBipartite(new int[][] {{}, {}}));
    }

    @Test
    void q785ASingleSelfLoopAnswersFalse() {
        assertFalse(Q785.isBipartite(new int[][] {{0}}));
    }

    @Test
    void q886FirstOfficialExampleAnswersTrue() {
        assertTrue(Q886.possibleBipartition(4, new int[][] {{1, 2}, {1, 3}, {2, 4}}));
    }

    @Test
    void q886SecondOfficialExampleAnswersFalse() {
        assertFalse(Q886.possibleBipartition(3, new int[][] {{1, 2}, {1, 3}, {2, 3}}));
    }

    @Test
    void q886NoDislikesAnswersTrue() {
        assertTrue(Q886.possibleBipartition(1, new int[0][]));
        assertTrue(Q886.possibleBipartition(5, new int[0][]));
    }

    @Test
    void q886RefusesAVertexOutsideTheCount() {
        assertThrows(IllegalArgumentException.class, () -> Q886.possibleBipartition(3, new int[][] {{1, 4}}));
        assertThrows(IllegalArgumentException.class, () -> Q886.possibleBipartition(0, new int[0][]));
    }
}
