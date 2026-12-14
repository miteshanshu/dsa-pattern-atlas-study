package atlas.clist;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CircularPracticeTest {

    @Test
    void rotateMatchesOfficialExamples() {
        assertEquals("[4, 5, 1, 2, 3] [2, 0, 1]", RotateList61.demo());
    }

    @Test
    void rotateByTheLengthReturnsTheSameList() {
        assertEquals("[1, 2, 3]", RotateList61.text(RotateList61.rotateRight(RotateList61.of(1, 2, 3), 3)));
        assertEquals("[1, 2, 3]", RotateList61.text(RotateList61.rotateRight(RotateList61.of(1, 2, 3), 0)));
    }

    @Test
    void rotateAnEmptyOrSingleListIsItself() {
        assertNull(RotateList61.rotateRight(RotateList61.of(), 7));
        assertEquals("[5]", RotateList61.text(RotateList61.rotateRight(RotateList61.of(5), 99)));
    }

    @Test
    void circularArrayLoopMatchesOfficialExamples() {
        assertEquals("true false true", CircularArrayLoop457.demo());
    }

    @Test
    void circularArrayLoopNeedsMoreThanOneNode() {
        assertFalse(CircularArrayLoop457.circularArrayLoop(new int[] {1}));
        assertTrue(CircularArrayLoop457.circularArrayLoop(new int[] {1, 1}));
        assertFalse(CircularArrayLoop457.circularArrayLoop(new int[] {1, -1}));
    }

    @Test
    void splitMatchesOfficialExamples() {
        assertEquals("[[1], [2], [3], [], []] [[1, 2, 3, 4], [5, 6, 7], [8, 9, 10]]", SplitList725.demo());
    }

    @Test
    void splitIntoOnePartKeepsTheWholeList() {
        SplitList725.Node[] parts = SplitList725.splitListToParts(SplitList725.of(1, 2, 3), 1);
        assertEquals(1, parts.length);
        assertEquals("[1, 2, 3]", SplitList725.text(parts[0]));
    }

    @Test
    void splitAnEmptyListGivesEmptyParts() {
        SplitList725.Node[] parts = SplitList725.splitListToParts(SplitList725.of(), 3);
        assertEquals(3, parts.length);
        for (SplitList725.Node part : parts) {
            assertNull(part);
        }
    }
}
