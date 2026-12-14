package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class BreadthFirstSearchPracticeTest {
    @Test
    void q2039FirstOfficialExample() {
        assertEquals(8, Q2039.networkBecomesIdle(
                new int[][] {{0, 1}, {1, 2}}, new int[] {0, 2, 1}));
    }

    @Test
    void q2039SecondOfficialExample() {
        assertEquals(3, Q2039.networkBecomesIdle(
                new int[][] {{0, 1}, {0, 2}, {1, 2}}, new int[] {0, 10, 10}));
    }

    @Test
    void q2039AResendEverySecond() {
        assertEquals(8, Q2039.networkBecomesIdle(
                new int[][] {{0, 1}, {1, 2}}, new int[] {0, 1, 1}));
    }

    @Test
    void q2039AMissingPatienceIsRefused() {
        assertThrows(IllegalArgumentException.class,
                () -> Q2039.networkBecomesIdle(new int[][] {{0, 1}}, null));
    }

    @Test
    void q2685FirstOfficialExample() {
        assertEquals(3, Q2685.countCompleteComponents(
                6, new int[][] {{0, 1}, {0, 2}, {1, 2}, {3, 4}}));
    }

    @Test
    void q2685SecondOfficialExample() {
        assertEquals(1, Q2685.countCompleteComponents(
                6, new int[][] {{0, 1}, {0, 2}, {1, 2}, {3, 4}, {3, 5}}));
    }

    @Test
    void q2685EveryVertexAloneIsComplete() {
        assertEquals(3, Q2685.countCompleteComponents(3, new int[0][0]));
    }

    @Test
    void q2685AnEdgeOutsideTheGraphIsRefused() {
        assertThrows(IllegalArgumentException.class,
                () -> Q2685.countCompleteComponents(2, new int[][] {{0, 2}}));
    }
}
