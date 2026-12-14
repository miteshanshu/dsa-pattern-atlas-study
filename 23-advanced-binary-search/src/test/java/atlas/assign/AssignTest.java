package atlas.assign;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class AssignTest {

    @Test
    void lessonNeedsTheBooster() {
        assertEquals(2, Assign.maxCovered(new int[] {3, 5, 9},
                new int[] {4, 6, 8}, 1, 2));
    }

    @Test
    void lessonCoversEverythingWithoutBoosters() {
        assertEquals(3, Assign.maxCovered(new int[] {5, 5, 5},
                new int[] {1, 2, 3}, 0, 0));
    }

    @Test
    void q2071FirstExample() {
        assertEquals(3, Q2071.maxTaskAssign(new int[] {3, 2, 1},
                new int[] {0, 3, 3}, 1, 1));
    }

    @Test
    void q2071SecondExample() {
        assertEquals(1, Q2071.maxTaskAssign(new int[] {5, 4},
                new int[] {0, 0, 0}, 1, 5));
    }

    @Test
    void q2071ThirdExample() {
        assertEquals(2, Q2071.maxTaskAssign(new int[] {10, 15, 30},
                new int[] {0, 10, 10, 10, 10}, 3, 10));
    }

    @Test
    void refusesANegativeBooster() {
        assertThrows(IllegalArgumentException.class,
                () -> Assign.maxCovered(new int[] {1}, new int[] {1}, -1, 1));
    }
}
