package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class DepthFirstSearchPracticeTest {
    @Test
    void q797FirstOfficialExample() {
        assertEquals(List.of(List.of(0, 1, 3), List.of(0, 2, 3)),
                Q797.allPathsSourceTarget(new int[][] {{1, 2}, {3}, {3}, {}}));
    }

    @Test
    void q797SecondOfficialExample() {
        assertEquals(List.of(List.of(0, 4), List.of(0, 3, 4), List.of(0, 1, 3, 4),
                List.of(0, 1, 2, 3, 4), List.of(0, 1, 4)),
                Q797.allPathsSourceTarget(new int[][] {{4, 3, 1}, {3, 2, 4}, {3}, {4}, {}}));
    }

    @Test
    void q797OneVertexIsOneEmptyPath() {
        assertEquals(List.of(List.of(0)), Q797.allPathsSourceTarget(new int[][] {{}}));
    }

    @Test
    void q797AMissingGraphIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> Q797.allPathsSourceTarget(null));
    }

    @Test
    void q802FirstOfficialExample() {
        assertEquals(List.of(2, 4, 5, 6), Q802.eventualSafeNodes(
                new int[][] {{1, 2}, {2, 3}, {5}, {0}, {5}, {}, {}}));
    }

    @Test
    void q802SecondOfficialExample() {
        assertEquals(List.of(4), Q802.eventualSafeNodes(
                new int[][] {{1, 2, 3, 4}, {1, 2}, {3, 4}, {0, 4}, {}}));
    }

    @Test
    void q802AVertexOnACycleIsNotSafe() {
        assertEquals(List.of(), Q802.eventualSafeNodes(new int[][] {{1}, {0}}));
    }

    @Test
    void q802AnEmptyGraphAnswersNothing() {
        assertEquals(List.of(), Q802.eventualSafeNodes(new int[][] {}));
    }
}
