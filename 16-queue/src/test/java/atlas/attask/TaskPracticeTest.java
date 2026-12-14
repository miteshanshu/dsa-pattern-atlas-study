package atlas.attask;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class TaskPracticeTest {

    @Test
    void q2582OfficialExamples() {
        assertEquals(2, Q2582.passThePillow(4, 5));
        assertEquals(3, Q2582.passThePillow(3, 2));
    }

    @Test
    void q2582TurnsAtTheEndsOfTheLine() {
        assertEquals(2, Q2582.passThePillow(2, 1));
        assertEquals(1, Q2582.passThePillow(2, 2));
        assertEquals(5, Q2582.passThePillow(5, 4));
        assertEquals(4, Q2582.passThePillow(5, 5));
        assertEquals(1, Q2582.passThePillow(1000, 999 * 2));
    }

    @Test
    void q2582BadLinesAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> Q2582.passThePillow(1, 1));
        assertThrows(IllegalArgumentException.class, () -> Q2582.passThePillow(4, 0));
    }

    @Test
    void q1834OfficialExamples() {
        assertArrayEquals(new int[] {0, 2, 3, 1},
                Q1834.getOrder(new int[][] {{1, 2}, {2, 4}, {3, 2}, {4, 1}}));
        assertArrayEquals(new int[] {4, 3, 2, 0, 1},
                Q1834.getOrder(new int[][] {{7, 10}, {7, 12}, {7, 5}, {7, 4}, {7, 2}}));
    }

    @Test
    void q1834WaitsAndBreaksTies() {
        assertArrayEquals(new int[] {1, 0}, Q1834.getOrder(new int[][] {{5, 2}, {5, 1}}));
        assertArrayEquals(new int[] {0, 1}, Q1834.getOrder(new int[][] {{1, 1}, {2, 1}}));
        assertArrayEquals(new int[] {0, 1, 2}, Q1834.getOrder(new int[][] {{0, 3}, {1, 1}, {2, 1}}));
        assertArrayEquals(new int[] {1, 2, 0}, Q1834.getOrder(new int[][] {{3, 5}, {1, 1}, {1, 2}}));
        assertArrayEquals(new int[] {1, 2, 0}, Q1834.getOrder(new int[][] {{10, 1}, {1, 3}, {2, 1}}));
    }

    @Test
    void q1834BadTasksAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> Q1834.getOrder(null));
        assertThrows(IllegalArgumentException.class, () -> Q1834.getOrder(new int[0][]));
        assertThrows(IllegalArgumentException.class, () -> Q1834.getOrder(new int[][] {{1}}));
        assertThrows(IllegalArgumentException.class, () -> Q1834.getOrder(new int[][] {{-1, 2}}));
        assertThrows(IllegalArgumentException.class, () -> Q1834.getOrder(new int[][] {{1, 0}}));
        assertThrows(IllegalArgumentException.class, () -> Q1834.getOrder(new int[][] {null}));
    }
}
