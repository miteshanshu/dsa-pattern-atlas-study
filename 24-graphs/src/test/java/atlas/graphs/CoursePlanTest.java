package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CoursePlanTest {
    @Test
    void aChainCanBeFinished() {
        int[][] chain = {{1, 0}, {2, 1}};
        assertTrue(CoursePlan.canFinish(3, chain));
        assertEquals(3, CoursePlan.terms(3, chain));
        assertArrayEquals(new int[0], CoursePlan.stuck(3, chain));
    }

    @Test
    void aCycleCannotBeFinished() {
        int[][] loop = {{1, 0}, {0, 1}};
        assertFalse(CoursePlan.canFinish(2, loop));
        assertEquals(-1, CoursePlan.terms(2, loop));
        assertArrayEquals(new int[] {0, 1}, CoursePlan.stuck(2, loop));
    }

    @Test
    void coursesWithNoPrerequisitesTakeOneTerm() {
        assertTrue(CoursePlan.canFinish(4, new int[0][]));
        assertEquals(1, CoursePlan.terms(4, new int[0][]));
        assertEquals(0, CoursePlan.terms(0, new int[0][]));
        assertTrue(CoursePlan.canFinish(0, new int[0][]));
    }

    @Test
    void aWideGraphTakesAsManyTermsAsItsLongestChain() {
        int[][] fan = {{2, 0}, {2, 1}, {3, 2}, {4, 2}};
        assertTrue(CoursePlan.canFinish(5, fan));
        assertEquals(3, CoursePlan.terms(5, fan));
        int[][] pair = {{1, 0}, {2, 0}};
        assertEquals(2, CoursePlan.terms(3, pair));
    }

    @Test
    void aSelfPrerequisiteIsACycle() {
        assertFalse(CoursePlan.canFinish(1, new int[][] {{0, 0}}));
        assertEquals(-1, CoursePlan.terms(1, new int[][] {{0, 0}}));
        assertArrayEquals(new int[] {0}, CoursePlan.stuck(1, new int[][] {{0, 0}}));
    }

    @Test
    void aCycleNamesOnlyTheCoursesThatWait() {
        int[][] mixed = {{1, 0}, {2, 1}, {1, 2}, {3, 0}};
        assertFalse(CoursePlan.canFinish(4, mixed));
        assertArrayEquals(new int[] {1, 2}, CoursePlan.stuck(4, mixed));
    }

    @Test
    void aRepeatedPairIsHarmless() {
        int[][] repeated = {{1, 0}, {1, 0}};
        assertTrue(CoursePlan.canFinish(2, repeated));
        assertEquals(2, CoursePlan.terms(2, repeated));
    }

    @Test
    void refusesUnusableInput() {
        assertThrows(IllegalArgumentException.class, () -> CoursePlan.canFinish(-1, new int[0][]));
        assertThrows(IllegalArgumentException.class, () -> CoursePlan.canFinish(2, null));
        assertThrows(IllegalArgumentException.class, () -> CoursePlan.terms(2, new int[][] {{0, 2}}));
        assertThrows(IllegalArgumentException.class, () -> CoursePlan.stuck(2, new int[][] {{-1, 0}}));
        assertThrows(IllegalArgumentException.class, () -> CoursePlan.stuck(2, new int[][] {{0}}));
    }
}
