package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DirectedCyclePracticeTest {

    @Test
    void q207FirstOfficialExampleAnswersTrue() {
        assertTrue(Q207.canFinish(2, new int[][] {{1, 0}}));
    }

    @Test
    void q207SecondOfficialExampleAnswersFalse() {
        assertFalse(Q207.canFinish(2, new int[][] {{1, 0}, {0, 1}}));
    }

    @Test
    void q207NoPrerequisitesAnswersTrue() {
        assertTrue(Q207.canFinish(3, new int[0][]));
        assertTrue(Q207.canFinish(1, new int[0][]));
        assertThrows(IllegalArgumentException.class, () -> Q207.canFinish(1, null));
    }

    @Test
    void q207RefusesABadPair() {
        assertThrows(IllegalArgumentException.class, () -> Q207.canFinish(2, new int[][] {{0}}));
    }

    @Test
    void q210FirstOfficialExample() {
        assertArrayEquals(new int[] {0, 1}, Q210.findOrder(2, new int[][] {{1, 0}}));
    }

    @Test
    void q210SecondOfficialExampleRespectsEveryPair() {
        int[][] pairs = {{1, 0}, {2, 0}, {3, 1}, {3, 2}};
        int[] order = Q210.findOrder(4, pairs);
        assertEquals(4, order.length);
        int[] place = new int[4];
        for (int at = 0; at < order.length; at++) {
            place[order[at]] = at;
        }
        for (int[] pair : pairs) {
            assertTrue(place[pair[1]] < place[pair[0]], "the prerequisite comes first");
        }
    }

    @Test
    void q210ThirdOfficialExampleIsTheSingleCourse() {
        assertArrayEquals(new int[] {0}, Q210.findOrder(1, new int[0][]));
    }

    @Test
    void q210ACycleAnswersAnEmptyOrder() {
        assertEquals(0, Q210.findOrder(2, new int[][] {{1, 0}, {0, 1}}).length);
    }
}
