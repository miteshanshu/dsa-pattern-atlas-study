package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdjacencyMatrixPracticeTest {
    @Test
    void oneCourseBeforeAnother() {
        assertEquals(List.of(false, true),
                Q1462.checkIfPrerequisite(2, new int[][] {{1, 0}}, new int[][] {{0, 1}, {1, 0}}));
    }

    @Test
    void noPrerequisitesAtAll() {
        assertEquals(List.of(false, false),
                Q1462.checkIfPrerequisite(2, new int[0][], new int[][] {{1, 0}, {0, 1}}));
    }

    @Test
    void aChainOfCoursesAnswersItsEnds() {
        assertEquals(List.of(true, true), Q1462.checkIfPrerequisite(3,
                new int[][] {{1, 2}, {1, 0}, {2, 0}}, new int[][] {{1, 0}, {1, 2}}));
        assertEquals(List.of(true), Q1462.checkIfPrerequisite(6,
                new int[][] {{4, 5}, {3, 4}, {2, 3}, {1, 2}, {0, 1}}, new int[][] {{0, 5}}));
        assertEquals(List.of(true), Q1462.checkIfPrerequisite(3,
                new int[][] {{0, 1}, {1, 2}}, new int[][] {{0, 2}}));
        assertEquals(List.of(false), Q1462.checkIfPrerequisite(4,
                new int[][] {{0, 1}, {2, 3}}, new int[][] {{0, 3}}));
    }

    @Test
    void coursesOutsideTheTableAreRefused() {
        assertThrows(IllegalArgumentException.class,
                () -> Q1462.checkIfPrerequisite(0, new int[0][], new int[0][]));
        assertThrows(IllegalArgumentException.class,
                () -> Q1462.checkIfPrerequisite(2, new int[][] {{0}}, new int[][] {{0, 1}}));
    }

    @Test
    void verticesNothingEnters() {
        assertEquals(List.of(0, 3), Q1557.findSmallestSetOfVertices(6,
                new int[][] {{0, 1}, {0, 2}, {2, 5}, {3, 4}, {4, 2}}));
    }

    @Test
    void threeVerticesNothingEnters() {
        assertEquals(List.of(0, 2, 3), Q1557.findSmallestSetOfVertices(5,
                new int[][] {{0, 1}, {2, 1}, {3, 1}, {1, 4}, {2, 4}}));
    }

    @Test
    void anEdgeOutsideTheGraphIsRefused() {
        assertThrows(IllegalArgumentException.class,
                () -> Q1557.findSmallestSetOfVertices(3, new int[][] {{0, 5}}));
        assertThrows(IllegalArgumentException.class,
                () -> Q1557.findSmallestSetOfVertices(0, new int[0][]));
    }
}
