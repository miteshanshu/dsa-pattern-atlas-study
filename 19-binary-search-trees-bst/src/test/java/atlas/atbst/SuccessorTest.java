package atlas.atbst;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/** The tenth row's lesson: the successor, the predecessor and the two ways to find them. */
class SuccessorTest {

    private static BstNode lesson() {
        return new BstInsert().build(new int[] {50, 30, 70, 20, 40, 60, 80});
    }

    @Test
    void theSuccessorFromTheRightSubtree() {
        BstSuccessor search = new BstSuccessor();
        assertEquals(60, search.successor(lesson(), 50));
        assertEquals(2, search.steps());
        assertArrayEquals(new int[] {50, 60}, search.visited());
    }

    @Test
    void theSuccessorFromAnAncestor() {
        BstSuccessor search = new BstSuccessor();
        assertEquals(50, search.successor(lesson(), 40));
        assertEquals(3, search.steps());
        assertArrayEquals(new int[] {50, 30, 40}, search.visited());
        search.reset();
        assertEquals(30, search.successor(lesson(), 20));
        assertEquals(3, search.steps());
    }

    @Test
    void theLargestValueHasNoSuccessor() {
        BstSuccessor search = new BstSuccessor();
        assertNull(search.successor(lesson(), 80));
        assertEquals(3, search.steps());
        assertArrayEquals(new int[] {50, 70, 80}, search.visited());
    }

    @Test
    void thePredecessorIsTheMirror() {
        BstSuccessor search = new BstSuccessor();
        assertEquals(40, search.predecessor(lesson(), 50));
        assertEquals(2, search.steps());
        search.reset();
        assertEquals(30, search.predecessor(lesson(), 40));
        assertEquals(3, search.steps());
        search.reset();
        assertNull(search.predecessor(lesson(), 20));
        search.reset();
        assertEquals(70, search.predecessor(lesson(), 80));
    }

    @Test
    void anAbsentValueHasNoNeighbour() {
        BstSuccessor search = new BstSuccessor();
        assertNull(search.successor(lesson(), 45));
        assertEquals(3, search.steps());
        search.reset();
        assertNull(search.predecessor(lesson(), 45));
        search.reset();
        assertNull(search.successor(lesson(), 10));
        search.reset();
        assertNull(search.successor(lesson(), 90));
    }

    @Test
    void theEmptyTreeHasNeither() {
        BstSuccessor search = new BstSuccessor();
        assertNull(search.successor(null, 50));
        assertEquals(0, search.steps());
        assertNull(search.predecessor(null, 50));
        assertEquals("predecessor none in 0 steps, successor none in 0 steps", search.both(null, 50));
    }

    @Test
    void theNeighboursAreTheNextOfTheOrder() {
        Random random = new Random(1910);
        for (int round = 0; round < 300; round++) {
            int size = 1 + random.nextInt(14);
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = random.nextInt(120) - 60;
            }
            BstEngine engine = BstEngine.of(values);
            int[] order = engine.inorder();
            for (int i = 0; i < order.length; i++) {
                Integer expectedNext = i + 1 < order.length ? order[i + 1] : null;
                Integer expectedPrevious = i > 0 ? order[i - 1] : null;
                assertEquals(expectedNext, new BstSuccessor().successor(engine.root(), order[i]), "successor " + order[i]);
                assertEquals(expectedPrevious, new BstSuccessor().predecessor(engine.root(), order[i]), "predecessor " + order[i]);
            }
        }
    }

    @Test
    void theStepsAreThePathLength() {
        BstNode tree = lesson();
        for (int value : new int[] {50, 40, 20, 80, 45}) {
            BstSuccessor search = new BstSuccessor();
            search.successor(tree, value);
            assertEquals(search.visited().length, search.steps(), "value " + value);
            assertEquals(50, search.visited()[0], "value " + value);
        }
    }

    @Test
    void theBothStringNamesBothNeighbours() {
        BstSuccessor search = new BstSuccessor();
        assertEquals("predecessor 30 in 3 steps, successor 50 in 3 steps", search.both(lesson(), 40));
        assertEquals("predecessor 40 in 2 steps, successor 60 in 2 steps", search.both(lesson(), 50));
    }
}
