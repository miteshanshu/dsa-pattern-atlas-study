package atlas.pages;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class AllocatePagesTest {
    private static final int[] BOOKS = {12, 34, 67, 90};

    @Test
    void studentsNeededFillsInOrder() {
        assertEquals(2, AllocatePages.studentsNeeded(BOOKS, 113));
        assertEquals(3, AllocatePages.studentsNeeded(BOOKS, 90));
        assertEquals(1, AllocatePages.studentsNeeded(BOOKS, 203));
    }

    @Test
    void studentsNeededRejectsABookOverTheLimit() {
        assertEquals(-1, AllocatePages.studentsNeeded(BOOKS, 50));
        assertEquals(-1, AllocatePages.studentsNeeded(BOOKS, 0));
    }

    @Test
    void allocateFindsTheSmallestFeasibleLimit() {
        assertEquals(113, AllocatePages.allocate(BOOKS, 2));
        assertEquals(90, AllocatePages.allocate(BOOKS, 3));
        assertEquals(203, AllocatePages.allocate(BOOKS, 1));
    }

    @Test
    void allocateHandlesOneBookPerStudent() {
        assertEquals(90, AllocatePages.allocate(BOOKS, 4));
        assertEquals(12, AllocatePages.allocate(new int[] {12}, 1));
    }

    @Test
    void allocateRejectsImpossibleStudentCounts() {
        assertEquals(-1, AllocatePages.allocate(BOOKS, 0));
        assertEquals(-1, AllocatePages.allocate(BOOKS, 5));
        assertEquals(-1, AllocatePages.allocate(new int[] {}, 1));
    }

    @Test
    void feasibleAgreesWithTheCountAndOnlyImproves() {
        long previous = Long.MAX_VALUE;
        for (long limit = 90; limit <= 203; limit++) {
            boolean fits = AllocatePages.feasible(BOOKS, 2, limit);
            assertEquals(AllocatePages.studentsNeeded(BOOKS, limit) <= 2, fits);
            if (fits) {
                assertTrue(limit >= 113, "limit " + limit + " should not fit two students");
            } else {
                assertFalse(limit >= 113, "limit " + limit + " should fit two students");
            }
            previous = limit;
        }
        assertTrue(previous == 203);
    }
}
